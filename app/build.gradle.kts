plugins { id("com.android.application") }
android {
 namespace = "com.nsgm3"
 compileSdk { version = release(36) { minorApiLevel = 1 } }
 buildToolsVersion = "36.0.0"
 defaultConfig {
  applicationId = "com.nsgm3"
  minSdk = 29
  targetSdk = 36
  versionCode = 52
  versionName = "2.0.0-beta.3-dev1"
 }
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 buildTypes { release { isMinifyEnabled = false } }
}
dependencies { compileOnly("io.github.libxposed:api:102.0.0") }
