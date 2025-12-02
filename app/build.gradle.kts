plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    kotlin("kapt")
}

android {
    namespace = "com.example.test_lab_week_12"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.test_lab_week_12"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

    // ⬅️ FIX: SAMAIN VERSI JAVA/JVM TARGET
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17 // ⬅️ GANTI KE 17
        targetCompatibility = JavaVersion.VERSION_17 // ⬅️ GANTI KE 17
    }
    kotlinOptions {
        jvmTarget = "17" // ⬅️ GANTI KE "17"
    }

    // ... (Blok-blok lain jika ada)
}

dependencies {
    // Dependencies yang pakai libs.
    implementation(libs.androidx.recyclerview)
    implementation(libs.glide)
    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // Retrofit & Moshi (FIXED: Hardcode untuk menghindari error libs.versions.toml)
    implementation(libs.retrofit)
    implementation("com.squareup.retrofit2:converter-moshi:2.9.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0")
    kapt("com.squareup.moshi:moshi-kotlin-codegen:1.15.0")
}