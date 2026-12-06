import org.gradle.api.attributes.Attribute

plugins {
    // Applied in the modules: loaded here once, so that the modules share the plugin classes (and Spotless' build service)
    alias(libs.plugins.javaLib) apply false
    alias(libs.plugins.jcommon) apply false
    alias(libs.plugins.paperPlugin) apply false
}

// GitHub Pages serves staging/maven (staging/maven-snapshot for a SNAPSHOT) as the Maven repository of Box.
// The published modules stage their files in the layout of a Maven repository (maven-publication); this collects them.
val pagesModules = configurations.dependencyScope("pagesModules")
val stagedModules = configurations.resolvable("pagesStagedModules") {
    extendsFrom(pagesModules.get())
    attributes.attribute(Attribute.of("dev.siroshun.gradle.plugins.publication", String::class.java), "maven-repository")
}
val publishedModules = listOf(
    projects.boxApi,
    projects.boxStorageApi, projects.boxStorageDatabase, projects.boxStorageYaml,
    projects.boxAutostoreFeature, projects.boxCategoryFeature, projects.boxCommandFeature, projects.boxCraftFeature,
    projects.boxGuiFeature, projects.boxNotifierFeature, projects.boxOverflowFeature, projects.boxStatsFeature,
    projects.boxStickFeature
)
dependencies {
    publishedModules.forEach { add("pagesModules", it) }
}

tasks.register<Sync>("publishToPages") {
    group = "publishing"
    description = "Collects the published modules into staging/maven (staging/maven-snapshot for a SNAPSHOT), the Maven repository on GitHub Pages."
    from(stagedModules)
    val dirName = if (project.version.toString().endsWith("-SNAPSHOT")) "maven-snapshot" else "maven"
    into(layout.projectDirectory.dir("staging/$dirName"))
    // Sync would remove the other versions that are already there.
    preserve { include("**") }
}
