package com.examen;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class EstudianteService {

    @Tool(description = "Consulta la informacion academica y matricula de un estudiante mediante su numero de cedula")
    public EstudianteDTO consultarPorCedula(String cedula) {
        if ("1720001111".equals(cedula)) {
            return new EstudianteDTO(cedula, "Carlos Perez", "Ingenieria en Sistemas", "REGULAR", 9.2);
        } else if ("1720002222".equals(cedula)) {
            return new EstudianteDTO(cedula, "Maria Lopez", "Medicina", "EGRESADO", 9.6);
        }
        return new EstudianteDTO(cedula, "Desconocido", "N/A", "INACTIVO", 0.0);
    }

    public static record EstudianteDTO(String cedula, String nombre, String carrera, String estado, double promedio) {}
}
