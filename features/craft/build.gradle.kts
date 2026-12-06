plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }

publication {
    description = "Box: the craft feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    implementation(libs.configapi.serialization.record)
    implementation(projects.boxApi)
    implementation(projects.boxGuiFeature)
}

tasks.javadoc {
    include("net/okocraft/box/feature/craft/package-info.java")
    include("net/okocraft/box/feature/craft/RecipeRegistry.java")
    include("net/okocraft/box/feature/craft/event/**")
    include("net/okocraft/box/feature/craft/model/**")
}
