plugins {
    alias(libs.plugins.paperPlugin)
}

group = "net.okocraft.box.datagenerator"
version = "1.0"

val previousMinecraftVersion = "26.2"

repositories {
    mavenCentral()
}

paperPlugin {
    paper(libs.paper)
    jarName = "box-data-generator-${project.version}"
}

dependencies {
    implementation(projects.boxCategoryFeature)
    implementation(projects.boxItemProvider)
}

tasks {
    jar {
        manifest {
            attributes("paperweight-mappings-namespace" to "mojang")
        }
    }

    shadowJar {
        mergeServiceFiles()
    }

    runServer {
        systemProperty("com.mojang.eula.agree", "true")
        systemProperty("paper.disablePluginRemapping", "true")
        systemProperty("net.okocraft.box.datagenerator.auto-stop", "true")
        systemProperty(
            "net.okocraft.box.datagenerator.output.dir",
            layout.buildDirectory.dir("resources/generated-data").get().asFile.toPath().toAbsolutePath().toString()
        )
        systemProperty("net.okocraft.box.datagenerator.previous-version", previousMinecraftVersion)
    }
}
