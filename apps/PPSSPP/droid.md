# Android-lite: PPSSPP

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 182 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: 1 dex files -> 5150 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 643 shared return tails copied onto their paths in 604 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 151 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 5150 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 47
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 98.7% (26774 of 27126 framework uses), 47 missing classes, 148 missing members
type limit: already in MobiVM's compiler
sootcheck: 5794 classes, 46597 methods read, 0 MobiVM can't read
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
- android.content.pm.PermissionInfo (4)
- android.hardware.ConsumerIrManager (4)
- android.hardware.ConsumerIrManager$CarrierFrequencyRange (4)
- android.location.GpsStatus (4)
- android.app.ApplicationExitInfo (3)
- android.content.Intent$ShortcutIconResource (3)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.GrammaticalInflectionManager (2)
verify: 0 of 46597 app methods have code the JVM cannot map
lx: translated and assembled on Linux (79M for both iPhone and Simulator)
autostub: 67 classes generated (34 overrides inherited from the runtime), 145 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'OK' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 27 views measured
- one-view relayout: 0.06 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 5.7 ms, worst 5.7 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.ppsspp.ppsspp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/PpssppActivity: LoadLibrary failed, UnsatifiedLinkError: java.lang.UnsatisfiedLinkError: no ppsspp_jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/PpssppActivity: onWindowFocusChanged
D/ProfileInstaller: Installing profile for org.ppsspp.ppsspp
I/PpssppActivity: onWindowFocusChanged
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/PpssppActivity: onWindowFocusChanged
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
