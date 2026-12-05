// Copyright (C) 2026 Nicholas Doglio
// SPDX-License-Identifier: MIT

plugins {
    alias(libs.plugins.convention.kmp)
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
            api(project(":libraries:spotify-rest:public"))
            api(libs.eithernet)
        }

        commonTest.dependencies {
            implementation(libs.assertk)
            implementation(libs.coroutines.test)
            implementation(libs.kotlin.test)
        }
    }
}
