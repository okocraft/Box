plugins {
    alias(libs.plugins.paperPlugin)
}

repositories {
    mavenCentral()
}

tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

paperPlugin {
    paper(libs.paper)
    paperDescriptor()
    jarName = "Box-${project.version}"
}

dependencies {
    implementation(projects.boxApi)
    implementation(projects.boxCore)
    implementation(projects.boxItemProvider)
    implementation(projects.boxStorageApi)
    implementation(projects.boxStorageDatabase)
    implementation(projects.boxStorageYaml)
    implementation(projects.boxAutostoreFeature)
    implementation(projects.boxBemodeFeature)
    implementation(projects.boxCategoryFeature)
    implementation(projects.boxCommandFeature)
    implementation(projects.boxCraftFeature)
    implementation(projects.boxGuiFeature)
    implementation(projects.boxNotifierFeature)
    implementation(projects.boxOverflowFeature)
    implementation(projects.boxStatsFeature)
    implementation(projects.boxStickFeature)

    testImplementation(projects.boxTestSharedClasses)
}

tasks {
    // VersionCommand reads the version from the manifest of the plugin jar.
    jar {
        manifest {
            attributes("Implementation-Version" to project.version.toString())
        }
    }

    shadowJar {
        mergeServiceFiles()
    }

    runServer {
        systemProperty("com.mojang.eula.agree", "true")
        systemProperty("paper.disablePluginRemapping", "true")
    }
}
