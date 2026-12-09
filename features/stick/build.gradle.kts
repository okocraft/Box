plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
    mockito(libs.mockito)
}

publication {
    description = "Box: the stick feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    testImplementation(projects.boxTestSharedClasses)
    compileOnly(projects.boxApi)
    compileOnly(projects.boxGuiFeature)
    compileOnly(libs.lwc)
    compileOnly(libs.bolt.bukkit)
    compileOnly(libs.bolt.common)
    compileOnly(libs.coreprotect)
    compileOnly(libs.worldguard) {
        exclude("com.google.guava", "guava")
        exclude("com.google.code.gson", "gson")
        exclude("it.unimi.dsi", "fastutil")
    }
}

tasks.javadoc {
    include("net/okocraft/box/feature/stick/StickFeature.java")
    include("net/okocraft/box/feature/stick/package-info.java")
    include("net/okocraft/box/feature/stick/event/StickContainerChangeEvent.java")
    include("net/okocraft/box/feature/stick/event/stock/**")
    include("net/okocraft/box/feature/stick/item/**")
}
