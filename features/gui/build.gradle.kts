plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }

publication {
    description = "Box: the GUI feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxCategoryFeature)
}

tasks.javadoc {
    include("net/okocraft/box/feature/gui/api/**")
}
