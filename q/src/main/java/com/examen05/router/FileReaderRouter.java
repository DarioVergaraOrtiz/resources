package com.examen05.router;

import org.apache.camel.builder.RouteBuilder;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FileReaderRouter extends RouteBuilder {

    @ConfigProperty(name = "app.ingestion.dir")
    String ingestionDir;

    @Override
    public void configure() throws Exception {

        String from = "file:%s?include=.*\\.xlsx?$&delay=5000&move=procesados".formatted(ingestionDir);

        from(from)
            .routeId("file-ingestion-route")
            .log(">>> Nuevo archivo detectado: ${file:name}")
            .bean("excelIngestionService")
            .bean("embeddingProcessorService")
            .log("<<< Archivo ${file:name} procesado correctamente.");
    }
}
