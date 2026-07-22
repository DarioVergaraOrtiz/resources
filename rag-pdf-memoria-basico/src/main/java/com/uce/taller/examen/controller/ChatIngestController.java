package com.uce.taller.examen.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api")
public class ChatIngestController {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    @Value("classpath:/prompts/system.st")
    private Resource systemPrompt;

    public ChatIngestController(VectorStore vectorStore, ChatClient chatClient) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
    }

    // 1. Ingesta de PDF a Qdrant
    @PostMapping("/ingest")
    public String ingest(@RequestParam("file") MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) {
            return "El archivo es obligatorio";
        }
        Path tempFile = Files.createTempFile("ingest-", ".pdf");
        try {
            file.transferTo(tempFile.toFile());
            var pdfReader = new PagePdfDocumentReader(new FileSystemResource(tempFile.toFile()));
            List<Document> documents = pdfReader.get();

            var textSplitter = TokenTextSplitter.builder().withChunkSize(300).build();
            List<Document> chunks = textSplitter.split(documents);

            vectorStore.add(chunks);
            return "Ingerido OK: " + chunks.size() + " chunks en Qdrant";
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    // 2. Chat RAG con Memoria Conversacional (X_AI_CONVERSATION_ID)
    @PostMapping(path = "/chat", consumes = "application/json", produces = "application/json")
    public ChatResponse chat(
            @RequestHeader(name = "X_AI_CONVERSATION_ID", required = false, defaultValue = "default") String conversationId,
            @RequestBody ChatRequest request) {

        if (request == null || request.message() == null || request.message().isBlank()) {
            return new ChatResponse("El mensaje no puede estar vacío", List.of(), 0, conversationId);
        }

        List<Document> similarDocs = vectorStore.similaritySearch(
                SearchRequest.builder().query(request.message()).topK(3).build()
        );

        List<String> sources = similarDocs.stream().map(Document::getText).toList();
        String contexto = String.join("\n---\n", sources);

        String answer = chatClient.prompt()
                .system(sys -> sys.text(systemPrompt).param("contexto", contexto))
                .user(request.message())
                .advisors(adv -> adv.param(CONVERSATION_ID, conversationId))
                .call()
                .content();

        return new ChatResponse(answer, sources, sources.size(), conversationId);
    }

    public static record ChatRequest(String message) {}
    public static record ChatResponse(String answer, List<String> sources, int chunksCount, String conversationId) {}
}
