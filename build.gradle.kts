plugins {
    java
}

group = "dev.nototem"
version = "1.1.0"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    // Oldest supported version: the same jar also runs on newer Paper (26.x)
    compileOnly("io.papermc.paper:paper-api:1.21.1-R0.1-SNAPSHOT")
}

tasks.withType<JavaCompile> {
    // Java 21 bytecode: runs on Paper 1.21.1 and on newer servers. JDK 21 or newer can build it.
    options.release.set(21)
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand("version" to project.version)
    }
}
