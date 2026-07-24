package rest;

import clients.InventarioRestClient;
import clients.ProveedorRestClient;
import dtos.ItemInventarioDto;
import dtos.ProveedorDto;
import dtos.ReporteProveedorDto;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.math.BigDecimal;
import java.util.List;

@Path("/orquestador")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OrquestadorResource {

    @Inject
    @RestClient
    ProveedorRestClient proveedorRestClient;

    @Inject
    @RestClient
    InventarioRestClient inventarioRestClient;

    @GET
    @Path("/proveedor/{proveedorId}/reporte")
    public Response getReporteByProveedor(@PathParam("proveedorId") Integer proveedorId) {
        ProveedorDto prov = proveedorRestClient.getById(proveedorId);
        List<ItemInventarioDto> items = inventarioRestClient.getByProveedor(proveedorId);

        BigDecimal valorTotal = items.stream()
                .filter(i -> i.getPrecio() != null && i.getStock() != null)
                .map(i -> i.getPrecio().multiply(BigDecimal.valueOf(i.getStock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        ReporteProveedorDto reporte = ReporteProveedorDto.builder()
                .proveedorId(proveedorId)
                .ruc(prov != null ? prov.getRuc() : "N/A")
                .nombreEmpresa(prov != null ? prov.getNombreEmpresa() : "N/A")
                .totalItems(items.size())
                .valorTotalInventario(valorTotal)
                .items(items)
                .build();

        return Response.ok(reporte).build();
    }

    @GET
    @Path("/ping")
    public String ping() {
        return "OK - Orquestador Activo";
    }
}
