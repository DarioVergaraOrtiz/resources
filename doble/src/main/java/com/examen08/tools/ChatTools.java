package com.examen08.tools;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import java.util.function.Function;
import java.util.List;

@Configuration
public class ChatTools {

    public record TemaTesis(String titulo, String autor, String abstractTesis) {}

    public record ConsultaTemaRequest(String topico) {}

    @Bean("consultarTemasSimilares")
    @Description("Consulta la base de datos de proyectos de titulación y temas de tesis similares basados en un tópico.")
    public Function<ConsultaTemaRequest, List<TemaTesis>> consultarTemasSimilares() {
        return request -> {
            System.out.println(">>> [TOOL EXECUTION] Buscando temas similares para: " + request.topico());
            
            return List.of(
                new TemaTesis("Aplicación de IA en Salud", "Juan Perez", "Uso de RAG para diagnosticos."),
                new TemaTesis("Detección de fraude con Machine Learning", "Maria Gomez", "Clasificación de transacciones bancarias.")
            );
        };
    }
}
