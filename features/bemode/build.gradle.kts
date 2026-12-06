plugins {
    `java-library`
    alias(libs.plugins.jcommon)
}

jdk { release = 25 }

dependencies {
    compileOnly(projects.boxApi)
    compileOnly(projects.boxGuiFeature)
}
