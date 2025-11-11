// Top-level build file where you can add configuration options common to all sub-projects/modules.
buildscript {
    repositories {
        google()
        mavenCentral()
    }

    dependencies {
        classpath(Dependencies.daggerHiltAgp)
    }
}

plugins {
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.21" apply false
}