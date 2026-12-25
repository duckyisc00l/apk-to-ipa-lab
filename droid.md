# Android-lite: BouncingOrb

android.jar: /tmp/android-34.jar
assets: 31 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4702 classes
ctorfix: 17 interface-method calls fixed in 15 classes
ctorfix: 664 shared return tails copied onto their paths in 503 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 162 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 4702 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 88
compat: 17 missing methods rewritten, 7 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.2% (33793 of 34063 framework uses), 28 missing classes, 130 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.graphics.RegionIterator (5)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.media.MediaDrm (1)
- android.os.NetworkOnMainThreadException (1)
- android.telephony.SubscriptionManager (1)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 38197 app methods have code the JVM cannot map
autostub: 46 classes generated (21 overrides inherited from the runtime), 128 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 71%` -> ok
- `wait 6000` -> ok
- `shot 1-levels` -> saved 1-levels.png
- `tapxy 25% 38%` -> ok
- `wait 8000` -> ok
- `shot 1b-level-1` -> saved 1b-level-1.png
- `tapxy 90% 85%` -> ok
- `wait 2000` -> ok
- `tapxy 90% 85%` -> ok
- `wait 2000` -> ok
- `shot 2-playing` -> saved 2-playing.png
- `tapxy 10% 85%` -> ok
- `wait 4000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 592 in GameActivitySurfaceView 2289x1170, 64 or more colours on screen

## Missing Android features hit
- android.view.View.setOnCapturedPointerListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.maheshwaran.bouncingorb density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/gti.InputConnection: InputConnection created
D/gti.InputConnection: setEditorInfo
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/GameActivity: Looking for library libgame.so
I/GameActivity: Found library libgame.so. Loading...
droid-missing: android.view.View.setOnCapturedPointerListener()
droid: SurfaceView 0x0 attached, 2 callbacks: surface not yet
V/GameActivity: onImeInsetsChanged from Text Listener
droid: SurfaceView 2289x1170 attached, 2 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 2 callbacks: surface created
E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: setSoftKeyboardActive, active: false
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.setOnCapturedPointerListener() (2)
