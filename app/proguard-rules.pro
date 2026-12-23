# Native bridge methods are called from JNI and must keep their names.
-keep class com.ion.tv.NativeBridge { *; }

# WebView JavaScript interfaces.
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Keep Media3 / Firebase defaults provided by their own consumer rules.
