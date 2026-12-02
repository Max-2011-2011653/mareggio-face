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
        versionCode = 7
        versionName = "2.6"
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
