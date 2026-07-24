package rest;

import db.Empleado;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/empleados")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmpleadoResource {

    @GET
    public List<Empleado> getAll() {
        return Empleado.listAll();
    }

    @GET
    @Path("/departamento/{depId}")
    public List<Empleado> getByDepartamento(@PathParam("depId") Integer depId) {
        return Empleado.list("departamentoId", depId);
    }

    @POST
    @Transactional
    public Response create(Empleado empleado) {
        empleado.persist();
        return Response.status(Response.Status.CREATED).entity(empleado).build();
    }
}
