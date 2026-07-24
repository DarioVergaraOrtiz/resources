package org.plantilla.servicioa.clients;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.plantilla.servicioa.dtos.EntidadBDto;

import java.util.List;

// INSTRUCCIONES:
// 1. Cambiar @Path por la ruta del otro microservicio
// 2. Cambiar baseUri por el nombre del servicio en Consul ("stork://app-servicio-b")
//    O por URL directa si es API externa ("https://api.ejemplo.com")
// 3. Cambiar los DTOs por los que correspondan
// 4. Ajustar los métodos según los endpoints del otro micro

@Path("/entidadb")  // CAMBIAR: ruta raíz del otro microservicio
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-servicio-b")  // CAMBIAR: nombre en Consul
public interface ServicioBRestClient {

    @GET
    @Path("/por-entidad-a/{entidadAId}")  // CAMBIAR: endpoint específico
    @Retry(maxRetries = 3, delay = 1000)
    @Fallback(fallbackMethod = "getEntidadesFallback")
    List<EntidadBDto> findByEntidadAId(@PathParam("entidadAId") Integer entidadAId);

    // El fallback DEBE tener los MISMOS parámetros que el método original
    default List<EntidadBDto> getEntidadesFallback(Integer entidadAId) {
        System.out.println("Fallback activado para entidadAId: " + entidadAId);
        return List.of();
    }
}
