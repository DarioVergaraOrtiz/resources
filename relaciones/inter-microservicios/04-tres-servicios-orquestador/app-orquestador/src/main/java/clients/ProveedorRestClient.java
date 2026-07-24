package clients;

import dtos.ProveedorDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/proveedores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-proveedores")
public interface ProveedorRestClient {

    @GET
    @Path("/{id}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getProveedorFallback")
    ProveedorDto getById(@PathParam("id") Integer id);

    default ProveedorDto getProveedorFallback(Integer id) {
        return ProveedorDto.builder().id(id).ruc("0000000000001").nombreEmpresa("Proveedor No Disponible").build();
    }
}
