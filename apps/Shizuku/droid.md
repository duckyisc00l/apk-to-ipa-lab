# Android-lite: Shizuku

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 1770 classes
ctorfix: 335 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 119 with too small a max stack
ctorfix: 336 constructors put back in 294 classes
app classes: 1844 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 13
compat: 8 missing methods rewritten, 5 without helper, 1 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 98.6% (28449 of 28851 framework uses), 28 missing classes, 186 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.system.Os (17)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.net.nsd.NsdServiceInfo (7)
- android.provider.DocumentsContract (7)
- android.util.AtomicFile (7)
- android.app.AppOpsManager (6)
- android.view.KeyCharacterMap (6)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.content.AttributionSource$Builder (4)
- android.os.FileObserver (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.app.ActivityOptions (3)
- android.net.nsd.NsdManager (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.RegionIterator (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.system.OsConstants (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 42 classes generated (50 overrides inherited from the runtime), 184 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start moe.shizuku.privileged.api density 3.0 screen 1170x2289
E/HiddenApiBypass: Initialize error
java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke0(Native Method)
	at java.base/jdk.internal.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43)
	at java.base/java.lang.reflect.Method.invoke(Method.java:569)
	at rikka.shizuku.se.<clinit>(Unknown Source)
	at moe.shizuku.manager.ShizukuApplication.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$1.run(Droid.java:51)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:48)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.SecurityException: Unsafe
	at jdk.unsupported/sun.misc.Unsafe.getUnsafe(Unsafe.java:99)
	... 12 more

droid: application class moe.shizuku.manager.ShizukuApplication failed: java.lang.ExceptionInInitializerError
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null
	at rikka.shizuku.Hn.f(Unknown Source)
	at rikka.shizuku.b2.r(Unknown Source)
	at rikka.shizuku.b2.onCreate(Unknown Source)
	at rikka.shizuku.d2.onCreate(Unknown Source)
	at moe.shizuku.manager.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start moe.shizuku.manager.MainActivity: java.lang.NullPointerException: Cannot invoke "android.content.SharedPreferences.getBoolean(String, boolean)" because "<local2>" is null (2)
