import java.util.Base64

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

/** Looks up a value across System.getenv and Gradle properties. */
fun resolveEnv(envKey: String, gradlePropName: String? = null): String? = System.getenv(envKey)
    ?: (gradlePropName?.let { providers.gradleProperty(it).orNull })
    ?: providers.gradleProperty(envKey).orNull

android {
    namespace = "pk.qist.retailer"
    compileSdk = 37
    defaultConfig {
        applicationId = "pk.qist.retailer"
        minSdk = 24
        testInstrumentationRunner = "pk.qist.retailer.ScreenCaptureRunner"
        targetSdk = 37
        // build-retailer.txt holds the last published code (0 = none published yet),
        // so local builds without an explicit versionCode must use at least 1.
        val defaultVersionCode = (listOf(
            rootProject.file("build-retailer.txt"),
            project.file("build-retailer.txt")
        ).find { it.isFile }?.readText()?.trim()?.toIntOrNull() ?: 1).coerceAtLeast(1)

        versionCode = providers.gradleProperty("qist.retailer.versionCode")
            .map { it.toInt() }
            .orElse(
                providers.provider {
                    resolveEnv("VERSION_CODE")?.toIntOrNull() ?: defaultVersionCode
                }
            )
            .get()
        versionName = "0.1.0"
    }

    signingConfigs {
        create("ciRelease") {
            val keystoreBase64 = resolveEnv("ANDROID_KEYSTORE_BASE64")
            val explicitStoreFile = resolveEnv("ANDROID_KEYSTORE_FILE", "qist.signing.storeFile")

            if (!keystoreBase64.isNullOrBlank()) {
                val decodedKeystore = layout.buildDirectory.file("keystore/release.jks").get().asFile
                if (!decodedKeystore.exists() || decodedKeystore.length() == 0L) {
                    decodedKeystore.parentFile.mkdirs()
                    decodedKeystore.writeBytes(Base64.getDecoder().decode(keystoreBase64.trim()))
                }
                storeFile = decodedKeystore
            } else if (!explicitStoreFile.isNullOrBlank()) {
                storeFile = file(explicitStoreFile)
            } else {
                val candidateKeystores = listOf(
                    rootProject.file("../qist-retailer-upload.jks"),
                    rootProject.file("qist-retailer-upload.jks"),
                    project.file("qist-retailer-upload.jks")
                )
                val found = candidateKeystores.find { it.isFile }
                if (found != null) {
                    storeFile = found
                }
            }

            storePassword = resolveEnv("ANDROID_KEYSTORE_PASSWORD", "qist.signing.storePassword")
            keyAlias = resolveEnv("ANDROID_KEY_ALIAS", "qist.signing.keyAlias")
            keyPassword = resolveEnv("ANDROID_KEY_PASSWORD", "qist.signing.keyPassword")
        }
    }

    buildTypes {
        release {
            val ciRelease = signingConfigs.getByName("ciRelease")
            if (ciRelease.storeFile?.isFile == true && !ciRelease.storePassword.isNullOrBlank()) {
                signingConfig = ciRelease
            }
            // No minify/shrinkResources: this repo has no ProGuard files.
        }
    }

    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.activity.compose)
    implementation(libs.compose.material3)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)
    implementation(libs.coroutines.android)
    testImplementation(libs.junit)
    testImplementation(libs.coroutines.test)
}
