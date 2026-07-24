package clients;

import dtos.UsuarioDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-usuario")
public interface UsuarioRestClient {

    @GET
    @Path("/{id}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getUsuarioFallback")
    UsuarioDto getUsuarioById(@PathParam("id") Integer id);

    default UsuarioDto getUsuarioFallback(Integer id) {
        return UsuarioDto.builder().id(id).cedula("0000000000").nombre("Usuario no disponible").build();
    }
}
