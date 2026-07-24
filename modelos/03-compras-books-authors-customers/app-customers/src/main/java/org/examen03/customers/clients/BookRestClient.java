package org.examen03.customers.clients;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.examen03.customers.dtos.BookDto;

import java.math.BigDecimal;

@Path("/books")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-books")
public interface BookRestClient {

    @GET
    @Path("/{isbn}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getBookFallback")
    BookDto getBookByIsbn(@PathParam("isbn") String isbn);

    default BookDto getBookFallback(String isbn) {
        return BookDto.builder()
                .isbn(isbn)
                .title("Título Desconocido")
                .price(BigDecimal.ZERO)
                .build();
    }
}
