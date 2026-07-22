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
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

/*
    - Método: POST
    - URL: http://localhost:8090/api/chat/stream
    - Body: raw -> JSON
      {
        "message": "Explica que es Spring Boot de forma detallada"
      }

    curl -N -X POST http://localhost:8090/api/chat/stream -H "Content-Type: application/json" -d '{"message": "Explica que es Spring Boot"}'
*/
