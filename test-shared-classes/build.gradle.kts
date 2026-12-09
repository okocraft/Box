plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    api(projects.boxApi)
    api(projects.boxItemProvider)
    api(projects.boxStorageApi)
    api(libs.junit.jupiter)
    api(libs.mockito)
    api(libs.paper)
    api(libs.slf4j.simple)
    api(libs.snakeyaml)
    implementation(libs.configapi.serialization.record)
    implementation(projects.boxCore)
}
