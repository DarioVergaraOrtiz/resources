plugins {
    id("java")
    id("io.quarkus") version "3.35.2"
    id("io.freefair.lombok") version "9.2.0"
}

group = "org.example"
version = "unspecified"

repositories {
    mavenCentral()
}

val quarkusVersion =  "3.35.2"


dependencies {
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:${quarkusVersion}"))

    // esa es la depedencia de REST
    implementation("io.quarkus:quarkus-rest")
    // es la depedencia de CDI
    implementation("io.quarkus:quarkus-arc")

    implementation("io.quarkus:quarkus-rest-jsonb")

    implementation("io.quarkus:quarkus-hibernate-orm")
    implementation("io.quarkus:quarkus-hibernate-orm-panache")
    implementation("io.quarkus:quarkus-jdbc-postgresql")

    //- service discovery
    implementation("io.quarkus:quarkus-smallrye-stork")
    // dependencia estática
//    implementation("io.smallrye.stork:stork-service-discovery-static-list")
    // dependencia dinámica
    implementation("io.smallrye.stork:stork-service-discovery-consul")



    implementation("io.quarkus:quarkus-rest-client-jsonb")
    implementation("io.quarkus:quarkus-rest-client")

    implementation("org.modelmapper:modelmapper:3.2.6")


    implementation("io.smallrye.reactive:smallrye-mutiny-vertx-consul-client")

    // Dependecia para Resilencia
    implementation("io.quarkus:quarkus-smallrye-fault-tolerance")

    // Telemetria
    implementation("io.quarkus:quarkus-micrometer-registry-prometheus")

    //-- Kubernetes
    implementation("io.quarkus:quarkus-kubernetes:3.37.2")
    implementation("io.quarkus:quarkus-container-image-jib")

}

// Soporte para java 25

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

// UT8 apra el tema de tildes

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-parameters")
}

tasks.test {
    useJUnitPlatform()
}