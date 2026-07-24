package org.examen01.clientes.clients;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.examen01.clientes.dtos.PrestamoDto;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-prestamos")
public interface PrestamoRestClient {

    @GET
    @Path("/cliente/{clienteId}")
    @Retry(maxRetries = 3, delay = 1000)
    @Fallback(fallbackMethod = "getPrestamosFallback")
    List<PrestamoDto> findByClienteId(@PathParam("clienteId") Integer clienteId);

    default List<PrestamoDto> getPrestamosFallback(Integer clienteId) {
        System.out.println("Fallback activado para clienteId: " + clienteId);
        return List.of();
    }
}
