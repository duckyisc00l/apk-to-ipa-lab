# Android-lite: Shadowsocks

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 7665 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 7665 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 5
compat: 3 missing methods rewritten, 3 without helper, 3 classes absent from the rt
java resources: 92 files from the APK added to app.jar
coverage: 97.9% (41514 of 42389 framework uses), 63 missing classes, 222 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CaptureRequest (38)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (29)
- android.hardware.camera2.CameraCharacteristics (26)
- android.hardware.camera2.CameraCaptureSession$StateCallback (25)
- android.media.Image (23)
- android.media.Image$Plane (20)
- android.transition.Transition (20)
- android.transition.TransitionSet (20)
- android.net.VpnService$Builder (18)
- android.hardware.camera2.CameraDevice (17)
- android.net.LocalSocket (14)
- android.system.OsConstants (14)
- android.hardware.camera2.CameraDevice$StateCallback (13)
- android.service.quicksettings.Tile (13)
- android.app.ApplicationExitInfo (12)
- android.net.VpnService (12)
- android.view.TextureView (11)
- android.hardware.camera2.CameraManager (10)
- android.hardware.camera2.CaptureRequest$Builder (10)
- android.system.Os (10)
- android.media.ImageReader (9)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |
| ML Kit | only the parts bundled in the app work | Vision framework |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
autostub: 105 classes generated (96 overrides inherited from the runtime), 192 members added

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
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging
- android.app.AppOpsManager.permissionToOp()
- system service android.app.AppOpsManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.shadowsocks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-crash: provider androidx.startup.InitializationProvider: androidx.startup.StartupException: java.lang.ExceptionInInitializerError
	at androidx.startup.AppInitializer.doInitialize(Unknown Source)
	at androidx.startup.AppInitializer.discoverAndInitialize(Unknown Source)
	at androidx.startup.InitializationProvider.onCreate(Unknown Source)
	at android.content.ContentProvider.attachInfo(ContentProvider.java:22)
	at lab.droid.Droid$7.run(Droid.java:90)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.startProviders(Droid.java:82)
	at lab.droid.Droid.start(Droid.java:60)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError
	at androidx.room.RoomDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase.<init>(Unknown Source)
	at androidx.work.impl.WorkDatabase_Impl.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at androidx.room.Room.getGeneratedImplementation(Unknown Source)
	at androidx.room.RoomDatabase$Builder.build(Unknown Source)
	at androidx.work.impl.WorkDatabase.create(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.<init>(Unknown Source)
	at androidx.work.impl.WorkManagerImpl.initialize(Unknown Source)
	at androidx.work.WorkManager.initialize(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	at androidx.work.WorkManagerInitializer.create(Unknown Source)
	... 9 more
Caused by: java.lang.reflect.InaccessibleObjectException: Unable to make field final java.lang.Object java.util.Collections$SynchronizedCollection.mutex accessible: module java.base does not "opens java.util" to unnamed module @7137feef
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:354)
	at java.base/java.lang.reflect.AccessibleObject.checkCanSetAccessible(AccessibleObject.java:297)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query content://com.google.android.gms.chimeraapi_force_staging (2)
- system service android.app.AppOpsManager (1)
- android.app.AppOpsManager.permissionToOp() (1)

## Errors the runtime caught (the app kept going)
- provider androidx.startup.InitializationProvider: androidx.startup.StartupException: java.lang.ExceptionInInitializerError (2)
- start com.github.shadowsocks.MainActivity: java.lang.RuntimeException: can't create activity com.github.shadowsocks.MainActivity (1)
- Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class j$.util.DesugarCollections (1)
