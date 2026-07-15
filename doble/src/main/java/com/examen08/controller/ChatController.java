package com.examen08.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class ChatController {

    private final ChatClient chatClient;

    @Value("classpath:/prompts/systemPrompt.st")
    Resource systemPrompt;

    private final VectorStore collectionOneStore;
    private final VectorStore collectionTwoStore;

    public ChatController(ChatClient.Builder builder,
                          @org.springframework.beans.factory.annotation.Qualifier("collectionOneStore") VectorStore collectionOneStore,
                          @org.springframework.beans.factory.annotation.Qualifier("collectionTwoStore") VectorStore collectionTwoStore) {
        this.chatClient = builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()
                )
                .build();
        this.collectionOneStore = collectionOneStore;
        this.collectionTwoStore = collectionTwoStore;
    }

    @PostMapping(path = "/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        String targetCollection = request.getOrDefault("collection", "collection_one");

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }

        VectorStore targetStore = "collection_two".equalsIgnoreCase(targetCollection) 
                ? collectionTwoStore 
                : collectionOneStore;

        var qaAdvisor = QuestionAnswerAdvisor.builder(targetStore)
                .searchRequest(SearchRequest.builder()
                        .query(message)
                        .topK(3)
                        .build()
                )
                .build();

        Flux<ServerSentEvent<String>> tokens = chatClient.prompt()
                .system(systemPrompt)
                .advisors(qaAdvisor)
                .user(message)
                .stream()
                .content()
                .map(chunk -> ServerSentEvent.<String>builder()
                        .event("token")
                        .data(Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8)))
                        .build()
                );

        Flux<ServerSentEvent<String>> done = Flux.just(
                ServerSentEvent.<String>builder()
                        .event("done")
                        .data("[DONE]")
                        .build()
        );

        return tokens.concatWith(done)
                .onErrorResume(error -> Flux.just(
                        ServerSentEvent.<String>builder()
                                .event("error")
                                .data(error.getMessage())
                                .build()
                ));
    }
}
