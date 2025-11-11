plugins {
    `android-library`
    `kotlin-android`
}

apply<MainGradlePlugin>()

android {
    namespace = "com.zoryon.core.di"
}

dependencies {

    modData()
}