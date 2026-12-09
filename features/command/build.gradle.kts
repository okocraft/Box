plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

publication {
    description = "Box: the command feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxStorageApi)

    testImplementation(projects.boxTestSharedClasses)

    implementation(libs.codec4j.io.gson) {
        exclude("com.google.code.gson", "gson")
    }

    testImplementation(projects.boxTestSharedClasses)
}

tasks.javadoc {
    include("net/okocraft/box/feature/command/event/stock/**")
}
