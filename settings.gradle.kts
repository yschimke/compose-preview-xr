pluginManagement {
  providers.gradleProperty("composeAiToolsCheckout").orNull?.let {
    includeBuild(file(it).resolve("gradle-plugin"))
  }
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    gradlePluginPortal()
    mavenCentral()
  }
}

dependencyResolutionManagement {
  repositories {
    google {
      mavenContent {
        includeGroupAndSubgroups("androidx")
        includeGroupAndSubgroups("com.android")
        includeGroupAndSubgroups("com.google")
      }
    }
    mavenCentral()
    exclusiveContent {
      forRepository { maven("https://repo.gradle.org/gradle/libs-releases") }
      filter { includeModule("org.gradle", "gradle-tooling-api") }
    }
  }
}

rootProject.name = "compose-preview-xr"

include(":renderer-xr")
project(":renderer-xr").projectDir = file("renderers/xr")

include(":samples:xr-spatial")
