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

    // MCP Client Starter
    implementation("org.springframework.ai:spring-ai-starter-mcp-client")

    // PDF Reader
    implementation("org.springframework.ai:spring-ai-pdf-document-reader")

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
    - URL: http://localhost:8090/api/ingest
    - Body: form-data
      * Key: file     (File) -> Seleccionar PDF
      * Key: facultad (Text) -> "computacion"

    - Método: POST
    - URL: http://localhost:8090/api/chat
    - Headers:
      * Key: X_AI_CONVERSATION_ID  |  Value: conv_01
    - Body: raw -> JSON
      {
        "message": "De que trata la memoria conversacional en Spring AI?"
      }

    - Método: POST
    - URL: http://localhost:8090/api/mcp/chat
    - Body: raw -> JSON
      {
        "message": "Utiliza tu herramienta para consultar el estado del estudiante con cedula 1720001111"
      }

    curl -X POST http://localhost:8090/api/ingest -F 'file=@C:/ruta/al/archivo.pdf' -F "facultad=computacion"
    curl -s -X POST http://localhost:8090/api/chat -H "Content-Type: application/json" -H "X_AI_CONVERSATION_ID: conv_01" -d '{"message": "De que trata la memoria conversacional en Spring AI?"}'
    curl -s -X POST http://localhost:8090/api/mcp/chat -H "Content-Type: application/json" -d '{"message": "Utiliza tu herramienta para consultar el estado del estudiante con cedula 1720001111"}'
