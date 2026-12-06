pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

// Not in the modules: a module that declares a repository itself would not see the others.
dependencyResolutionManagement {
    repositories {
        mavenCentral()
        // Only what the Paper API's POM needs from the PaperMC repository; the rest comes from Maven Central.
        maven("https://repo.papermc.io/repository/maven-public/") {
            content {
                includeGroup("io.papermc.paper")
                includeGroup("io.papermc")
                includeGroup("com.mojang")
                includeGroup("net.md-5")
                includeGroupAndSubgroups("net.kyori")
            }
        }
        maven("https://maven.playpro.com/") {
            content { includeGroup("net.coreprotect") }
        }
        maven("https://repo.codemc.io/repository/maven-public/") {
            content {
                includeGroup("org.popcraft")
                includeGroup("com.griefcraft")
            }
        }
        maven("https://maven.enginehub.org/repo/") {
            content {
                includeGroupAndSubgroups("com.sk89q")
                includeGroupAndSubgroups("org.enginehub")
            }
        }
    }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "box"
val boxPrefix = rootProject.name

sequenceOf(
    "api",
    "core",
    "item-provider",
    "data-generator",
    "test-shared-classes"
).forEach {
    include("$boxPrefix-$it")
    project(":$boxPrefix-$it").projectDir = file(it)
}

val storagePrefix = "$boxPrefix-storage"

// storage
sequenceOf(
    "api",

    // implementations
    "database",
    "yaml"
).forEach {
    include(":$storagePrefix-$it")
    project(":$storagePrefix-$it").projectDir = file("./storage/$it")
}

val featureSuffix = "feature"

// features
sequenceOf(
    "autostore",
    "bemode",
    "category",
    "command",
    "craft",
    "gui",
    "notifier",
    "overflow",
    "stats",
    "stick"
).forEach {
    include("$boxPrefix-$it-$featureSuffix")
    project(":$boxPrefix-$it-$featureSuffix").projectDir = file("./features/$it")
}

include("$boxPrefix-bundle")
project(":$boxPrefix-bundle").projectDir = file("bundle")
