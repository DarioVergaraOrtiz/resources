package clients;

import dtos.ItemInventarioDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.faulttolerance.Fallback;
import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/inventario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RegisterRestClient(baseUri = "stork://app-inventario")
public interface InventarioRestClient {

    @GET
    @Path("/proveedor/{proveedorId}")
    @Retry(maxRetries = 2, delay = 500)
    @Fallback(fallbackMethod = "getInventarioFallback")
    List<ItemInventarioDto> getByProveedor(@PathParam("proveedorId") Integer proveedorId);

    default List<ItemInventarioDto> getInventarioFallback(Integer proveedorId) {
        return List.of();
    }
}
