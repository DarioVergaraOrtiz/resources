package rest;

import clients.UsuarioRestClient;
import db.Pasaporte;
import dtos.PasaporteUsuarioResumenDto;
import dtos.UsuarioDto;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/pasaportes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PasaporteResource {

    @Inject
    @RestClient
    UsuarioRestClient usuarioRestClient;

    @GET
    public List<Pasaporte> getAll() {
        return Pasaporte.listAll();
    }

    @GET
    @Path("/{id}/resumen")
    public Response getResumenById(@PathParam("id") Integer id) {
        Pasaporte pasaporte = Pasaporte.findById(id);
        if (pasaporte == null) return Response.status(Response.Status.NOT_FOUND).build();

        UsuarioDto usuario = usuarioRestClient.getUsuarioById(pasaporte.getUsuarioId());

        PasaporteUsuarioResumenDto resumen = PasaporteUsuarioResumenDto.builder()
                .pasaporteId(pasaporte.getId())
                .numeroPasaporte(pasaporte.getNumeroPasaporte())
                .usuarioId(pasaporte.getUsuarioId())
                .usuarioCedula(usuario != null ? usuario.getCedula() : "N/A")
                .usuarioNombre(usuario != null ? usuario.getNombre() : "N/A")
                .build();

        return Response.ok(resumen).build();
    }

    @POST
    @Transactional
    public Response create(Pasaporte pasaporte) {
        pasaporte.persist();
        return Response.status(Response.Status.CREATED).entity(pasaporte).build();
    }
}
