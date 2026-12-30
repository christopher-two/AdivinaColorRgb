import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.android.kotlin.multiplatform.library)
}

kotlin {
    androidLibrary {
        namespace = "org.christopher.colors.composeapp"
        compileSdk {
            version = release(37) {
                minorApiLevel = 2
            }
        }
        minSdk = 24
    }

    js {
        browser()
        binaries.executable()
    }

    wasmJs {
        browser()
        binaries.executable()
    }

    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    sourceSets {
        val desktopMain by getting

        commonMain.dependencies {
            implementation(libs.runtime)
            implementation(libs.foundation)
            implementation(libs.material3)
            implementation(libs.ui)
            implementation(libs.components.resources)
            implementation(libs.ui.tooling.preview)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(libs.qrose)
        }
        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutines.swing)
        }
    }
}


compose.desktop {
    application {
        mainClass = "org.christopher.colors.MainKt"

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "AdivinaElColor"
            packageVersion = "1.0.0"
            windows {
                packageName = "AdivinaElColor"
                packageVersion = "1.0.0"
                description = """
                Es una app diseñada para el aprendizaje 
                y uso de RGB, por adivinar el color objetivo.
            """.trimIndent().replace("\n", " ").replace("\"", "'")
                vendor = "Override"
                copyright = """
                    Copyright © 2026 OVERRIDE https://override.com.mx/  
                    Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
                    associated documentation files (the "Software"), to deal in the Software without restriction,
                    including without limitation the rights to use, copy, modify, merge, publish, distribute,
                    sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
                    furnished to do so, subject to the following conditions:

                    The above copyright notice and this permission notice shall be included in all copies or substantial
                    portions of the Software.

                    THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
                    NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
                    NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES
                    OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN
                    CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
                """.trimIndent().replace("\n", " ").replace("\"", "'")
                menuGroup = "Override"
            }
            linux {
                packageName = "AdivinaElColor"
                packageVersion = "1.0.0"
                description = """
                Es una app diseñada para el aprendizaje 
                y uso de RGB, por adivinar el color objetivo.
                """.trimIndent().replace("\n", " ").replace("\"", "'")
                vendor = "Override"
                copyright = """
                    Copyright © 2026 OVERRIDE https://override.com.mx/  
                    Permission is hereby granted, free of charge, to any person obtaining a copy of this software and
                    associated documentation files (the "Software"), to deal in the Software without restriction,
                    including without limitation the rights to use, copy, modify, merge, publish, distribute,
                    sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is
                    furnished to do so, subject to the following conditions:

                    The above copyright notice and this permission notice shall be included in all copies or substantial
                    portions of the Software.

                    THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT
                    NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND
                    NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES
                    OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN
                    CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
                """.trimIndent().replace("\n", " ").replace("\"", "'")
                menuGroup = "Override"
                this.appCategory = "Application"
            }
        }
    }
}

val skikoRuntimeAll by configurations.creating {
    isCanBeConsumed = false
    isCanBeResolved = true
}

dependencies.add(skikoRuntimeAll.name, "org.jetbrains.skiko:skiko-awt-runtime-all:0.156.1")

tasks.register<Jar>("packageUniversalUberJar") {
    group = "compose desktop"
    description = "Genera un JAR ejecutable universal con los runtimes nativos de Skiko para Windows, macOS y Linux"
    dependsOn("packageUberJarForCurrentOS")
    archiveBaseName.set("AdivinaColorRGB")
    archiveVersion.set("1.0.0")
    archiveClassifier.set("desktop")
    destinationDirectory.set(layout.buildDirectory.dir("compose/jars"))
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    manifest {
        attributes["Main-Class"] = "org.christopher.colors.MainKt"
    }
    val currentOsJar = tasks.named("packageUberJarForCurrentOS").map { it.outputs.files.singleFile }
    from(provider { zipTree(currentOsJar.get()) }) {
        exclude("META-INF/MANIFEST.MF")
    }
    from(provider { zipTree(skikoRuntimeAll.singleFile) }) {
        exclude("META-INF/MANIFEST.MF")
    }
}
