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
public class BatchIngestController {

    private final VectorStore vectorStore;

    public BatchIngestController(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    // Ingesta Batch de Múltiples Archivos PDF en una sola petición
    @PostMapping("/batch")
    public String ingestBatch(@RequestParam("files") MultipartFile[] files) throws Exception {
        if (files == null || files.length == 0) {
            return "Debe enviar al menos un archivo PDF.";
        }

        int totalChunks = 0;
        int totalArchivos = 0;

        for (MultipartFile file : files) {
            if (file == null || file.isEmpty()) continue;

            Path tempFile = Files.createTempFile("batch-", ".pdf");
            try {
                file.transferTo(tempFile.toFile());
                var pdfReader = new PagePdfDocumentReader(new FileSystemResource(tempFile.toFile()));
                List<Document> chunks = TokenTextSplitter.builder().withChunkSize(300).build().split(pdfReader.get());
                
                vectorStore.add(chunks);
                totalChunks += chunks.size();
                totalArchivos++;
            } finally {
                Files.deleteIfExists(tempFile);
            }
        }

        return String.format("Ingesta Batch Exitosa: %d archivos procesados (%d chunks guardados en Qdrant)", totalArchivos, totalChunks);
    }
}
