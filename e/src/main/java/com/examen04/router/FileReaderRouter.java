package com.examen04.router;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileReaderRouter extends RouteBuilder {

    @Value("${app.ingestion.dir}")
    private String ingestionDir;

    @Override
    public void configure() throws Exception {

        String from = "file:%s?antInclude=*.xlsx&delay=1000&move=procesados".formatted(ingestionDir);

        from(from)
            .routeId("file-ingestion-route")
            .log(">>> Nuevo archivo detectado: ${file:name}")
            .bean("excelIngestionService")
            .bean("embeddingProcessorService")
            .log("<<< Archivo ${file:name} procesado correctamente.");
    }
}
