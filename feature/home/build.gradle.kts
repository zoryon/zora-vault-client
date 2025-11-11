plugins {
    id("com.android.library")
    kotlin("android")
    kotlin("plugin.compose")
}

apply<MainGradlePlugin>()

android {
    namespace = "com.zoryon.home"

    buildFeatures {
        compose = true
    }
}

dependencies {
    compose()
}