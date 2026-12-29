# Android-lite: ShaderEditor

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: 1 dex files -> 2487 classes
ctorfix: 435 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 663 shared return tails copied onto their paths in 296 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 149 new arrays given a slot of their own
ctorfix: 440 constructors put back in 413 classes
app classes: 2560 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 2
compat: 9 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 74 files from the APK added to app.jar
coverage: 99.5% (35611 of 35793 framework uses), 24 missing classes, 53 missing members
type limit: already in MobiVM's compiler
sootcheck: 2997 classes, 15755 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.EncoderProfiles$AudioProfile (12)
- android.drm.DrmManagerClient (10)
- android.media.MediaDrm (10)
- android.service.wallpaper.WallpaperService$Engine (10)
- android.media.EncoderProfiles (8)
- android.media.ImageWriter (7)
- android.widget.Magnifier (7)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.hardware.camera2.CameraExtensionSession (4)
- android.service.notification.NotificationListenerService (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.service.wallpaper.WallpaperService (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.camera2.params.ExtensionSessionConfiguration (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession (1)
- android.hardware.camera2.params.MultiResolutionStreamInfo (1)
- android.view.ActionMode$Callback2 (1)
- android.view.RoundedCorner (1)
- android.view.inputmethod.TextSnapshot (1)
verify: 0 of 15755 app methods have code the JVM cannot map
lx: translated and assembled on Linux (476K for both iPhone and Simulator)
autostub: 30 classes generated (36 overrides inherited from the runtime), 50 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.microedition.khronos.egl.EGL10, javax.microedition.khronos.egl.EGLContext)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 1295 in ShaderView 1170x2289, 1 colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap '1/1' -> opened a dialog
- tap 'Default' -> nothing changed
- tap 'Open drawer' -> the screen changed
- tap 'Shader' -> the screen changed
- tap '#ifdef GL_FRAGMENT_PRECISION_H' -> nothing changed
- tap 'precision highp float;' -> nothing changed
- tap '#else' -> nothing changed
- tap 'precision mediump float;' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 28 views measured
- one-view relayout: 0.09 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 6.0 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL context ES 3
- GL surface in ShaderView (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.shadereditor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
headless: GL context ES 2
droid: SurfaceView surface held 1988 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
headless: GL context ES 3
headless: GL surface in ShaderView (depth 16, stencil 0)
headless: GL frame 1, 1170x2289
D/ProfileInstaller: Installing profile for de.markusfisch.android.shadereditor
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
