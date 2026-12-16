## play-services-ads 25.6.0

### proguard.txt
```
-keep public class com.google.android.gms.ads.internal.ClientApi {
  <init>();
}

# When built for Android API level < 30, Proguard warns that it can't find
# android.telephony.TelephonyDisplayInfo (since it was added only in API level
# 30). But, all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.telephony.TelephonyDisplayInfo

# When built for Android API level < 30, Proguard warns that it can't find
# android.view.Surface#setFrameRate(float, int) (since it was added only in API
# level 30). But, all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.view.Surface

# When built for Android API level < 31, Proguard warns that it can't find
# android.media.ApplicationMediaCapabilities (since it was added only in API
# level 31). But, all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.media.ApplicationMediaCapabilities

# When built for Android API level < 31, Proguard warns that it can't find
# android.media.MediaFeature (since it was added only in API level 31). But,
# all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.media.MediaFeature

# When built for Android API level < 31, Proguard warns that it can't find
# android.media.ApplicationMediaCapabilities$Builder (since it was added only in
# API level 31). But, all its usages are guarded by runtime checks of the API
# level. Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.media.ApplicationMediaCapabilities$Builder

# When built for Android API level < 31, Proguard warns that it can't find
# android.media.MediaFeature$HdrType (since it was added only in API level 31).
# But, all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.media.MediaFeature$HdrType

# When built for Android API level < 32, Proguard warns that it can't find
# android.media.AudioAttributes$Builder (since it was added only in API level
# 32). But, all its usages are guarded by runtime checks of the API level.
# Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.media.AudioAttributes$Builder

# When built for Android API level < 33, Proguard warns that it can't find
# android.adservices.measurement.MeasurementManager (since it was added only
# in API level 33). But, all its usages are guarded by runtime checks of the
# API level. Hence, it is safe to suppress Proguard's warnings.
-dontwarn android.adservices.measurement.MeasurementManager

# When built for Android API level < 33, Proguard warns that it can't find
# javax.lang.model.element.Modifier (since it was added only in API level 33).
# But, all its usages are guarded by runtime checks of the API level. Hence, it
# is safe to suppress Proguard's warnings.
-dontwarn javax.lang.model.element.Modifier

# Keep the androidx.webkit.ProfileStore interface. We reference some methods
# via reflection to work around a desugaring issue.
-keep interface androidx.webkit.ProfileStore {
  *;
}

-keep interface androidx.webkit.ProfileStore$-CC {
  *;
}
-dontwarn com.amazon.**


# These are checked at runtime for whether they exist, so it is fine if the API level doesn't include these.
-dontwarn android.content.pm.ApkChecksum
-dontwarn android.content.pm.PackageManager$OnChecksumsReadyListener
# Only for the requestChecksums method, but sadly -dontwarn can't take just a single method.
-dontwarn android.content.pm.PackageManager

# We keep all fields for every generated proto file as the runtime uses
# reflection over them that ProGuard cannot detect. Without this keep
# rule, fields may be removed that would cause runtime failures.
-keepclassmembers class * extends com.google.android.gms.internal.ads.zzhzb {
  <fields>;
}

# Auto-generated proguard rule(s) with obfuscated symbol
-dontwarn com.google.android.gms.ads.internal.util.zzx

```
### manifest
```
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools"
    package="com.google.android.gms.ads.impl" >

    <uses-sdk
        android:minSdkVersion="24"
        tools:overrideLibrary="androidx.browser" />

</manifest>```
### pom
```
      <artifactId>browser</artifactId>	      <version>1.8.0</version>
      <artifactId>collection</artifactId>	      <version>1.0.0</version>
      <artifactId>core</artifactId>	      <version>1.0.0</version>
      <artifactId>core</artifactId>	      <version>1.10.1</version>
      <artifactId>datastore</artifactId>	      <version>1.0.0</version>
      <artifactId>ads-adservices</artifactId>	      <version>1.0.0-beta05</version>
      <artifactId>ads-adservices-java</artifactId>	      <version>1.0.0-beta05</version>
      <artifactId>webkit</artifactId>	      <version>1.12.1</version>
      <artifactId>play-services-ads-api</artifactId>	      <version>[25.6.0]</version>
      <artifactId>play-services-ads-identifier</artifactId>	      <version>18.0.0</version>
      <artifactId>play-services-appset</artifactId>	      <version>16.0.1</version>
      <artifactId>play-services-basement</artifactId>	      <version>18.9.0</version>
      <artifactId>play-services-tasks</artifactId>	      <version>18.2.0</version>
      <artifactId>listenablefuture</artifactId>	      <version>1.0</version>
      <artifactId>kotlin-stdlib</artifactId>	      <version>2.1.0</version>
      <artifactId>kotlinx-coroutines-android</artifactId>	      <version>1.8.0</version>
      <artifactId>kotlinx-coroutines-core</artifactId>	      <version>1.8.0</version>
```
