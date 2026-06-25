// build.gradle.kts  (Project: root) – PART B
// Replace your existing TOP-LEVEL build.gradle.kts with this file.

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.compose)      apply false
    id("com.google.devtools.ksp") version "2.0.21-1.0.27" apply false
}
