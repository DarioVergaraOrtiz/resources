package com.examen04.service.ingestion;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingProcessorService {

    private final VectorStore vectorStore;

    public EmbeddingProcessorService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void processAndStore(List<Document> documents) {
        System.out.println("Dividiendo " + documents.size() + " documentos en fragmentos (chunks)...");
        
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(300)
                .build();
        List<Document> splitDocuments = splitter.apply(documents);
        
        System.out.println("Guardando " + splitDocuments.size() + " fragmentos en la base vectorial...");
        
        vectorStore.accept(splitDocuments);
        
        System.out.println("¡Ingesta completada con éxito!");
    }
}
