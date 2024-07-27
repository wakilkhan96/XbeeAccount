plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")

    // apply hilt-android-gradle-plugin, which also has dependencies
    // Ref. https://developer.android.com/training/dependency-injection/hilt-android
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
}

android {
    namespace = "com.xbit.xbeeaccount"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.xbit.xbeeaccount"
        minSdk = 28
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
        viewBinding = true
    }
}

dependencies {

    val appcompatVersion = "1.6.1"
    val androidMaterialVersion = "1.11.0"
    val constraintLayoutVersion = "2.1.4"
    implementation("androidx.appcompat:appcompat:$appcompatVersion")
    implementation("com.google.android.material:material:$androidMaterialVersion")
    implementation("androidx.constraintlayout:constraintlayout:$constraintLayoutVersion")

    /*  Ref.
        https://developer.android.com/guide/navigation/principles
        https://developer.android.com/guide/navigation#set-up
    */
    val navVersion = "2.7.7"
    implementation("androidx.navigation:navigation-fragment-ktx:$navVersion")
    implementation("androidx.navigation:navigation-ui-ktx:$navVersion")

    /*
        hilt - dependency injection
        hilt-android-gradle-plugin dependencies

        @note: ** Manual dependency injection
        https://developer.android.com/training/dependency-injection/manual
    */
    val hiltVersion = "2.51"
    implementation ("com.google.dagger:hilt-android:$hiltVersion")
    kapt ("com.google.dagger:hilt-compiler:$hiltVersion")

    /*
        Retrofit - server request
     */
    val retrofitVersion = "2.9.0"
    implementation("com.squareup.retrofit2:retrofit:$retrofitVersion")
    // JSON converter
    implementation("com.squareup.retrofit2:converter-gson:$retrofitVersion")
    // okhttp - Retrofit request and response logging
    val okHttpVersion = "4.12.0"
    implementation ("com.squareup.okhttp3:logging-interceptor:$okHttpVersion")
    // tikXML - XML converter
    val tikXmlVersion = "0.8.13"
    implementation ("com.tickaroo.tikxml:retrofit-converter:$tikXmlVersion")
    // dependencies for tikXML - XML converter
    implementation ("com.tickaroo.tikxml:annotation:$tikXmlVersion")
    implementation ("com.tickaroo.tikxml:core:$tikXmlVersion")
    kapt ("com.tickaroo.tikxml:processor:$tikXmlVersion")

    // Room Database
    val roomDbVersion = "2.6.1"
    implementation("androidx.room:room-ktx:$roomDbVersion")
    kapt("androidx.room:room-compiler:$roomDbVersion")

    /*
        coil - image loading
     */
    val coilVersion = "1.4.0"
    implementation("io.coil-kt:coil:$coilVersion")
}