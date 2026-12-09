plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

publication {
    description = "The API of Box."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

tasks.javadoc {
    include("net/okocraft/box/api/**")
}

dependencies {
    // These reach every other module through projects.boxApi.
    api(libs.configapi.format.yaml) {
        exclude("org.yaml", "snakeyaml")
    }
    api(libs.event4j)
    api(libs.mcmsgdef)
    compileOnlyApi(libs.paper)
    implementation(libs.configapi.serialization.record)

    testImplementation(projects.boxTestSharedClasses)
}
