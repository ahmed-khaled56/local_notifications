plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android") // ✅ الاسم الصحيح للـ Kotlin plugin
    id("dev.flutter.flutter-gradle-plugin") // لازم يكون بعدهم
}

android {
    namespace = "com.example.notifications"
    compileSdk = 35
    ndkVersion = flutter.ndkVersion

    compileOptions {
        // ✅ دعم Java الحديثة
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = JavaVersion.VERSION_11.toString()
    }

    defaultConfig {
        applicationId = "com.example.notifications"
        minSdk = 24 // ضروري لدعم WorkManager و Notifications
        targetSdk = 35
        versionCode = flutter.versionCode
        versionName = flutter.versionName
        multiDexEnabled = true
    }

    buildTypes {
        release {
            // ✅ الاتنين دول لازم مع بعض
            isMinifyEnabled = true
            isShrinkResources = true

            // مؤقت: استخدم توقيع debug عشان تجرب build
            signingConfig = signingConfigs.getByName("debug")

            // ✅ حط ملف proguard الافتراضي (ضروري مع minify)
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        debug {
            // ✅ ما نعملش تصغير في debug
            isMinifyEnabled = false
            isShrinkResources = false
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    // ✅ مكتبة desugar (ضرورية)
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")

    // ✅ دعم WorkManager
    implementation("androidx.work:work-runtime-ktx:2.9.1")

    // ✅ دعم أساسي للنظام
    implementation("androidx.core:core-ktx:1.13.1")
}
