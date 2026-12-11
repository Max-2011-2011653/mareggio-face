plugins {
    id("com.android.application")
}

android {
    namespace = "it.mareggio.face"
    compileSdk = 34

    defaultConfig {
        applicationId = "it.mareggio.curva"
        minSdk = 33
        targetSdk = 34
        versionCode = 12
        versionName = "3.1"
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
