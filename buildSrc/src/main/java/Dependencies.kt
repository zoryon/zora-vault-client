import implementation
import org.gradle.api.artifacts.dsl.DependencyHandler
import org.gradle.kotlin.dsl.project
import kotlin.lazy

object Dependencies {
    val coreKtx by lazy { "androidx.core:core-ktx:${Versions.CORE_KTX}" }
    val lifecycleRuntimeKtx by lazy { "androidx.lifecycle:lifecycle-runtime-ktx:${Versions.LIFECYCLE_RUNTIME_KTX}" }
    val activityCompose by lazy { "androidx.activity:activity-compose:${Versions.ACTIVITY_COMPOSE}" }
    val composeBom by lazy { "androidx.compose:compose-bom:${Versions.COMPOSE_BOM}" }
    val composeUi by lazy { "androidx.compose.ui:ui" }
    val composeUiGraphics by lazy { "androidx.compose.ui:ui-graphics" }
    val composeUiToolingPreview by lazy { "androidx.compose.ui:ui-tooling-preview" }
    val composeNavigation by lazy { "androidx.navigation:navigation-compose:${Versions.COMPOSE_NAVIGATION}" }
    val composeMaterial3 by lazy { "androidx.compose.material3:material3" }
    val junit by lazy { "junit:junit:${Versions.JUNIT}" }
    val androidTestExtJunit by lazy { "androidx.test.ext:junit:${Versions.ANDROID_TEST_EXT_JUNIT}" }
    val espressoCore by lazy { "androidx.test.espresso:espresso-core:${Versions.ESPRESSO_CORE}" }
    val composeUiTestJunit4 by lazy { "androidx.compose.ui:ui-test-junit4" }
    val composeUiTooling by lazy { "androidx.compose.ui:ui-tooling" }
    val composeUiTestManifest by lazy { "androidx.compose.ui:ui-test-manifest" }
    val appcompat by lazy { "androidx.appcompat:appcompat:${Versions.APPCOMPACT}" }
    val googleMaterial1 by lazy { "com.google.android.material:material:${Versions.GOOGLE_MATERIAL1}" }
    val securityCrypto by lazy { "androidx.security:security-crypto:${Versions.SECURITY_CRYPTO}" }
    val daggerHiltAndroid by lazy { "com.google.dagger:hilt-android:${Versions.DAGGER_HILT_ANDROID}" }
    val daggerHiltCompiler by lazy { "com.google.dagger:hilt-compiler:${Versions.DAGGER_HILT_COMPILER}" }
    val daggerHiltAgp by lazy { "com.google.dagger:hilt-android-gradle-plugin:${Versions.DAGGER_HILT_AGP}" }
    val datastore by lazy { "androidx.datastore:datastore-preferences:${Versions.DATASTORE}" }
    val hiltNavigation by lazy { "androidx.hilt:hilt-navigation-compose:${Versions.HILT_NAVIGATION}" }
    val javaxInject by lazy { "javax.inject:javax.inject:${Versions.JAVAX_INJECT}" }
}

// Dependency functions
fun DependencyHandler.dagger() {
    implementation(Dependencies.daggerHiltAndroid)
    kapt(Dependencies.daggerHiltCompiler)
}

fun DependencyHandler.compose() {
    implementation(Dependencies.activityCompose)
    implementation(platform(Dependencies.composeBom))
    implementation(Dependencies.composeUi)
    implementation(Dependencies.composeUiGraphics)
    implementation(Dependencies.composeUiToolingPreview)
    implementation(Dependencies.composeNavigation)
    implementation(Dependencies.composeMaterial3)
    androidTestImplementation(Dependencies.composeUiTestJunit4)
    debugImplementation(Dependencies.composeUiTooling)
    debugImplementation(Dependencies.composeUiTestManifest)
    androidTestImplementation(platform(Dependencies.composeBom))
}

fun DependencyHandler.junit() {
    testImplementation(Dependencies.junit)
    androidTestImplementation(Dependencies.androidTestExtJunit)
}

fun DependencyHandler.ktx() {
    implementation(Dependencies.coreKtx)
    implementation(Dependencies.lifecycleRuntimeKtx)
}

fun DependencyHandler.espresso() {
    androidTestImplementation(Dependencies.espressoCore)
}

fun DependencyHandler.security() {
    implementation(Dependencies.securityCrypto)
}

fun DependencyHandler.appcompat() {
    implementation(Dependencies.appcompat)
}

fun DependencyHandler.inject() {
    implementation(Dependencies.javaxInject)
}

fun DependencyHandler.navigation() {
    implementation(Dependencies.hiltNavigation)
}

object Modules {
    const val CORE = ":core"
    const val DATA = ":core:data"
    const val DI = ":core:di"
    const val DOMAIN = ":core:domain"
    const val UTILS = ":core:utils"
    const val FEATURE = ":feature"
    const val AUTH = ":feature:auth"
    const val HOME = ":feature:home"
}

// Module functions
fun DependencyHandler.modCore() {
    implementation(project(Modules.CORE))
}

fun DependencyHandler.modData() {
    implementation(project(Modules.DATA))
}

fun DependencyHandler.modDI() {
    implementation(project(Modules.DI))
}

fun DependencyHandler.modDomain() {
    implementation(project(Modules.DOMAIN))
}

fun DependencyHandler.modUtils() {
    implementation(project(Modules.UTILS))
}

fun DependencyHandler.modFeature() {
    implementation(project(Modules.FEATURE))
}

fun DependencyHandler.modAuth() {
    implementation(project(Modules.AUTH))
}

fun DependencyHandler.modHome() {
    implementation(project(Modules.HOME))
}