plugins { id("com.android.application") }

// A tiny app installed under the official YouTube TV package name. The Chromecast remote's YouTube
// button launches that package; this app immediately opens SmartTube instead and exits.
android {
    namespace = "uk.family.ytredirect"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.google.android.youtube.tv"
        minSdk = 23
        targetSdk = 36
        versionCode = 2000000000
        versionName = "1.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
