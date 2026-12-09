# Android-lite: ElementX

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 4 dex files -> 26123 classes
ctorfix: 435 interface-method calls fixed in 242 classes
ctorfix: 38 super calls on indirect superinterfaces routed through a direct one in 34 classes
ctorfix: 5681 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 methods with mixed-up value kinds repaired, 1284 with too small a max stack
ctorfix: 5693 constructors put back in 5659 classes
app classes: 26364 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 19; native methods with no stand-in: 2190
compat: 37 missing methods rewritten, 21 without helper, 25 classes absent from the rt
java resources: 199 files from the APK added to app.jar
coverage: 94.7% (44645 of 47141 framework uses), 230 missing classes, 364 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (113)
- android.hardware.HardwareBuffer (70)
- android.graphics.SurfaceTexture (60)
- android.media.AudioRecord (49)
- android.media.Image (47)
- android.hardware.camera2.CaptureRequest (43)
- android.media.MediaDrm (41)
- android.hardware.camera2.CaptureResult (36)
- android.graphics.Gainmap (32)
- android.media.ImageReader (32)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.view.inputmethod.InputConnectionWrapper (28)
- android.hardware.camera2.CameraManager (27)
- android.media.MediaParser (27)
- android.hardware.camera2.CameraDevice (26)
- android.hardware.Camera (25)
- android.hardware.camera2.CameraAccessException (25)
- android.media.ImageWriter (25)
- android.media.audiofx.AudioEffect (25)
- android.media.metrics.EditingEndedEvent$Builder (24)
- android.app.ApplicationExitInfo (22)
- android.opengl.GLException (19)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 310 classes generated (258 overrides inherited from the runtime), 367 members added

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
- android.content.pm.PackageManager$ApplicationInfoFlags.of()
- android.content.pm.PackageManager.getApplicationInfo()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.element.android.x density 3.0 screen 1170x2289
droid-missing: android.content.pm.PackageManager$ApplicationInfoFlags.of()
droid-missing: android.content.pm.PackageManager.getApplicationInfo()
droid-crash: provider io.sentry.android.core.SentryInitProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.NOPLoggerFactory.<init>(lab.r8.java_slang_sObject)'
	at io.sentry.SentryOptions.<init>(Unknown Source)
	at io.sentry.SentryOptions.empty(Unknown Source)
	at io.sentry.Sentry.<clinit>(Unknown Source)
	at io.sentry.android.core.SentryAndroid.init(Unknown Source)
	at io.sentry.android.core.SentryInitProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at io.sentry.android.core.SentryInitProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: androidx.startup.StartupException: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at io.element.android.x.ElementXApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at io.element.android.x.initializer.CrashInitializer.create(Unknown Source)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start io.element.android.x.MainActivity: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)'
	at io.element.android.x.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)

## Not covered yet: Android parts the app called while running (calls)
- android.content.pm.PackageManager.getApplicationInfo() (2)
- android.content.pm.PackageManager$ApplicationInfoFlags.of() (2)

## Errors the runtime caught (the app kept going)
- start io.element.android.x.MainActivity: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)' (2)
- provider io.sentry.android.core.SentryInitProvider: java.lang.NoSuchMethodError: 'void org.slf4j.helpers.NOPLoggerFactory.<init>(lab.r8.java_slang_sObject)' (2)
- Application.onCreate: androidx.startup.StartupException: java.lang.NoSuchMethodError: 'java.lang.Object org.slf4j.helpers.Util.bindings(android.content.Context, java.lang.Class)' (2)
