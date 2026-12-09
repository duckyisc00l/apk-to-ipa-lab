# Android-lite: NeoStore

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 7186 classes
ctorfix: 109 interface-method calls fixed in 47 classes
ctorfix: 1501 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 345 with too small a max stack
ctorfix: 1505 constructors put back in 1482 classes
app classes: 7328 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 25 missing methods rewritten, 8 without helper, 18 classes absent from the rt
java resources: 16 files from the APK added to app.jar
coverage: 97.0% (22636 of 23340 framework uses), 76 missing classes, 256 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.pm.PermissionInfo (19)
- android.provider.DocumentsContract (18)
- android.view.textclassifier.TextClassification (17)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.app.DownloadManager$Request (8)
- android.content.UriPermission (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.media.MediaDrm (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.app.AppOpsManager (5)
- android.app.DownloadManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.KeyCharacterMap (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 103 classes generated (91 overrides inherited from the runtime), 258 members added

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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.fdroid density 3.0 screen 1170x2289
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at rikka.shizuku.SystemServiceHelper.<clinit>(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null
	at rikka.shizuku.SystemServiceHelper.getSystemService(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 44 definitions in 0.351 ms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoSuchFieldError: unsafe
	at com.machiav3lli.fdroid.NeoApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-1: java.lang.NoSuchMethodError: 'void org.slf4j.MDC.closeFinally(java.lang.AutoCloseable, java.lang.Throwable)' (2)
- start com.machiav3lli.fdroid.NeoActivity: coil3.network.HttpException: lateinit property preferences has not been initialized (2)
- provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null (2)
- Application.onCreate: java.lang.NoSuchFieldError: unsafe (2)
- uncaught on DefaultDispatcher-worker-2: java.lang.NoSuchMethodError: 'kotlinx.coroutines.channels.BufferedChannel org.slf4j.MDC.Channel$default(int, int, kotlinx.coroutines.channels.BufferOverflow)' (1)
