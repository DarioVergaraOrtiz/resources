package org.plantilla.servicioa.rest;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.plantilla.servicioa.clients.ServicioBRestClient;
import org.plantilla.servicioa.db.EntidadA;
import org.plantilla.servicioa.dtos.EntidadAResumenDto;
import org.plantilla.servicioa.dtos.EntidadBDto;

import java.math.BigDecimal;
import java.util.List;

// INSTRUCCIONES:
// 1. Cambiar @Path por la ruta raíz de este recurso
// 2. Cambiar EntidadA por la entidad real
// 3. Adaptar los endpoints según el enunciado
// 4. El RestClient solo se inyecta si ESTE micro llama a otro

@Path("/entidada")  // CAMBIAR: ruta raíz
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntidadAResource {

    // Solo inyectar si este micro llama a otro
    @Inject
    @RestClient
    ServicioBRestClient servicioBClient;

    // ==========================================
    // CRUD BÁSICO
    // ==========================================

    @GET
    public List<EntidadA> getAll() {
        return EntidadA.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        EntidadA entidad = EntidadA.findById(id);
        if (entidad == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(entidad).build();
    }

    @POST
    @Transactional
    public Response create(EntidadA entidad) {
        entidad.persist();
        return Response.status(Response.Status.CREATED).entity(entidad).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response update(@PathParam("id") Integer id, EntidadA datos) {
        EntidadA entidad = EntidadA.findById(id);
        if (entidad == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        // CAMBIAR: campos a actualizar
        entidad.setCampo1(datos.getCampo1());
        entidad.setCampo2(datos.getCampo2());
        return Response.ok(entidad).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response delete(@PathParam("id") Integer id) {
        boolean deleted = EntidadA.deleteById(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }

    // ==========================================
    // ENDPOINT QUE COMBINA DATOS DE OTRO MICRO
    // ==========================================

    @GET
    @Path("/{id}/con-entidades-b")
    public Response getConEntidadesB(@PathParam("id") Integer id) {
        EntidadA entidad = EntidadA.findById(id);
        if (entidad == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Entidad con ID " + id + " no encontrada.")
                    .build();
        }

        // Llamar al otro microservicio via RestClient
        List<EntidadBDto> entidadesB = servicioBClient.findByEntidadAId(id);

        // Calcular algo con los datos (ejemplo: sumar montos)
        BigDecimal total = entidadesB.stream()
                .map(EntidadBDto::getMonto)
                .filter(m -> m != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Construir respuesta enriquecida
        EntidadAResumenDto resumen = EntidadAResumenDto.builder()
                .entidadAId(entidad.getId())
                .campo1(entidad.getCampo1())
                .campo2(entidad.getCampo2())
                .totalCalculado(total)
                .entidadesB(entidadesB)
                .build();

        return Response.ok(resumen).build();
    }

    // ==========================================
    // BUSCAR POR CAMPO ESPECÍFICO
    // ==========================================

    @GET
    @Path("/buscar/{campo1}")
    public Response buscarPorCampo1(@PathParam("campo1") String campo1) {
        EntidadA entidad = EntidadA.find("campo1", campo1).firstResult();
        if (entidad == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(entidad).build();
    }

    // ==========================================
    // PING PARA CONSUL HEALTH CHECK
    // ==========================================

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
