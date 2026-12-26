package com.arkivanov.gradle

import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

fun Project.setupJsApp() {
    extensions.configure<KotlinMultiplatformExtension> {
        js {
            browser()
            binaries.executable()
        }

        disableCompilationsOfNeeded()
    }
}
