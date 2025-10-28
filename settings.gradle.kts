pluginManagement {
    repositories {
        google()       // repositório do AndroidX
        mavenCentral() // repositório do Maven
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "clinIA_v2"
include(":app")
