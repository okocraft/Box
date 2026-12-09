plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
}

publication {
    description = "Box: the database storage."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    implementation(libs.configapi.serialization.record)
    implementation(projects.boxApi)
    implementation(projects.boxItemProvider)
    implementation(projects.boxStorageApi)

    implementation(libs.configapi.format.binary)

    testImplementation(projects.boxTestSharedClasses)
    testRuntimeOnly(libs.sqlite.jdbc)
}
