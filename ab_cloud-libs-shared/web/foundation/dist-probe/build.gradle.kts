import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

// #2463 the CI proof that the Compose Multiplatform line of the catalog links a whole browser distribution over a multiplatform lib:
// `:dist-probe:wasmJsBrowserDistribution` (wasm-platform-compile.yml). Never published.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.compose.multiplatform)
}

kotlin {
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        wasmJsMain.dependencies {
            implementation(project(":libs:ui-kit"))
            implementation(libs.compose.resources)
        }
    }
}
