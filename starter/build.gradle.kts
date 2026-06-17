plugins {
    kotlin("jvm")
    id("io.spring.dependency-management")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:3.3.5")
    }
}

dependencies {
    api(project(":autoconfigure"))
    api("org.springframework.boot:spring-boot-starter-web")
}

kotlin {
    jvmToolchain(21)
}
