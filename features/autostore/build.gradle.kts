plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

publication {
    description = "Box: the auto-store feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxGuiFeature)
    compileOnly(libs.coreprotect)

    testImplementation(projects.boxApi)
    testImplementation(projects.boxGuiFeature)
    testImplementation(projects.boxTestSharedClasses)
}

tasks.javadoc {
    include("net/okocraft/box/feature/autostore/AutoStoreFeature.java")
    include("net/okocraft/box/feature/autostore/AutoStoreSettingProvider.java")
    include("net/okocraft/box/feature/autostore/package-info.java")
    include("net/okocraft/box/feature/autostore/event/AutoStoreItemEvent.java")
    include("net/okocraft/box/feature/autostore/setting/**")
}
