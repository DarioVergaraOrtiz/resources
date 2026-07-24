package org.plantilla.serviciob.rest;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.plantilla.serviciob.db.EntidadB;

import java.util.List;

// Resource del servicio B: NO llama a otro micro, solo expone sus datos

@Path("/entidadb")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntidadBResource {

    @GET
    public List<EntidadB> getAll() {
        return EntidadB.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        EntidadB entidad = EntidadB.findById(id);
        if (entidad == null) return Response.status(404).build();
        return Response.ok(entidad).build();
    }

    // Endpoint que el otro microservicio llama via RestClient
    @GET
    @Path("/por-entidad-a/{entidadAId}")
    public List<EntidadB> findByEntidadAId(@PathParam("entidadAId") Integer entidadAId) {
        return EntidadB.find("entidadAId", entidadAId).list();
    }

    @POST
    @Transactional
    public Response create(EntidadB entidad) {
        entidad.persist();
        return Response.status(201).entity(entidad).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
