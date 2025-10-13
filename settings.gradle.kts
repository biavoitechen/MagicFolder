pluginManagement {
    repositories {
<<<<<<< HEAD
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
=======
        google()
>>>>>>> b279252 (Versão estável do MagicFolder - CRUD funcional com Compose)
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
<<<<<<< HEAD

rootProject.name = "MagicFolder"
include(":app")
 
=======
rootProject.name = "MagicFolder"
include(":app")
>>>>>>> b279252 (Versão estável do MagicFolder - CRUD funcional com Compose)
