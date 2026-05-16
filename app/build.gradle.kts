plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    kotlin("kapt")
    id("com.google.dagger.hilt.android")
}

android {

    namespace = "com.example.weathersnap"

    compileSdk = 34

    defaultConfig {

        applicationId = "com.example.weathersnap"

        minSdk = 24
        targetSdk = 34

        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        compose = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.14"
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    packaging {
        resources {
            excludes += setOf(
                "/META-INF/AL2.0",
                "/META-INF/LGPL2.1"
            )
        }
    }
}

dependencies {

    // CORE
    implementation("androidx.core:core-ktx:1.13.1")

    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    implementation("androidx.activity:activity-compose:1.9.1")

    // COMPOSE
    implementation(platform("androidx.compose:compose-bom:2024.06.00"))

    implementation("androidx.compose.ui:ui")

    implementation("androidx.compose.ui:ui-graphics")

    implementation("androidx.compose.ui:ui-tooling-preview")

    implementation("androidx.compose.material3:material3")

    debugImplementation("androidx.compose.ui:ui-tooling")

    // NAVIGATION
    implementation("androidx.navigation:navigation-compose:2.8.0")

    // VIEWMODEL
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")

    // HILT
    implementation("com.google.dagger:hilt-android:2.52")

    kapt("com.google.dagger:hilt-compiler:2.52")

    implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    // RETROFIT
    implementation("com.squareup.retrofit2:retrofit:2.11.0")

    implementation("com.squareup.retrofit2:converter-gson:2.11.0")

    // OKHTTP
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")

    // ROOM
    implementation("androidx.room:room-runtime:2.6.1")

    implementation("androidx.room:room-ktx:2.6.1")

    kapt("androidx.room:room-compiler:2.6.1")

    // COIL
    implementation("io.coil-kt:coil-compose:2.7.0")
    implementation("io.coil-kt:coil-compose:2.6.0")

    // CAMERAX
    implementation("androidx.camera:camera-camera2:1.3.4")

    implementation("androidx.camera:camera-lifecycle:1.3.4")

    implementation("androidx.camera:camera-view:1.3.4")

    implementation("androidx.camera:camera-core:1.3.4")
    implementation("com.google.android.material:material:1.12.0")
}