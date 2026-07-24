package rest;

import db.Estudiante;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    @GET
    public List<Estudiante> getAll() {
        return Estudiante.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        Estudiante e = Estudiante.findById(id);
        if (e == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(e).build();
    }

    @POST
    @Transactional
    public Response create(Estudiante e) {
        e.persist();
        return Response.status(Response.Status.CREATED).entity(e).build();
    }
}
