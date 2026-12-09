# Android-lite: Droidify

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 7015 classes
ctorfix: 1441 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1445 constructors put back in 1371 classes
app classes: 7200 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 9 missing methods rewritten, 4 without helper, 6 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 97.4% (44589 of 45756 framework uses), 98 missing classes, 311 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (57)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (44)
- android.hardware.camera2.CaptureRequest (41)
- android.app.SearchableInfo (31)
- android.graphics.SurfaceTexture (29)
- android.hardware.camera2.CameraCaptureSession$StateCallback (29)
- android.hardware.camera2.CameraDevice (23)
- android.hardware.camera2.params.OutputConfiguration (19)
- android.view.textclassifier.TextClassification (16)
- android.hardware.camera2.CaptureResult (15)
- android.media.Image (15)
- android.media.ImageReader (15)
- android.hardware.camera2.CameraDevice$StateCallback (14)
- android.hardware.camera2.CameraManager (14)
- android.hardware.camera2.CameraCaptureSession (13)
- android.hardware.camera2.CaptureRequest$Builder (13)
- android.hardware.camera2.params.StreamConfigurationMap (13)
- android.content.pm.PermissionInfo (12)
- android.media.Image$Plane (12)
- android.hardware.camera2.params.SessionConfiguration (11)
- android.system.Os (11)
- android.widget.Magnifier (10)
autostub: 133 classes generated (138 overrides inherited from the runtime), 285 members added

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
- android.content.pm.PackageManager.getInstalledPackages()
- android.system.Os.gettid()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 5 ms, 0 over 16 ms
- full relayout: 0.4 ms, 44 views measured
- one-view relayout: 0.20 ms, 26 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.looker.droidify density 3.0 screen 1170x2289
W/SystemServiceHelper: java.lang.ClassNotFoundException: android.os.ServiceManager
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at rikka.shizuku.SystemServiceHelper.<clinit>(Unknown Source)
	at rikka.sui.Sui.init(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null
	at rikka.sui.Sui.init(Unknown Source)
	at rikka.shizuku.ShizukuProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at rikka.shizuku.ShizukuProvider.attachInfo(Unknown Source)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Miui: Unable to use SystemProperties.get()
java.lang.ClassNotFoundException: android.os.SystemProperties
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.gettid() (1)
- android.content.pm.PackageManager.getInstalledPackages() (1)

## Errors the runtime caught (the app kept going)
- provider rikka.shizuku.ShizukuProvider: java.lang.NullPointerException: Cannot invoke "java.lang.reflect.Method.invoke(Object, Object[])" because "rikka.shizuku.SystemServiceHelper.getService" is null (2)
- start com.looker.droidify.MainActivity: android.content.res.Resources$NotFoundException: Resource ID #0x0 (1)
