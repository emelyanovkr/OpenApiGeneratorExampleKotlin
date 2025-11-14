plugins {
    kotlin("jvm") version "1.9.25"
    kotlin("plugin.spring") version "1.9.25"
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.openapi.generator") version "7.16.0"
}

group = "com.fidd.api"
version = "1.0.0"

repositories {
    mavenCentral()
}


kotlin {
    jvmToolchain(21)
}

// see https://openapi-generator.tech/docs/generators/kotlin-spring
openApiGenerate {
    generatorName.set("kotlin-spring")
    inputSpec.set("$rootDir/openapi/api.yaml")
    outputDir.set("$buildDir/generated")
    apiPackage.set("com.fidd.api.controller")
    modelPackage.set("com.fidd.api.model")
    invokerPackage.set("com.fidd.api.invoker")
    // see https://openapi-generator.tech/docs/generators/kotlin/#config-options
    configOptions.set(
        mapOf(
            "useSpringBoot3" to "true",
            "interfaceOnly" to "false",
            "delegatePattern" to "false",
            "skipDefaultInterface" to "false",
            "useResponseEntity" to "true",
            "useDataClasses" to "true",
            "serializationLibrary" to "jackson",
            "dateLibrary" to "java8",
            "serializableModel" to "true",
            "useTags" to "true",
            "useOptional" to "false",
        )
    )
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")

    implementation(kotlin("stdlib"))
    implementation(kotlin("reflect"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.10")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation(kotlin("test"))
}


kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}