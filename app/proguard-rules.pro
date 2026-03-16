# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in e:\SDK\android-sdk\tools\proguard\proguard-android.txt
# You can edit the include path and order by changing the proguardFiles
# directive in build.gradle.kts.

# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard/index.html

# Keep Hilt / Dagger
-keep class dagger.hilt.** { *; }
-keep interface dagger.hilt.** { *; }
-keep @dagger.hilt.android.AndroidEntryPoint class *
-keep @dagger.hilt.android.HiltAndroidApp class *

# Supabase / Ktor / Serialization
-keepattributes Signature, InnerClasses, EnclosingMethod
-keep class kotlinx.serialization.json.** { *; }
-keep @kotlinx.serialization.Serializable class * { *; }
