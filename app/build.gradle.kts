plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}


android {
    namespace = "com.mobile.kidozadtask"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.mobile.kidozadtask"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.2"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx.v1120)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.activity.compose.v180)
    implementation(libs.androidx.lifecycle.viewmodel.compose.v262)
    implementation(libs.androidx.lifecycle.runtime.ktx.v262)

    implementation(libs.androidx.ui.v152)
    implementation(libs.androidx.material3.v112)
    implementation(libs.androidx.foundation)
    implementation(libs.androidx.ui.tooling.preview.v152)
    debugImplementation(libs.ui.tooling)

    // Google Mobile Ads
    implementation(libs.play.services.ads.v2260)


}
