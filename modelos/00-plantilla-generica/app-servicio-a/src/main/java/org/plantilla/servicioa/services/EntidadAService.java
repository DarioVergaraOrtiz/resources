package org.plantilla.servicioa.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.plantilla.servicioa.db.EntidadA;

import java.util.List;

// Servicio CDI - Solo crear si el examen pide separar la lógica del Resource
// Se inyecta en el Resource con: @Inject MiService service;

@ApplicationScoped
public class EntidadAService {

    public List<EntidadA> listar() {
        return EntidadA.listAll();
    }

    public EntidadA buscarPorId(Integer id) {
        return EntidadA.findById(id);
    }

    @Transactional
    public EntidadA guardar(EntidadA entidad) {
        entidad.persist();
        return entidad;
    }

    @Transactional
    public EntidadA actualizar(Integer id, EntidadA datos) {
        EntidadA entidad = EntidadA.findById(id);
        if (entidad == null) return null;
        entidad.setCampo1(datos.getCampo1());
        entidad.setCampo2(datos.getCampo2());
        return entidad;
    }

    @Transactional
    public boolean eliminar(Integer id) {
        return EntidadA.deleteById(id);
    }
}
