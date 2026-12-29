# Android-lite: PPSSPP

android.jar: /tmp/android-34.jar
assets: 182 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5158 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 643 shared return tails copied onto their paths in 604 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 151 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 5158 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 48
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 98.8% (26910 of 27234 framework uses), 39 missing classes, 140 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5802 classes, 46636 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.app.Presentation (12)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.hardware.ConsumerIrManager (4)
- android.hardware.ConsumerIrManager$CarrierFrequencyRange (4)
- android.location.GpsStatus (4)
- android.app.ApplicationExitInfo (3)
- android.content.Intent$ShortcutIconResource (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
- android.drm.DrmManagerClient (2)
- android.graphics.YuvImage (2)
verify: 0 of 46636 app methods have code the JVM cannot map
lx: translated and assembled on Linux (80M for both iPhone and Simulator)
autostub: 55 classes generated (28 overrides inherited from the runtime), 137 members added, 0 filled in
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
native frames: 149 in NativeSurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit
- android.view.Window.isStatusBarContrastEnforced()
- android.view.Window.isNavigationBarContrastEnforced()
- android.view.View.requestUnbufferedDispatch()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ppsspp.ppsspp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/PpssppActivity: Activity #1 created
I/PpssppActivity: onCreate begin
I/PpssppActivity: Sensors (accelerometer:gyro): 1:1
I/TextRenderer: initializing TextDrawerAndroid java side
I/PpssppActivity: Ext storage: mounted /tmp/wide/PPSSPP/out/headless/data/external
I/PpssppActivity: Ext files dir: /tmp/wide/PPSSPP/out/headless/data/external/files
W/PPSSPPUriGrants: Don't have the user's config, not touching our URI grants.
I/PpssppActivity: SD card found: /
I/PpssppActivity: SD card: /
I/PpssppActivity: Changing requested rotation to 0 ('0') (Initialize)
I/PpssppActivity: Rotation already set.
I/PpssppActivity: Taking audio focus
droid-missing: android.view.Window.isStatusBarContrastEnforced()
droid-missing: android.view.Window.isNavigationBarContrastEnforced()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/PpssppActivity: onCreate end
I/PpssppActivity: onStart begin
I/PpssppActivity: Displays:
#0 "iPhone" 1170x2289 60.00Hz type=? flags=0x3 product=none: ours

I/PpssppActivity: Activity #1: not starting the render loop yet, no surface
I/PpssppActivity: onStart end
I/PpssppActivity: onResume begin
I/PpssppActivity: Rotation already set.
I/PpssppActivity: onResume end
droid-missing: android.view.View.requestUnbufferedDispatch()

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.isStatusBarContrastEnforced() (2)
- android.view.Window.isNavigationBarContrastEnforced() (2)
- android.view.View.requestUnbufferedDispatch() (2)
