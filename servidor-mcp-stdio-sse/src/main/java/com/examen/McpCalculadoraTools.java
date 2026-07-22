package com.examen;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Service;

@Service
public class McpCalculadoraTools {

    @McpTool(name = "sumar", description = "Suma dos numeros enteros")
    public int sumar(int a, int b) {
        return a + b;
    }

    @McpTool(name = "multiplicar", description = "Multiplica dos numeros enteros")
    public int multiplicar(int a, int b) {
        return a * b;
    }
}
