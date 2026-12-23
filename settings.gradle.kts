pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenLocal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "snoty-extension-template"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://maven.snoty.me/snapshots")
    }
    versionCatalogs {
        create("snotyLibs") {
            from("me.snoty:versions:${settings.extra["snoty.version"] ?: error("snoty.version not set")}")
        }
    }
}
