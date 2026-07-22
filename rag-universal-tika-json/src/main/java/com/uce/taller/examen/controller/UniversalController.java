package com.uce.taller.examen.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/universal")
public class UniversalController {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    public UniversalController(VectorStore vectorStore, ChatClient chatClient) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
    }

    // 1. Ingesta de CUALQUIER archivo (PDF, Excel, Word, CSV) con Tika
    @PostMapping("/ingest")
    public String ingestCualquierDocumento(@RequestParam("file") MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) {
            return "El archivo es obligatorio";
        }
        Path tempFile = Files.createTempFile("universal-", "-" + file.getOriginalFilename());
        try {
            file.transferTo(tempFile.toFile());
            var tikaReader = new TikaDocumentReader(new FileSystemResource(tempFile.toFile()));
            var textSplitter = TokenTextSplitter.builder().withChunkSize(300).build();
            List<Document> chunks = textSplitter.split(tikaReader.get());
            
            vectorStore.add(chunks);
            return "Documento ingerido OK (" + file.getOriginalFilename() + "): " + chunks.size() + " chunks procesados con Tika";
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    // 2. Extraer respuesta directa como OBJETO JSON ESTRUCTURADO usando .entity(...)
    @PostMapping("/extract")
    public ResumenDocumentoDTO extraerResumenEstructurado(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            return new ResumenDocumentoDTO("Sin título", "Mensaje vacío", List.of(), "Sin conclusión");
        }

        List<Document> similarDocs = vectorStore.similaritySearch(
                SearchRequest.builder().query(request.message()).topK(3).build()
        );
        List<String> sources = similarDocs.stream().map(Document::getText).toList();
        String contexto = String.join("\n---\n", sources);

        // Usar .entity(ResumenDocumentoDTO.class) fuerza a la IA a retornar un objeto JSON formateado
        return chatClient.prompt()
                .system("Extrae la información requerida del contexto y estructúrala en el formato solicitado.\nCONTEXTO:\n" + contexto)
                .user(request.message())
                .call()
                .entity(ResumenDocumentoDTO.class);
    }

    public static record ChatRequest(String message) {}
    public static record ResumenDocumentoDTO(String titulo, String resumenGeneral, List<String> puntosClave, String conclusion) {}
}
