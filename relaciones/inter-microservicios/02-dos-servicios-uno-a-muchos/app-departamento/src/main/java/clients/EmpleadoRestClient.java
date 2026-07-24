package clients;

import dtos.EmpleadoDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/empleados")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-empleado")
public interface EmpleadoRestClient {

    @GET
    @Path("/departamento/{depId}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getEmpleadosFallback")
    List<EmpleadoDto> getByDepartamento(@PathParam("depId") Integer depId);

    default List<EmpleadoDto> getEmpleadosFallback(Integer depId) {
        return List.of();
    }
}
