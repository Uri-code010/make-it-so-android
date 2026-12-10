pluginManagement {
    plugins {
        id("org.gradle.toolchains.foojay-resolver-convention") version "0.7.0"
    }
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention")
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "MakeItSo"
include(":app")
project(":app").projectDir = file("v1/start/app")
