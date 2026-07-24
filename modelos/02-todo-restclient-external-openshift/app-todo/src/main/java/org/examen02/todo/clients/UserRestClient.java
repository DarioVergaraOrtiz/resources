package org.examen02.todo.clients;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.examen02.todo.dtos.UserDto;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "https://jsonplaceholder.typicode.com")
public interface UserRestClient {

    @GET
    @Path("/{userId}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getUserFallback")
    UserDto getUserById(@PathParam("userId") Integer userId);

    @GET
    @Retry(maxRetries = 2, delay = 500)
    List<UserDto> getUsers();

    default UserDto getUserFallback(Integer userId) {
        return UserDto.builder()
                .id(userId)
                .name("Usuario Desconocido")
                .username("desconocido")
                .email("n/a")
                .build();
    }
}
