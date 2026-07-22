package com.uce.taller.examen.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class StreamingChatController {

    private final ChatClient chatClient;

    public StreamingChatController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    // Streaming de respuestas en tiempo real mediante SSE (Server-Sent Events)
    @PostMapping(path = "/chat/stream", consumes = "application/json", produces = "text/event-stream")
    public Flux<ServerSentEvent<String>> streamChat(@RequestBody ChatRequest request) {
        if (request == null || request.message() == null || request.message().isBlank()) {
            return Flux.just(ServerSentEvent.<String>builder().data("El mensaje no puede estar vacío").build());
        }

        return chatClient.prompt()
                .user(request.message())
                .stream()
                .content()
                .map(chunk -> ServerSentEvent.<String>builder().data(chunk).build());
    }

    public static record ChatRequest(String message) {}
}
