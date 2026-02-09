pluginManagement {
    repositories {
        google()
        mavenCentral()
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

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "CurrencyTracker"

// App
include(":app")

// Core
include(":core:database")
include(":core:network")
include(":core:ui")

// Features
include(":feature:currency-list:impl")
include(":feature:currency-list:api")

include(":feature:favorites:impl")
include(":feature:favorites:api")

include(":feature:filter:impl")
include(":feature:filter:api")