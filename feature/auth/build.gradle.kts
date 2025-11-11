plugins {
    id("com.android.library")
    kotlin("android")
    kotlin("plugin.compose")
}

apply<MainGradlePlugin>()

android {
    namespace = "com.zoryon.auth"

    buildFeatures {
        compose = true
    }
}

dependencies {
    compose()
    navigation()

    modData()
}