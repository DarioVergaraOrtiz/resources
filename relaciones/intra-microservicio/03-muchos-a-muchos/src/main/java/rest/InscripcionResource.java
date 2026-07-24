package rest;

import db.Curso;
import db.Estudiante;
import db.Inscripcion;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
import java.util.List;

@Path("/inscripciones")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class InscripcionResource {

    @GET
    public List<Inscripcion> getAll() {
        return Inscripcion.listAll();
    }

    @GET
    @Path("/estudiante/{estudianteId}")
    public List<Inscripcion> getByEstudiante(@PathParam("estudianteId") Integer estudianteId) {
        return Inscripcion.list("estudiante.id", estudianteId);
    }

    @POST
    @Transactional
    public Response inscribir(@QueryParam("estudianteId") Integer estudianteId,
                              @QueryParam("cursoId") Integer cursoId,
                              @QueryParam("calificacion") Double calificacion) {
        Estudiante e = Estudiante.findById(estudianteId);
        Curso c = Curso.findById(cursoId);
        if (e == null || c == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Estudiante o Curso no encontrado").build();
        }

        Inscripcion ins = new Inscripcion();
        ins.setEstudiante(e);
        ins.setCurso(c);
        ins.setFecha(LocalDate.now());
        ins.setCalificacion(calificacion != null ? calificacion : 0.0);
        ins.persist();

        return Response.status(Response.Status.CREATED).entity(ins).build();
    }
}
