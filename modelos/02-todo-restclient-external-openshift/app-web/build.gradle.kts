plugins {
    id("java")
    id("io.quarkus") version "3.35.2"
}

group = "org.examen02"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val quarkusVersion = "3.35.2"

dependencies {
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:${quarkusVersion}"))
    implementation("io.quarkus:quarkus-rest")
    implementation("io.quarkus:quarkus-arc")
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-parameters")
}
