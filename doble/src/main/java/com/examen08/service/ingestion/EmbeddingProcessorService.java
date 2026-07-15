package com.examen08.service.ingestion;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmbeddingProcessorService {

    private final VectorStore collectionOneStore;
    private final VectorStore collectionTwoStore;

    public EmbeddingProcessorService(
            @org.springframework.beans.factory.annotation.Qualifier("collectionOneStore") VectorStore collectionOneStore,
            @org.springframework.beans.factory.annotation.Qualifier("collectionTwoStore") VectorStore collectionTwoStore) {
        this.collectionOneStore = collectionOneStore;
        this.collectionTwoStore = collectionTwoStore;
    }

    public void processAndStoreOne(List<Document> documents) {
        processAndStore(documents, collectionOneStore, "collection_one");
    }

    public void processAndStoreTwo(List<Document> documents) {
        processAndStore(documents, collectionTwoStore, "collection_two");
    }

    private void processAndStore(List<Document> documents, VectorStore vectorStore, String collectionName) {
        System.out.println("Dividiendo " + documents.size() + " documentos para la colección: " + collectionName);
        
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(300)
                .build();
        List<Document> splitDocuments = splitter.apply(documents);
        
        System.out.println("Guardando " + splitDocuments.size() + " fragmentos en " + collectionName + "...");
        
        vectorStore.accept(splitDocuments);
        
        System.out.println("¡Ingesta en " + collectionName + " completada con éxito!");
    }
}
