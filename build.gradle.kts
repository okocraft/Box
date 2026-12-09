plugins {
    // Applied in the modules: loaded here once, so that the modules share the plugin classes (and Spotless' build service)
    alias(libs.plugins.javaLib) apply false
    alias(libs.plugins.jcommon) apply false
    alias(libs.plugins.paperPlugin) apply false
    alias(libs.plugins.mavenRepository)
}

// GitHub Pages serves staging/maven (staging/maven-snapshot for a SNAPSHOT) as the Maven repository of Box.
// The published modules stage their files in the layout of a Maven repository (maven-publication); copyToMavenRepository collects them.
mavenRepository {
    modules(
        projects.boxApi.path,
        projects.boxStorageApi.path, projects.boxStorageDatabase.path, projects.boxStorageYaml.path,
        projects.boxAutostoreFeature.path, projects.boxCategoryFeature.path, projects.boxCommandFeature.path, projects.boxCraftFeature.path,
        projects.boxGuiFeature.path, projects.boxNotifierFeature.path, projects.boxOverflowFeature.path, projects.boxStatsFeature.path,
        projects.boxStickFeature.path
    )
    val dirName = if (project.version.toString().endsWith("-SNAPSHOT")) "maven-snapshot" else "maven"
    directory = layout.projectDirectory.dir("staging/$dirName")
}
