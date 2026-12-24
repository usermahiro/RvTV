plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.rvtv"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.rvtv"
        minSdk = 24
        targetSdk = 34
        versionCode = 22
        versionName = "1.1.11"

        // Firebase project configuration is kept in res/values/strings.xml for
        // parity with the original APK (no google-services.json is shipped).
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    androidResources {
        // assets/splash.html and the bundled JS solvers must stay uncompressed
        // for WebView file:// loading where relevant.
        noCompress += listOf("prof", "profm")
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.fragment)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.recyclerview)
    implementation(libs.androidx.swiperefreshlayout)
    implementation(libs.androidx.drawerlayout)
    implementation(libs.material)

    implementation(libs.media3.exoplayer)
    implementation(libs.media3.exoplayer.hls)
    implementation(libs.media3.datasource.okhttp)
    implementation(libs.media3.ui)
    implementation(libs.okhttp)
    implementation(libs.glide)

    implementation(platform(libs.firebase.bom))
    implementation("com.google.firebase:firebase-analytics")
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-perf")
    implementation("com.google.firebase:firebase-remoteconfig")
    implementation("com.google.firebase:firebase-storage")
    implementation("com.google.firebase:firebase-sessions")
    implementation(libs.kotlinx.coroutines.android)
}
