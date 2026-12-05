// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT
plugins {
    alias(libs.plugins.convention.kmp)
    alias(libs.plugins.android.library.kmp)
    alias(libs.plugins.metro)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.compose)
    alias(libs.plugins.app.platform)
}

appPlatform {
    enableModuleStructure(true)
}

convention {
    targets {
        android()
        jvm()
    }
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(project(":libraries:url-launcher:public"))
            implementation(libs.circuit.foundation)
            implementation(libs.circuit.serialization)
            implementation(libs.circuitx.nav)
        }
    }
}
