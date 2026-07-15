package com.examen05.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.sse.OutboundSseEvent;
import jakarta.ws.rs.sse.Sse;
import io.smallrye.mutiny.Multi;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;

@Path("/api")
public class ChatController {

    @Inject
    ChatBotService botService;

    @POST
    @Path("/chat")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.SERVER_SENT_EVENTS)
    public Multi<OutboundSseEvent> chat(Map<String, String> request, @Context Sse sse) {
        String message = request.get("message");

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }

        Multi<OutboundSseEvent> tokens = botService.chat(message)
                .map(chunk -> sse.newEventBuilder()
                        .name("token")
                        .data(String.class, Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8)))
                        .build()
                );

        Multi<OutboundSseEvent> done = Multi.createFrom().item(
                sse.newEventBuilder()
                        .name("done")
                        .data(String.class, "[DONE]")
                        .build()
        );

        return Multi.createBy().concatenating().streams(tokens, done)
                .onFailure().recoverWithItem(error -> sse.newEventBuilder()
                        .name("error")
                        .data(String.class, error.getMessage())
                        .build()
                );
    }
}
