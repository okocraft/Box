plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 25 }
tests {
    junit(libs.junit.bom)
}

publication {
    description = "Box: the category feature."
    github("okocraft/Box")
    gplV3()
    developer("Siroshun09")
    developer("lazy_gon")
}

dependencies {
    implementation(projects.boxApi)

    testImplementation(projects.boxTestSharedClasses)
}

tasks.javadoc {
    include("net/okocraft/box/feature/category/api/**")
}
