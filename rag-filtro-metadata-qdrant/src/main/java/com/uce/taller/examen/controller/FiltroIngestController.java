package com.uce.taller.examen.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api")
public class FiltroIngestController {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    @Value("classpath:/prompts/system.st")
    private Resource systemPrompt;

    public FiltroIngestController(VectorStore vectorStore, ChatClient chatClient) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
    }

    // 1. Ingesta inyectando Metadata
    @PostMapping("/ingest")
    public String ingest(
            @RequestParam("file") MultipartFile file,
            @RequestParam(name = "facultad", defaultValue = "general") String facultad) throws Exception {

        if (file == null || file.isEmpty()) return "El archivo es obligatorio";
        Path tempFile = Files.createTempFile("ingest-", ".pdf");
        try {
            file.transferTo(tempFile.toFile());
            var pdfReader = new PagePdfDocumentReader(new FileSystemResource(tempFile.toFile()));
            List<Document> chunks = TokenTextSplitter.builder().withChunkSize(300).build().split(pdfReader.get());
            
            // Inyectar etiqueta de facultad en los metadatos
            chunks.forEach(c -> c.getMetadata().put("facultad", facultad));
            vectorStore.add(chunks);
            return "Ingerido OK: " + chunks.size() + " chunks con facultad='" + facultad + "'";
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    // 2. Chat RAG con Filtro por Metadata en Qdrant
    @PostMapping(path = "/chat/filtrado", consumes = "application/json", produces = "application/json")
    public ChatResponse chatFiltrado(
            @RequestParam(name = "facultad", required = false) String facultad,
            @RequestBody ChatRequest request) {

        var searchBuilder = SearchRequest.builder().query(request.message()).topK(3);

        // Filtrar búsqueda RAG en Qdrant por etiqueta de facultad
        if (facultad != null && !facultad.isBlank()) {
            FilterExpressionBuilder eb = new FilterExpressionBuilder();
            searchBuilder.filterExpression(eb.eq("facultad", facultad).build());
        }

        List<Document> similarDocs = vectorStore.similaritySearch(searchBuilder.build());
        List<String> sources = similarDocs.stream().map(Document::getText).toList();
        String contexto = String.join("\n---\n", sources);

        String answer = chatClient.prompt()
                .system(sys -> sys.text(systemPrompt).param("contexto", contexto))
                .user(request.message())
                .call()
                .content();

        return new ChatResponse(answer, sources, sources.size(), facultad != null ? facultad : "todos");
    }

    public static record ChatRequest(String message) {}
    public static record ChatResponse(String answer, List<String> sources, int chunksCount, String filtroAplicado) {}
}
