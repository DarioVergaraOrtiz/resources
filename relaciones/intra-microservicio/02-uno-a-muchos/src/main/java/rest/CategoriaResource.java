package rest;

import db.Categoria;
import db.Producto;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/categorias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaResource {

    @GET
    public List<Categoria> getAll() {
        return Categoria.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") Integer id) {
        Categoria categoria = Categoria.findById(id);
        if (categoria == null) return Response.status(Response.Status.NOT_FOUND).build();
        return Response.ok(categoria).build();
    }

    @POST
    @Transactional
    public Response create(Categoria categoria) {
        if (categoria.getProductos() != null) {
            for (Producto p : categoria.getProductos()) {
                p.setCategoria(categoria);
            }
        }
        categoria.persist();
        return Response.status(Response.Status.CREATED).entity(categoria).build();
    }
}
