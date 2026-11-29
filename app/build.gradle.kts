plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.dagger.hilt.android") version "2.60.1" apply true
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.ayub.khosa.myopencvapplication"
    compileSdk {
        version = release(37) {
            minorApiLevel = 2 //1  Or 2
        }
    }

    defaultConfig {
        applicationId = "com.ayub.khosa.myopencvapplication"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        externalNativeBuild {
            cmake {
                cppFlags ("-frtti -fexceptions")
            }
        }
    }

    buildTypes {
        release {

            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        prefab = true
        compose = true
    }
    externalNativeBuild {
        cmake {
            path = file("src/main/cpp/CMakeLists.txt")
            version = "3.22.1"
        }
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            resources.excludes.add("META-INF/*")

        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(project(":opencvsdk"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
    // ViewModel
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
// LiveData
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.10.0")

    // dagger hilt
    implementation("com.google.dagger:hilt-android:2.60.1")
    ksp("com.google.dagger:hilt-compiler:2.60.1")
    annotationProcessor("androidx.room:room-compiler:2.8.5")
    //    Inject ViewModel objects with Hilt
    implementation("androidx.hilt:hilt-navigation-compose:1.4.0")
    // coil image loading library
    implementation("io.coil-kt:coil-compose:2.0.0-rc01")
}