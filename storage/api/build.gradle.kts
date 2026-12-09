plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }

publication {
    description = "Box: the storage API."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    implementation(libs.configapi.serialization.record)
    implementation(projects.boxApi)
    implementation(projects.boxItemProvider)
    implementation(libs.configapi.codec)
    implementation(libs.codec4j.io.gson) {
        exclude("com.google.code.gson", "gson")
    }
    implementation(libs.codec4j.io.gzip)
}
