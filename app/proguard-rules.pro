# ============================================================
# MediCare — ProGuard / R8 rules
# ============================================================

# ---------- Kotlin ----------
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlin.Metadata { *; }

# Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembernames class kotlinx.** {
    volatile <fields>;
}

# ---------- Room ----------
# Keep all entity classes (R8 must not rename fields — Room maps them to columns)
-keep @androidx.room.Entity class * { *; }
-keep @androidx.room.Database class * { *; }
-keep @androidx.room.Dao interface * { *; }
-keepclassmembers @androidx.room.Entity class * { *; }

# ---------- Hilt / Dagger ----------
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep @dagger.hilt.android.HiltAndroidApp class * { *; }
-keep @dagger.hilt.android.AndroidEntryPoint class * { *; }
-keepclassmembers class * {
    @javax.inject.Inject <fields>;
    @javax.inject.Inject <methods>;
    @javax.inject.Inject <init>(...);
}
# Hilt-generated components
-keep class **_HiltComponents* { *; }
-keep class **_HiltModules* { *; }
-keep class **_MembersInjector* { *; }

# ---------- WorkManager + Hilt Workers ----------
-keep class androidx.work.** { *; }
-keep @androidx.hilt.work.HiltWorker class * { *; }
-keepclassmembers class * extends androidx.work.Worker { <init>(...); }
-keepclassmembers class * extends androidx.work.CoroutineWorker { <init>(...); }
-keepclassmembers class * extends androidx.work.ListenableWorker { <init>(...); }

# ---------- App domain / data models ----------
# Keep all enums used as Room TypeConverters (MedicineType, DoseStatus)
-keepclassmembers enum com.medicare.app.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
    *;
}
# Keep data classes used by Room so column names survive obfuscation
-keep class com.medicare.app.data.local.entity.** { *; }
-keep class com.medicare.app.domain.model.** { *; }

# ---------- BroadcastReceiver (BootReceiver) ----------
-keep class com.medicare.app.receiver.** { *; }

# ---------- Jetpack Compose ----------
# Compose is R8-safe by default; keep the stability annotations
-keep class androidx.compose.runtime.** { *; }
-keepclassmembers class * {
    @androidx.compose.runtime.Stable *;
    @androidx.compose.runtime.Immutable *;
}

# ---------- AndroidX Startup ----------
-keep class androidx.startup.** { *; }

# ---------- General AndroidX ----------
-keepattributes SourceFile, LineNumberTable
-renamesourcefileattribute SourceFile

# ---------- Remove debug logs in release ----------
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
}
