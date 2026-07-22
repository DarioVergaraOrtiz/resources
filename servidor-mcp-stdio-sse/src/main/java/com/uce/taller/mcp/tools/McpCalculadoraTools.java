package com.uce.taller.mcp.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class McpCalculadoraTools {

    @Tool(description = "Suma dos números enteros y devuelve el resultado")
    public String sumar(
            @ToolParam(description = "Primer número") int a,
            @ToolParam(description = "Segundo número") int b) {
        return "El resultado de sumar " + a + " + " + b + " es: " + (a + b);
    }

    @Tool(description = "Consulta la fecha y hora actual del sistema del servidor MCP")
    public String obtenerHoraActual() {
        return "Fecha y hora actual: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
