plugins {
    id("com.android.application")
}

android {
    namespace = "app.ytmrs"
    compileSdk = 35

    defaultConfig {
        applicationId = "app.ytmrs"
        minSdk = 26
        targetSdk = 35
        versionCode = 2
        // The version it's made from, and which of its Android releases this is. The release is
        // tagged v<this>, with ytm-rs-<this>-android-arm64.apk: the app's updater goes by both.
        // Raise versionCode with it, or Android refuses the update.
        versionName = "0.4.2.2"
        ndk { abiFilters += "arm64-v8a" }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            // Signed with the debug key: a build to try on a phone, not to publish.
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    // The Activity android-activity's "game-activity" feature expects (4.4.0, per android-activity 0.6).
    implementation("androidx.games:games-activity:4.4.0")
    // GameActivity extends AppCompatActivity but its AAR does not bring these in.
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.core:core:1.13.1")
}
