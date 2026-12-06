plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
}

publication {
    description = "Box: the stats feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxGuiFeature)
    compileOnly(projects.boxStorageApi)
    compileOnly(projects.boxStorageDatabase)
    testImplementation(projects.boxTestSharedClasses)
    testImplementation(projects.boxStorageDatabase)
    testRuntimeOnly(libs.sqlite.jdbc)
}
