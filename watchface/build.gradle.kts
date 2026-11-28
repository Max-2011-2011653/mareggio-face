plugins {
    id("com.android.application")
}

android {
    namespace = "it.mareggio.face"
    compileSdk = 34

    defaultConfig {
        applicationId = "it.mareggio.face"
        minSdk = 33
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        getByName("debug") {
            storeFile = file("debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
