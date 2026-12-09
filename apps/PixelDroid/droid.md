# Android-lite: PixelDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 5223 classes
ctorfix: 66 interface-method calls fixed in 41 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 777 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 400 with too small a max stack
ctorfix: 779 constructors put back in 731 classes
app classes: 5373 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 24
compat: 16 missing methods rewritten, 8 without helper, 2 classes absent from the rt
java resources: 134 files from the APK added to app.jar
coverage: 98.3% (62278 of 63382 framework uses), 78 missing classes, 231 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (60)
- android.hardware.camera2.CameraCaptureSession$CaptureCallback (46)
- android.hardware.camera2.CaptureRequest (41)
- android.hardware.camera2.CaptureResult (41)
- android.graphics.SurfaceTexture (33)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraCaptureSession$StateCallback (29)
- android.hardware.camera2.params.OutputConfiguration (22)
- android.graphics.BitmapRegionDecoder (21)
- android.hardware.camera2.CameraDevice (20)
- android.graphics.Gainmap (17)
- android.media.ImageReader (17)
- android.hardware.camera2.CameraManager (16)
- android.hardware.camera2.CameraDevice$StateCallback (14)
- android.hardware.camera2.params.StreamConfigurationMap (14)
- android.hardware.camera2.CameraCaptureSession (13)
- android.hardware.camera2.CaptureRequest$Builder (13)
- android.system.Os (13)
- android.hardware.camera2.params.SessionConfiguration (11)
- android.widget.PopupMenu (11)
- android.media.MediaExtractor (9)
- android.view.TextureView (9)
autostub: 112 classes generated (118 overrides inherited from the runtime), 229 members added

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
- android.app.Activity.getSplashScreen()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.pixeldroid.app density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.app.Activity.getSplashScreen()
droid-crash: start org.pixeldroid.app.main.MainActivity: java.lang.NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" because the return value of "android.app.Activity.getSplashScreen()" is null
	at androidx.core.splashscreen.SplashScreen$Impl31.setOnExitAnimationListener(Unknown Source)
	at org.pixeldroid.app.main.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```

## Not covered yet: Android parts the app called while running (calls)
- android.app.Activity.getSplashScreen() (2)

## Errors the runtime caught (the app kept going)
- start org.pixeldroid.app.main.MainActivity: java.lang.NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" (2)
