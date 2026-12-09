plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
}

publication {
    description = "Box: the overflow feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxStorageApi)

    testImplementation(projects.boxCore)
    testImplementation(projects.boxTestSharedClasses)
}
