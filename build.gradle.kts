import com.github.benmanes.gradle.versions.updates.DependencyUpdatesTask

// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT

buildscript {
    dependencies {
        classpath(libs.burst)
    }
}

plugins {
    alias(libs.plugins.dependencyAnalysis)
    // github.com/runningcode/gradle-doctor/issues/302
    // alias(libs.plugins.doctor)
    alias(libs.plugins.android.app) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.library.kmp) apply false
    alias(libs.plugins.app.platform) apply false
    alias(libs.plugins.app.versioning) apply false
    alias(libs.plugins.cacheFix) apply false
    alias(libs.plugins.compose) apply false
    alias(libs.plugins.compose.reload) apply false
    alias(libs.plugins.convention.app) apply false
    alias(libs.plugins.convention.lib) apply false
    alias(libs.plugins.convention.kotlin) apply false
    alias(libs.plugins.convention.kmp) apply false
    alias(libs.plugins.detekt) apply false
    // alias(libs.plugins.shadow) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.lint) apply false
    alias(libs.plugins.licensee) apply false
    alias(libs.plugins.metro) apply false
    alias(libs.plugins.buildConfig) apply false
    alias(libs.plugins.mockingbird) apply false
    alias(libs.plugins.sqldelight) apply false
    alias(libs.plugins.roborazzi) apply false
}

// https://github.com/runningcode/gradle-doctor/issues/302
// doctor { javaHome { failOnError = false } }

// https://docs.gradle.org/8.9/userguide/gradle_daemon.html#daemon_jvm_criteria
tasks.updateDaemonJvm.configure {
    languageVersion = JavaLanguageVersion.of(libs.versions.jdk.get())
    vendor = JvmVendorSpec.AZUL
}

tasks.named<DependencyUpdatesTask>("dependencyUpdates") {
    rejectVersionIf {
        candidate.version.isNonStable()
    }
}

fun String.isNonStable(): Boolean {
    val stableKeyword = listOf("RELEASE", "FINAL", "GA").any { uppercase().contains(it) }
    val regex = "^[0-9,.v-]+(-r|-jre|-android)?$".toRegex()
    val isStable = stableKeyword || regex.matches(this)
    return isStable.not()
}
