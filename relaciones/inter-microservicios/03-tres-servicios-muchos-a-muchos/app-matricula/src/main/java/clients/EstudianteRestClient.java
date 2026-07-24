package clients;

import dtos.EstudianteDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-estudiante")
public interface EstudianteRestClient {

    @GET
    @Path("/{id}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getEstudianteFallback")
    EstudianteDto getById(@PathParam("id") Integer id);

    default EstudianteDto getEstudianteFallback(Integer id) {
        return EstudianteDto.builder().id(id).cedula("0000").nombre("Estudiante Desconocido").build();
    }
}
