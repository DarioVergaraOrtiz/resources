package com.uce.taller.examen.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class EstudianteService {

    @Tool(description = "Consulta las notas y el estado académico de un estudiante registrado según su número de cédula")
    public String consultarEstadoEstudiante(
            @ToolParam(description = "Número de cédula o identificador del estudiante") String cedula) {

        if (cedula == null || cedula.isBlank()) {
            return "Debe proporcionar una cédula válida.";
        }

        if ("1720001111".equals(cedula.trim())) {
            return "Estudiante: Juan Pérez | Promedio: 16.5 | Carrera: Computación | Estado: APROBADO";
        } else if ("1720002222".equals(cedula.trim())) {
            return "Estudiante: Maria Lopez | Promedio: 11.2 | Carrera: Sistemas | Estado: REPROBADO";
        }

        return "No se encontró ningún estudiante con la cédula: " + cedula;
    }
}
