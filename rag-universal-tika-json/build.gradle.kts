plugins {
    java
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
    id("io.freefair.lombok") version "9.5.0"
}

group = "com.uce.taller.examen"
version = "1.0.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

extra["springAiVersion"] = "2.0.0"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    implementation("org.springframework.ai:spring-ai-starter-model-openai")

    // Tika Document Reader (Universal: Excel, Word, PDF, CSV)
    implementation("org.springframework.ai:spring-ai-tika-document-reader")

    // Embeddings ONNX/Transformers
    implementation("org.springframework.ai:spring-ai-starter-model-transformers")

    // Vector Store Qdrant
    implementation("org.springframework.ai:spring-ai-starter-vector-store-qdrant")

    // Docker Compose
    runtimeOnly("org.springframework.boot:spring-boot-docker-compose")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

configurations.all {
    exclude(group = "ai.djl.pytorch")
}

/*
    - Método: POST
    - URL: http://localhost:8090/api/universal/ingest
    - Body: form-data
      * Key: file (File) -> Seleccionar .xlsx, .docx, .pdf o .csv

    - Método: POST
    - URL: http://localhost:8090/api/universal/extract
    - Body: raw -> JSON
      {
        "message": "Extrae el resumen del documento subido"
      }
    curl -X POST http://localhost:8090/api/universal/ingest -F 'file=@C:/ruta/al/documento.xlsx'
    curl -s -X POST http://localhost:8090/api/universal/extract -H "Content-Type: application/json" -d '{"message": "Extrae el resumen"}'

*/
