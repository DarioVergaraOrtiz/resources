package com.examen05.service.ingestion;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.io.File;

@ApplicationScoped
@Named("excelIngestionService")
public class ExcelIngestionService {

    public Document extractTextFromExcelOrOthers(File file) {
        System.out.println("Extrayendo texto con Tika (LangChain4j) de: " + file.getName());
        return FileSystemDocumentLoader.loadDocument(file.toPath(), new ApacheTikaDocumentParser());
    }
}
