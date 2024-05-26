// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    id("com.android.application") version "8.2.0" apply false
    id("org.jetbrains.kotlin.android") version "1.9.10" apply false

    // add hilt-android-gradle-plugin
    // Ref. https://developer.android.com/training/dependency-injection/hilt-android
    id ("com.google.dagger.hilt.android") version "2.44" apply false
}