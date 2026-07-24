package rest;

import clients.CursoRestClient;
import clients.EstudianteRestClient;
import db.Matricula;
import dtos.CursoDto;
import dtos.EstudianteDto;
import dtos.MatriculaConsolidadaDto;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/matriculas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MatriculaResource {

    @Inject
    @RestClient
    EstudianteRestClient estudianteRestClient;

    @Inject
    @RestClient
    CursoRestClient cursoRestClient;

    @GET
    public List<Matricula> getAll() {
        return Matricula.listAll();
    }

    @GET
    @Path("/{id}/consolidada")
    public Response getConsolidadaById(@PathParam("id") Integer id) {
        Matricula mat = Matricula.findById(id);
        if (mat == null) return Response.status(Response.Status.NOT_FOUND).build();

        EstudianteDto est = estudianteRestClient.getById(mat.getEstudianteId());
        CursoDto cur = cursoRestClient.getById(mat.getCursoId());

        MatriculaConsolidadaDto dto = MatriculaConsolidadaDto.builder()
                .matriculaId(mat.getId())
                .fecha(mat.getFecha())
                .estudiante(est)
                .curso(cur)
                .build();

        return Response.ok(dto).build();
    }

    @POST
    @Transactional
    public Response create(Matricula mat) {
        mat.persist();
        return Response.status(Response.Status.CREATED).entity(mat).build();
    }
}
