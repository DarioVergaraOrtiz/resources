package org.examen03.customers.clients;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.examen03.customers.dtos.AuthorDto;

import java.util.List;

@Path("/authors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-authors")
public interface AuthorRestClient {

    @GET
    @Path("/find/{isbn}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getAuthorsFallback")
    List<AuthorDto> findByBookIsbn(@PathParam("isbn") String isbn);

    default List<AuthorDto> getAuthorsFallback(String isbn) {
        return List.of(AuthorDto.builder().id(0).name("Autor Desconocido").build());
    }
}
