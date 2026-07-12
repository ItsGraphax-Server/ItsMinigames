plugins {
    id("java-library")
    id("xyz.jpenilla.run-paper") version "3.0.2"
    id("com.gradleup.shadow") version "9.4.2"
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://jitpack.io")
    maven("https://eldonexus.de/repository/maven-public")
    maven("https://oss.sonatype.org/content/repositories/snapshots")
    maven("https://repo.tcoded.com/releases")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.1.2.build.+")

    implementation("net.megavex:scoreboard-library-api:2.7.4")
    runtimeOnly("net.megavex:scoreboard-library-implementation:2.7.4")
    shadow("net.megavex:scoreboard-library-api:2.7.4")

    implementation("de.itsgraphax:GrphxLib:1.4.0")
    shadow("de.itsgraphax:GrphxLib:1.4.0")

    compileOnly("net.strokkur.commands:annotations-paper:2.1.1")
    annotationProcessor("net.strokkur.commands:processor-paper:2.1.1")

    compileOnly("me.devnatan:inventory-framework-platform-bukkit:3.7.1")
    runtimeOnly("me.devnatan:inventory-framework-platform-bukkit:3.7.1")
    compileOnly("me.devnatan:inventory-framework-platform-paper:3.7.1")
    runtimeOnly("me.devnatan:inventory-framework-platform-paper:3.7.1")
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(25)
}

tasks {
    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion("26.1.2")
        jvmArgs("-Xms2G", "-Xmx2G")
    }

    processResources {
        val props = mapOf("version" to version)
        filesMatching("paper-plugin.yml") {
            expand(props)
        }
    }
}
