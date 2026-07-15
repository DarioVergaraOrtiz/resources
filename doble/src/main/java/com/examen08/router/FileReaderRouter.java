package com.examen08.router;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileReaderRouter extends RouteBuilder {

    @Value("${app.ingestion.dir}")
    private String ingestionDir;

    public void configure() throws Exception {

        String dirOne = "file:%s/collection_one?antInclude=*.xlsx&delay=1000&move=procesados".formatted(ingestionDir);
        String dirTwo = "file:%s/collection_two?antInclude=*.xlsx&delay=1000&move=procesados".formatted(ingestionDir);

        from(dirOne)
            .routeId("file-ingestion-route-one")
            .log(">>> Nuevo archivo detectado en collection_one: ${file:name}")
            .bean("excelIngestionService")
            .bean("embeddingProcessorService", "processAndStoreOne")
            .log("<<< Archivo ${file:name} procesado correctamente en collection_one.");

        from(dirTwo)
            .routeId("file-ingestion-route-two")
            .log(">>> Nuevo archivo detectado en collection_two: ${file:name}")
            .bean("excelIngestionService")
            .bean("embeddingProcessorService", "processAndStoreTwo")
            .log("<<< Archivo ${file:name} procesado correctamente en collection_two.");
    }
}
