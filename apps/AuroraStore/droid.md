# Android-lite: AuroraStore

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 16451 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 1930 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1935 constructors put back in 1886 classes
app classes: 16668 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 10 missing methods rewritten, 5 without helper, 22 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 98.4% (55646 of 56565 framework uses), 97 missing classes, 371 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (43)
- android.transition.TransitionSet (16)
- android.transition.TransitionValues (16)
- android.app.SearchableInfo (12)
- android.view.inputmethod.InputConnectionWrapper (10)
- android.view.textclassifier.TextClassification (10)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.system.Os (7)
- android.widget.Magnifier$Builder (7)
- android.view.inputmethod.BaseInputConnection (6)
- android.app.AppOpsManager (5)
- android.app.RemoteAction (5)
- android.drm.DrmManagerClient (5)
- android.media.MediaDrm (5)
- android.security.NetworkSecurityPolicy (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.text.style.TtsSpan$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 129 classes generated (143 overrides inherited from the runtime), 341 members added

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
- android.content.Intent.setExtrasClassLoader()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.aurora.store density 3.0 screen 1170x2289
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at py7.<clinit>(Unknown Source)
	at gv7.a(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "py7.getService" is null
	at py7.a(Unknown Source)
	at gv7.a(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HttpClient: Proxy is disabled
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
E/HiddenApiBypass: Initialize error
java.lang.reflect.InvocationTargetException

## Not covered yet: Android parts the app called while running (calls)
- android.content.Intent.setExtrasClassLoader() (1)

## Errors the runtime caught (the app kept going)
- provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "py7.getService" is null (2)
- Application.onCreate: java.lang.ExceptionInInitializerError (2)
