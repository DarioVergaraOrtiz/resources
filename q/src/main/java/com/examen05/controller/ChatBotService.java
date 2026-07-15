package com.examen05.controller;

import io.quarkiverse.langchain4j.RegisterAiService;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import io.smallrye.mutiny.Multi;

@RegisterAiService
public interface ChatBotService {

    @SystemMessage("""
        Eres un asistente virtual de la Universidad.
        Responde de manera profesional.
        Utiliza la información proporcionada en el contexto para responder a las preguntas de los estudiantes.
        Si te piden recomendaciones de temas de tesis, utiliza tus herramientas disponibles.
        """)
    Multi<String> chat(@UserMessage String message);

}
