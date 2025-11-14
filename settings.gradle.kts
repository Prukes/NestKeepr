rootProject.name = "nestkeepr"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://packages.confluent.io/maven/")
        maven("https://jitpack.io")
    }
}

include(":server")
include(":core")
include(":client")
