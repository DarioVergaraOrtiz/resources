package com.examen04.service.ingestion;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class ExcelIngestionService {

    public List<Document> extractTextFromExcelOrOthers(File file) {
        FileSystemResource resource = new FileSystemResource(file);
        TikaDocumentReader tikaReader = new TikaDocumentReader(resource);
        
        System.out.println("Extrayendo texto con Tika de: " + file.getName());
        return tikaReader.get();
    }
}
