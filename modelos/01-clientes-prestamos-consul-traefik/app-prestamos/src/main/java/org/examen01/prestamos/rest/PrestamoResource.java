package org.examen01.prestamos.rest;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.examen01.prestamos.db.Pago;
import org.examen01.prestamos.db.Prestamo;

import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PrestamoResource {

    @GET
    @Path("/cliente/{clienteId}")
    public List<Prestamo> getPrestamosByCliente(@PathParam("clienteId") Integer clienteId) {
        return Prestamo.list("clienteId", clienteId);
    }

    @GET
    @Path("/{id}")
    public Response getPrestamoById(@PathParam("id") Integer id) {
        Prestamo prestamo = Prestamo.findById(id);
        if (prestamo == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(prestamo).build();
    }

    @POST
    @Transactional
    public Response createPrestamo(Prestamo prestamo) {
        if (prestamo.getPagos() != null) {
            for (Pago pago : prestamo.getPagos()) {
                pago.setPrestamo(prestamo);
            }
        }
        prestamo.persist();
        return Response.status(Response.Status.CREATED).entity(prestamo).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
