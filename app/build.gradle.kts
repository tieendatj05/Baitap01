plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Giữ nguyên plugin Compose nếu project được tạo bằng nó
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.baitap01"
    compileSdk = 34 // Phiên bản ổn định

    defaultConfig {
        applicationId = "com.example.baitap01"
        minSdk = 24
        targetSdk = 34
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
    compileOptions {
        // LỖI ĐÃ KHẮC PHỤC: Thêm "JavaVersion." vào trước VERSION_11
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        // Bật cả Compose và ViewBinding (nên dùng cho Views)
        compose = true
        viewBinding = true
    }
}

dependencies {
    // === DEPENDENCY CHO VIEWS TRUYỀN THỐNG ===
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Thư viện Bo tròn hình ảnh
    implementation("de.hdodenhof:circleimageview:3.1.0")

    // === DEPENDENCY COMPOSE (GIỮ NGUYÊN) ===
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)

    // === TESTING ===
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}