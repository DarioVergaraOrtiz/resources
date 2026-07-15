package com.examen07.service.ingestion;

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
        List<Document> documents = tikaReader.get();
        
        // Enrich with metadata for Advanced RAG Filtering
        for (Document doc : documents) {
            doc.getMetadata().put("source_file", file.getName());
            
            if (file.getName().toLowerCase().contains("financiero")) {
                doc.getMetadata().put("categoria", "finanzas");
            } else if (file.getName().toLowerCase().contains("tesis")) {
                doc.getMetadata().put("categoria", "academico");
            } else {
                doc.getMetadata().put("categoria", "general");
            }
            doc.getMetadata().put("anio", 2026);
        }
        
        return documents;
    }
}
