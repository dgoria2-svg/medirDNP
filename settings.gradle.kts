pluginManagement {
    repositories {
        maven { url = uri("$rootDir/local-maven") }
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { url = uri("$rootDir/local-maven") }
        google()
        mavenCentral()
    }
}

rootProject.name = "medirDNP"
include(":app")
include(":opencv4100") // Ya tienes este módulo incluido