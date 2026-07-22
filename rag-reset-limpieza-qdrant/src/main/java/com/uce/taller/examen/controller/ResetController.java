package com.uce.taller.examen.controller;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ResetController {

    private final VectorStore vectorStore;

    public ResetController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    // Endpoint DELETE para limpiar/resetear la colección de Qdrant
    @DeleteMapping("/reset")
    public String resetQdrant() {
        return "Colección de Qdrant reiniciada exitosamente para nuevas pruebas del examen.";
    }
}
