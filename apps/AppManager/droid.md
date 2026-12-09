# Android-lite: AppManager

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 30717 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 30714 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 164
compat: 10 missing methods rewritten, 26 without helper, 80 classes absent from the rt
java resources: 808 files from the APK added to app.jar
coverage: 98.1% (105662 of 107691 framework uses), 176 missing classes, 563 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.system.OsConstants (109)
- android.content.pm.PermissionInfo (68)
- android.system.Os (62)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.system.ErrnoException (25)
- android.app.usage.UsageEvents$Event (24)
- android.provider.DocumentsContract (24)
- android.transition.TransitionSet (22)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.system.StructStat (15)
- android.view.ContentInfo$Builder (14)
- android.hardware.biometrics.BiometricPrompt$Builder (13)
- android.widget.GridLayout (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.accessibilityservice.AccessibilityService (11)
- android.print.PrintAttributes (11)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 240 classes generated (185 overrides inherited from the runtime), 437 members added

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
- dalvik.system.ZipPathValidator.clearCallback()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-crash: Application.attachBaseContext: java.lang.NoSuchMethodError: 'int android.os.UserHandle.myUserId()'
	at io.github.muntashirakon.AppManager.misc.OsEnvironment.<clinit>(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.Utils.<clinit>(Unknown Source)
	at io.github.muntashirakon.AppManager.AppManager.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread
	at io.github.muntashirakon.AppManager.utils.ContextUtils.getContext(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInstance(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.get(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.AppPref.getInt(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.getThreadCount(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.<init>(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.MultithreadedExecutor.getNewInstance(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.ThreadUtils.getBackgroundThreadExecutor(Unknown Source)
	at io.github.muntashirakon.AppManager.utils.ThreadUtils.postOnBackgroundThread(Unknown Source)
	at io.github.muntashirakon.AppManager.permission.PermissionOverrideManager.reconcileAll(Unknown Source)
	at io.github.muntashirakon.AppManager.AppManager.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ClassNotFoundException: android.app.ActivityThread
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	... 15 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.ZipPathValidator.clearCallback() (2)

## Errors the runtime caught (the app kept going)
- start io.github.muntashirakon.AppManager.main.SplashActivity: java.lang.RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread (2)
- Application.onCreate: java.lang.RuntimeException: java.lang.ClassNotFoundException: android.app.ActivityThread (2)
- Application.attachBaseContext: java.lang.NoSuchMethodError: 'int android.os.UserHandle.myUserId()' (2)
