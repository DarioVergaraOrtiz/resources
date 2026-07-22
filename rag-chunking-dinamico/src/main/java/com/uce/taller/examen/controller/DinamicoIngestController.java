package com.uce.taller.examen.controller;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@RestController
@RequestMapping("/api/ingest")
public class DinamicoIngestController {

    private final VectorStore vectorStore;

    public DinamicoIngestController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    //Ingesta con chunkSize dinámico por URL/RequestParam
    @PostMapping("/dinamico")
    public String ingestDinamico(
            @RequestParam("file") MultipartFile file,
            @RequestParam(name = "chunkSize", defaultValue = "300") int chunkSize) throws Exception {

        if (file == null || file.isEmpty()) return "El archivo es obligatorio";

        Path tempFile = Files.createTempFile("ingest-dinamico-", ".pdf");
        try {
            file.transferTo(tempFile.toFile());
            var pdfReader = new PagePdfDocumentReader(new FileSystemResource(tempFile.toFile()));
            
            var textSplitter = TokenTextSplitter.builder()
                    .withChunkSize(chunkSize)
                    .build();

            List<Document> chunks = textSplitter.split(pdfReader.get());
            vectorStore.add(chunks);

            return String.format("Ingesta Dinámica OK: %d chunks procesados (chunkSize=%d)", chunks.size(), chunkSize);
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
