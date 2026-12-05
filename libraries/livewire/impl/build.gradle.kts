// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT
plugins {
    alias(libs.plugins.convention.kmp)
    alias(libs.plugins.android.library.kmp)
    alias(libs.plugins.metro)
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
            api(libs.livewire.client)

            implementation(libs.livewire.compose)
            implementation(libs.livewire.network)
            implementation(libs.livewire.preferences)
            implementation(libs.livewire.sql)
        }
    }
}
