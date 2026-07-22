package com.examen;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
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

@RestController
@RequestMapping("/api/universal")
public class UniversalController {

    private final VectorStore vectorStore;
    private final ChatClient chatClient;

    @Value("classpath:/prompts/system.st")
    private Resource systemPrompt;

    public UniversalController(VectorStore vectorStore, ChatClient chatClient) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClient;
    }

    @PostMapping("/ingest")
    public String ingestUniversal(@RequestParam("file") MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) return "El archivo es obligatorio";
        
        String filename = file.getOriginalFilename() != null ? file.getOriginalFilename() : "doc.tmp";
        String ext = filename.contains(".") ? filename.substring(filename.lastIndexOf(".")) : ".tmp";
        
        Path tempFile = Files.createTempFile("tika-ingest-", ext);
        try {
            file.transferTo(tempFile.toFile());
            var tikaReader = new TikaDocumentReader(new FileSystemResource(tempFile.toFile()));
            List<Document> rawDocs = tikaReader.get();

            List<Document> chunks = TokenTextSplitter.builder().withChunkSize(400).build().split(rawDocs);
            chunks.forEach(c -> c.getMetadata().put("filename", filename));

            vectorStore.add(chunks);
            return String.format("Ingesta Universal Exitosa (%s): %d chunks guardados en Qdrant", filename, chunks.size());
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    @PostMapping(path = "/extract", consumes = "application/json", produces = "application/json")
    public ResumenDocumentoDTO extractStructuredJson(@RequestBody ChatRequest request) {
        List<Document> docs = vectorStore.similaritySearch(SearchRequest.builder().query(request.message()).topK(4).build());
        List<String> sources = docs.stream().map(Document::getText).toList();
        String contexto = String.join("\n---\n", sources);

        return chatClient.prompt()
                .system(sys -> sys.text("Extrae la informacion requerida en la estructura JSON exacta solicitada.").param("contexto", contexto))
                .user(request.message())
                .call()
                .entity(ResumenDocumentoDTO.class);
    }

    public static record ChatRequest(String message) {}
    public static record ResumenDocumentoDTO(String titulo, String autor, String temaPrincipal, List<String> puntosClave, String conclusion) {}
}
