plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.whakecocoon"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.whakecocoon"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    buildFeatures {
        viewBinding = true
    }

}

dependencies {
    implementation("com.google.android.material:material:1.12.0")
}
