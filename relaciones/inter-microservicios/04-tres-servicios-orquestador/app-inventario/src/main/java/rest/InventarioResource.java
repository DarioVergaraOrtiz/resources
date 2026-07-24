package rest;

import db.ItemInventario;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/inventario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InventarioResource {

    @GET
    public List<ItemInventario> getAll() {
        return ItemInventario.listAll();
    }

    @GET
    @Path("/proveedor/{proveedorId}")
    public List<ItemInventario> getByProveedor(@PathParam("proveedorId") Integer proveedorId) {
        return ItemInventario.list("proveedorId", proveedorId);
    }

    @POST
    @Transactional
    public Response create(ItemInventario item) {
        item.persist();
        return Response.status(Response.Status.CREATED).entity(item).build();
    }
}
