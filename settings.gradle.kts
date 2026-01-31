@file:Suppress("PropertyName")

val project_name: String? by settings

rootProject.name = project_name ?: "default-name"

// Pull all of these values from either gradle.properties or --project-prop (-P)
val artifactory_user: String by settings
val artifactory_password: String by settings
val cache_remote: String? by settings
val cache_remote_push: String? by settings

pluginManagement {
    repositories {
        gradlePluginPortal()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

buildCache {
    local {
        isEnabled = false
    }
}
