package com.examen08;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.qdrant.client.QdrantClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.qdrant.QdrantVectorStore;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Examen08Application {

    public static void main(String[] args) {
        SpringApplication.run(Examen08Application.class, args);
    }

    @Bean(name = "collectionOneStore")
    public VectorStore collectionOneStore(QdrantClient qdrantClient, EmbeddingModel embeddingModel) {
        return QdrantVectorStore.builder(qdrantClient, embeddingModel)
                .collectionName("collection_one")
                .initializeSchema(true)
                .build();
    }

    @Bean(name = "collectionTwoStore")
    public VectorStore collectionTwoStore(QdrantClient qdrantClient, EmbeddingModel embeddingModel) {
        return QdrantVectorStore.builder(qdrantClient, embeddingModel)
                .collectionName("collection_two")
                .initializeSchema(true)
                .build();
    }
}
