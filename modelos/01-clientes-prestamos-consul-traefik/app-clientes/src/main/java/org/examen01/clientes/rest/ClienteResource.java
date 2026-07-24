package org.examen01.clientes.rest;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.examen01.clientes.clients.PrestamoRestClient;
import org.examen01.clientes.db.Cliente;
import org.examen01.clientes.dtos.ClientePrestamosResumenDto;
import org.examen01.clientes.dtos.PrestamoDto;

import java.math.BigDecimal;
import java.util.List;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    @RestClient
    PrestamoRestClient prestamoRestClient;

    @GET
    public List<Cliente> getAllClientes() {
        return Cliente.listAll();
    }

    @GET
    @Path("/{id}")
    public Response getClienteById(@PathParam("id") Integer id) {
        Cliente cliente = Cliente.findById(id);
        if (cliente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(cliente).build();
    }

    @POST
    @Transactional
    public Response createCliente(Cliente cliente) {
        cliente.persist();
        return Response.status(Response.Status.CREATED).entity(cliente).build();
    }

    @GET
    @Path("/cedula/{cedula}/prestamos-total")
    public Response getMontoTotalPrestamosByCedula(@PathParam("cedula") String cedula) {
        Cliente cliente = Cliente.find("cedula", cedula).firstResult();
        if (cliente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Cliente con cédula " + cedula + " no fue encontrado.")
                    .build();
        }

        List<PrestamoDto> prestamos = prestamoRestClient.findByClienteId(cliente.getId());

        BigDecimal total = prestamos.stream()
                .map(PrestamoDto::getMontoTotal)
                .filter(m -> m != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        ClientePrestamosResumenDto resumen = ClientePrestamosResumenDto.builder()
                .clienteId(cliente.getId())
                .cedula(cliente.getCedula())
                .email(cliente.getEmail())
                .montoTotalPrestamos(total)
                .prestamos(prestamos)
                .build();

        return Response.ok(resumen).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK";
    }
}
