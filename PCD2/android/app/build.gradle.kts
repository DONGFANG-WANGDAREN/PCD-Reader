plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.pcdreader.viewer2"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.pcdreader.viewer2"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    // libpcdrender.so 预编译放在 src/main/jniLibs/{abi}/ （见 jni/pcd_render.cpp 与 README）
}
