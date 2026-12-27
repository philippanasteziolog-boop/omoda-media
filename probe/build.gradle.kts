plugins { id("com.android.application") }
android {
 namespace = "dev.omoda.probe"
 compileSdk = 35
 defaultConfig { applicationId = "dev.omoda.probe"; minSdk = 29; targetSdk = 35; versionCode = 2; versionName = "0.2" }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}