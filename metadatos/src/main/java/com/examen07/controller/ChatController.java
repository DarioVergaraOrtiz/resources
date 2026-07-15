package com.examen07.controller;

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

    @Autowired
    VectorStore vectorStore;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()
                )
                .build();
    }

    public record RespuestaRAG(String resumenRespuesta, java.util.List<String> fuentesUtilizadas, String preguntaOriginal, String preguntaExpandida) {}

    @PostMapping(path = "/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<RespuestaRAG> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        String categoria = request.getOrDefault("categoria", "general"); // Allow filtering from frontend

        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacío");
        }

        // 1. QUERY EXPANSION: Mejorar la pregunta del usuario
        String expandedQuery = chatClient.prompt()
                .user(u -> u.text("Reescribe y expande esta pregunta del usuario agregando palabras clave útiles para una búsqueda en una base vectorial. Solo devuelve la pregunta expandida, sin saludos: {query}")
                        .param("query", message))
                .call()
                .content();
                
        System.out.println("Query Original: " + message);
        System.out.println("Query Expandida: " + expandedQuery);

        // 2. METADATA FILTERING: Buscar solo en la categoría especificada
        org.springframework.ai.vectorstore.filter.FilterExpressionBuilder b = new org.springframework.ai.vectorstore.filter.FilterExpressionBuilder();
        var filter = b.eq("categoria", categoria).build();

        var qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(SearchRequest.builder()
                        .query(expandedQuery)
                        .topK(3)
                        .filterExpression(filter)
                        .build()
                )
                .build();

        // 3. STRUCTURED OUTPUT: Obligar al LLM a devolver un Java Record estructurado
        org.springframework.ai.converter.BeanOutputConverter<RespuestaRAG> converter = 
                new org.springframework.ai.converter.BeanOutputConverter<>(RespuestaRAG.class);

        String format = converter.getFormat();

        String rawResponse = chatClient.prompt()
                .system(s -> s.text("Eres un experto. Responde a la pregunta del usuario usando el contexto proporcionado. Debes usar estrictamente el siguiente formato JSON: {format}")
                        .param("format", format))
                .advisors(qaAdvisor)
                .user(u -> u.text("Pregunta original: {msg}\nPregunta expandida: {exp}")
                        .param("msg", message)
                        .param("exp", expandedQuery))
                .call()
                .content();

        RespuestaRAG respuestaEstructurada = converter.convert(rawResponse);

        return ResponseEntity.ok(respuestaEstructurada);
    }
}
