plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.hindengine.editor"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.hindengine.editor"
        minSdk = 26
        targetSdk = 34
        versionCode = 122
        versionName = "12.2.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}
