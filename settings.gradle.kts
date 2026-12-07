pluginManagement {
    repositories {
        maven(url = "https://maven.bitsycore.com/releases") { content { includeGroupByRegex("com\\.bitsycore(\\..*)?") } }
        maven(url = "https://jitpack.io")
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven(url = "https://maven.bitsycore.com/releases") { content { includeGroupByRegex("com\\.bitsycore(\\..*)?") } }
        maven(url = "https://jitpack.io")
    }
}

rootProject.name = "RemixIcon-Kmp"
include(":core")
include(":svg-to-compose")
