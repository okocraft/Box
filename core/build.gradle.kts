plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxItemProvider)
    compileOnly(projects.boxStorageApi)
    implementation(libs.configapi.serialization.record)

    testImplementation(projects.boxApi)
    testImplementation(projects.boxItemProvider)
    testImplementation(projects.boxStorageApi)
    testImplementation(projects.boxTestSharedClasses)
}
