plugins {
    id("kotlin-kapt")
    id("com.android.application")
    id("com.google.dagger.hilt.android")
    kotlin("android")
    kotlin("plugin.compose")
}

android {
    namespace = "com.zoryon.zoravaultclient"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.zoryon.zoravaultclient"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_18
        targetCompatibility = JavaVersion.VERSION_18
    }
    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_18)
        }
    }
    buildFeatures {
        compose = true
    }
}

hilt {
    enableAggregatingTask = false
}

dependencies {

    implementation(Dependencies.hiltNavigation)
    ktx()
    junit()
    dagger()
    espresso()
    compose()
    inject()

    // Modules
    modData()
    modDI()

    modFeature()
    modAuth()
    modHome()
}
