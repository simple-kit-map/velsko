plugins {
    id("java")
    id("xyz.jpenilla.run-velocity") version "3.0.2"
}
// https://github.com/jpenilla/run-task/
tasks {
    runVelocity {
        velocityVersion("3.4.0-SNAPSHOT")
    }
    jar {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
}

java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }

group = "cx.ctt.skm"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    compileOnly("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")
    compileOnly("com.velocitypowered:velocity-proxy:3.4.0-SNAPSHOT")
    annotationProcessor("com.velocitypowered:velocity-api:3.4.0-SNAPSHOT")
}

tasks.test {
    useJUnitPlatform()
}