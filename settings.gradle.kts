pluginManagement {
    repositories {
        gradlePluginPortal()   // Needed for plugins
        google()               // Needed for AGP
        mavenCentral()         // Optional for other dependencies
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ClassActivity3"
include(":app")
