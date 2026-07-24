package clients;

import dtos.CursoDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/cursos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-curso")
public interface CursoRestClient {

    @GET
    @Path("/{id}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getCursoFallback")
    CursoDto getById(@PathParam("id") Integer id);

    default CursoDto getCursoFallback(Integer id) {
        return CursoDto.builder().id(id).codigo("CUR-000").titulo("Curso Desconocido").build();
    }
}
