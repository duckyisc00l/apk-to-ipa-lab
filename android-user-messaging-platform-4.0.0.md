## user-messaging-platform 4.0.0

### proguard.txt
```
# We keep all fields for every generated proto file as the runtime uses
# reflection over them that ProGuard cannot detect. Without this keep
# rule, fields may be removed that would cause runtime failures.
-keepclassmembers class * extends com.google.android.gms.internal.consent_sdk.zzqm {
  <fields>;
}
```
### manifest
```
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    package="com.google.android.ads.consent" >

    <uses-sdk android:minSdkVersion="23" />

</manifest>```
### pom
```
      <artifactId>annotation</artifactId>	      <version>1.0.0</version>
      <artifactId>play-services-basement</artifactId>	      <version>18.9.0</version>
```
