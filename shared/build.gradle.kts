// Módulo KMP com domínio, dados, UI (Compose Multiplatform) e DI (Koin).
// AGP 9: o android target vem de com.android.kotlin.multiplatform.library (androidLibrary {}),
// e os plugins embutidos do Kotlin/AGP são aplicados sem versão (ver libs.versions.toml).
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.sqldelight)
}

kotlin {
    androidLibrary {
        namespace = "com.nena.recipes.shared"
        compileSdk = 36
        minSdk = 24
        // Habilita os testes unitários no host (JVM) — roda commonTest no Android host.
        withHostTestBuilder {}
    }

    val iosTargets = listOf(iosArm64(), iosSimulatorArm64())
    iosTargets.forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            // Compose Multiplatform
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.materialIconsExtended)
            implementation(compose.components.resources)

            // AndroidX multiplataforma
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.viewmodel.compose)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation(libs.androidx.navigation.compose)

            // DI
            implementation(libs.koin.core)
            implementation(libs.koin.compose.viewmodel)

            // Kotlinx
            implementation(libs.kotlinx.coroutines.core)

            // SQLDelight (banco local — fonte da verdade offline-first)
            implementation(libs.sqldelight.runtime)
            implementation(libs.sqldelight.coroutines.extensions)
        }

        androidMain.dependencies {
            implementation(libs.koin.android)
            implementation(libs.sqldelight.android.driver)
        }

        iosMain.dependencies {
            implementation(libs.sqldelight.native.driver)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}

// SQLDelight: gera NenaDatabase a partir dos .sq em commonMain/sqldelight.
sqldelight {
    databases {
        create("NenaDatabase") {
            packageName.set("com.nena.recipes.db")
        }
    }
}

// Pacote estável para a classe Res gerada pelo Compose Resources (strings comuns).
compose.resources {
    publicResClass = true
    packageOfResClass = "com.nena.recipes.resources"
}
