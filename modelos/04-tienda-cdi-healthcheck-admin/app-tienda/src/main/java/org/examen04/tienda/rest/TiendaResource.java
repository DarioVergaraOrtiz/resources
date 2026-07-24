package org.examen04.tienda.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.examen04.tienda.db.Cliente;
import org.examen04.tienda.db.OrdenCompra;
import org.examen04.tienda.db.Producto;
import org.examen04.tienda.services.TiendaService;

import java.util.List;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TiendaResource {

    @Inject
    TiendaService tiendaService;

    // --- Productos ---
    @GET
    @Path("/productos")
    public List<Producto> getProductos() {
        return tiendaService.listarProductos();
    }

    @POST
    @Path("/productos")
    public Response createProducto(Producto producto) {
        Producto creado = tiendaService.guardarProducto(producto);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    // --- Clientes ---
    @GET
    @Path("/clientes")
    public List<Cliente> getClientes() {
        return tiendaService.listarClientes();
    }

    @POST
    @Path("/clientes")
    public Response createCliente(Cliente cliente) {
        Cliente creado = tiendaService.guardarCliente(cliente);
        return Response.status(Response.Status.CREATED).entity(creado).build();
    }

    // --- Órdenes ---
    @GET
    @Path("/ordenes")
    public List<OrdenCompra> getOrdenes() {
        return tiendaService.listarOrdenes();
    }

    @POST
    @Path("/ordenes")
    public Response createOrden(OrdenCompra orden) {
        OrdenCompra creada = tiendaService.crearOrden(orden);
        return Response.status(Response.Status.CREATED).entity(creada).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
