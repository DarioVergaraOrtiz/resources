package rest;

import clients.EmpleadoRestClient;
import db.Departamento;
import dtos.DepartamentoResumenDto;
import dtos.EmpleadoDto;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.util.List;

@Path("/departamentos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class DepartamentoResource {

    @Inject
    @RestClient
    EmpleadoRestClient empleadoRestClient;

    @GET
    public List<Departamento> getAll() {
        return Departamento.listAll();
    }

    @GET
    @Path("/{id}/resumen")
    public Response getResumenById(@PathParam("id") Integer id) {
        Departamento dep = Departamento.findById(id);
        if (dep == null) return Response.status(Response.Status.NOT_FOUND).build();

        List<EmpleadoDto> empleados = empleadoRestClient.getByDepartamento(dep.getId());

        BigDecimal totalSueldos = empleados.stream()
                .map(EmpleadoDto::getSueldo)
                .filter(s -> s != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        DepartamentoResumenDto resumen = DepartamentoResumenDto.builder()
                .departamentoId(dep.getId())
                .nombre(dep.getNombre())
                .totalSueldos(totalSueldos)
                .empleados(empleados)
                .build();

        return Response.ok(resumen).build();
    }

    @POST
    @Transactional
    public Response create(Departamento dep) {
        dep.persist();
        return Response.status(Response.Status.CREATED).entity(dep).build();
    }
}
