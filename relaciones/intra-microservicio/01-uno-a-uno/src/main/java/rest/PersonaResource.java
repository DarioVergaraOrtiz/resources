package rest;

import db.Perfil;
import db.Persona;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/personas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PersonaResource {

    @GET
    public List<Persona> getAll() {
        return Persona.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        Persona persona = Persona.findById(id);
        if (persona == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(persona).build();
    }

    @POST
    @Transactional
    public Response create(Persona persona) {
        if (persona.getPerfil() != null) {
            persona.getPerfil().setPersona(persona);
        }
        persona.persist();
        return Response.status(Response.Status.CREATED).entity(persona).build();
    }
}
