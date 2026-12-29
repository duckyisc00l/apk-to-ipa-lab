# Android-lite: Moonlight

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.0M
dex2jar: 2 dex files -> 3276 classes
ctorfix: 547 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1308 shared return tails copied onto their paths in 240 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 995 new arrays given a slot of their own
ctorfix: 547 constructors put back in 508 classes
app classes: 3362 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 32
compat: 9 missing methods rewritten, 1 without helper, 76 classes absent from the rt
java resources: 24 files from the APK added to app.jar
coverage: 98.4% (4764 of 4843 framework uses), 11 missing classes, 26 missing members
type limit: already in MobiVM's compiler
sootcheck: 3799 classes, 18103 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.tv.TvContract (8)
- android.os.CombinedVibration$ParallelCombination (4)
- android.hardware.BatteryState (3)
- android.hardware.lights.LightState$Builder (3)
- android.hardware.lights.LightsManager (3)
- android.hardware.lights.LightsRequest$Builder (3)
- android.hardware.lights.Light (2)
- android.hardware.lights.LightsManager$LightsSession (2)
- android.media.tv.TvContract$Channels (2)
- android.view.Display$HdrCapabilities (2)
- android.media.tv.TvContract$PreviewPrograms (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.InputDevice.getVibratorManager()Landroid/os/VibratorManager; (4)
- android.view.InputDevice.getBatteryState()Landroid/hardware/BatteryState; (3)
- android.view.InputDevice.getLightsManager()Landroid/hardware/lights/LightsManager; (3)
- android.view.InputDevice.getSensorManager()Landroid/hardware/SensorManager; (3)
- android.view.View.hasPointerCapture()Z (3)
- android.view.View.requestPointerCapture()V (3)
- android.app.Activity.setShouldDockBigOverlays(Z)V (2)
- android.app.PictureInPictureParams$Builder.setTitle(Ljava/lang/CharSequence;)Landroid/app/PictureInPictureParams$Builder; (2)
- android.net.ConnectivityManager.setProcessDefaultNetwork(Landroid/net/Network;)Z (2)
verify: 0 of 18103 app methods have code the JVM cannot map
lx: translated and assembled on Linux (11M for both iPhone and Simulator)
autostub: 13 classes generated (6 overrides inherited from the runtime), 28 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 5 views measured

## Notes (system actions)
- GL context ES 1

## Log (last 200 lines)
```
droid: start com.limelight density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
headless: GL context ES 1
droid-gl: no GL context (EGL_BAD_MATCH)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
