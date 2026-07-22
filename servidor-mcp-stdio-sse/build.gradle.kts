plugins {
    java
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.uce.taller.mcp"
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
    implementation("org.springframework.ai:spring-ai-starter-mcp-server-webmvc")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:${property("springAiVersion")}")
    }
}

/*
    npx -y @modelcontextprotocol/inspector http://localhost:8090/mcp

    - En application.yml cambiar a:
      spring.main.web-application-type: none
      spring.main.banner-mode: off
      logging.level.root: ERROR
    - Compilar JAR: ./gradlew bootJar
    - Probar en Inspector MCP:
      Command: cmd.exe
      Arguments: /c java -jar C:\10moSemestre\TallerIII\modelos\servidor-mcp-stdio-sse\build\libs\servidor-mcp-stdio-sse-1.0.0.jar
*/
