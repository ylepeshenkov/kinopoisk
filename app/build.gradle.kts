plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.jetbrains.kotlin.android)
    alias(libs.plugins.devtoolsKsp)
}


android {
    namespace = "com.example.final_android_lvl1"
    compileSdk = 35


    defaultConfig {
        applicationId = "com.example.final_android_lvl1"
        minSdk = 29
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

}

dependencies {
    implementation(libs.androidx.core.ktx)


    //compose
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    implementation(libs.androidx.material3)
    implementation(libs.material3)
    implementation(libs.material)
    implementation(libs.androidx.activity.ktx)
    implementation(libs.converter.moshi)
    implementation(libs.squareup.moshi.kotlin)
    implementation(libs.squareup.moshi)
    implementation(libs.retrofit)
    implementation(libs.foundation)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.constraintlayout)

    implementation("io.coil-kt.coil3:coil-compose:3.0.3")
    implementation("io.coil-kt.coil3:coil-network-okhttp:3.0.3")
    implementation(libs.androidx.navigation.compose)
    implementation(libs.logging.interceptor)
    implementation(libs.androidx.paging.compose)
    implementation(libs.androidx.paging.runtime)

    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    implementation (libs.androidx.runtime.livedata)
    implementation(libs.androidx.benchmark.macro)
    implementation(libs.androidx.navigation.testing)
    implementation(libs.androidx.runner)
    implementation(libs.androidx.rules)
    implementation(libs.espresso.core)
    implementation(libs.androidx.ui.test.junit4.android)

    annotationProcessor(libs.androidx.room.room.compiler)
    ksp(libs.androidx.room.room.compiler)

    androidTestImplementation(libs.androidx.espresso.core)

    // Core library
    androidTestImplementation("androidx.test:core:1.6.1")

    // AndroidJUnitRunner and JUnit Rules
    androidTestImplementation("androidx.test:runner:1.6.2")
    androidTestImplementation("androidx.test:rules:1.6.1")

    // Assertions
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.ext:truth:1.6.0")

    // Espresso dependencies
    androidTestImplementation( "androidx.test.espresso:espresso-core:3.6.1")
    androidTestImplementation( "androidx.test.espresso:espresso-contrib:3.6.1")
    androidTestImplementation( "androidx.test.espresso:espresso-intents:3.6.1")
    androidTestImplementation( "androidx.test.espresso:espresso-accessibility:3.6.1")
    androidTestImplementation( "androidx.test.espresso:espresso-web:3.6.1")
    androidTestImplementation( "androidx.test.espresso.idling:idling-concurrent:3.6.1")

    // The following Espresso dependency can be either "implementation",
    // or "androidTestImplementation", depending on whether you want the
    // dependency to appear on your APK"s compile classpath or the test APK
    // classpath.
    androidTestImplementation( "androidx.test.espresso:espresso-idling-resource:3.6.1")

}