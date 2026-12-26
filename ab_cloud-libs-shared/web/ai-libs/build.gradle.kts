import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

// #2367 the terminal emulator core on wasm (libs:terminal-core, #2357): its src/commonMain (the very files its Android build compiles) and its
// one test set. `wasmJsBrowserTest` (foundation root, run by wasm-platform-compile.yml) runs it in headless Chrome. #2463: the AI libs that stood
// here compiled only over the deleted android-shim; they come back as Kotlin Multiplatform modules, and so does terminal-core.
plugins {
    alias(libs.plugins.kotlin.multiplatform)
}

group = "com.diegonmarcos.fleet"

kotlin {
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        browser {
            testTask {
                useKarma { useChromeHeadless() }
            }
        }
    }

    sourceSets {
        wasmJsMain { kotlin.srcDir("../../libs/terminal-core/src/commonMain/kotlin") }
        wasmJsTest { kotlin.srcDir("../../libs/terminal-core/src/commonTest/kotlin") }
        wasmJsTest.dependencies { implementation(kotlin("test")) }
    }
}
