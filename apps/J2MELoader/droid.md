# Android-lite: J2MELoader

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 13 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6538 classes
ctorfix: 1052 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 646 shared return tails copied onto their paths in 421 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 333 new arrays given a slot of their own
ctorfix: 1052 constructors put back in 1005 classes
app classes: 6699 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 344
compat: 13 missing methods rewritten, 1 without helper, 279 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 99.2% (35276 of 35564 framework uses), 38 missing classes, 81 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 7343 classes, 32076 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothSocket (23)
- android.media.EncoderProfiles$VideoProfile (17)
- android.drm.DrmManagerClient (14)
- android.media.MediaDrm (14)
- android.bluetooth.BluetoothDevice (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.media.EncoderProfiles (8)
- android.app.AppComponentFactory (6)
- android.bluetooth.BluetoothServerSocket (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.hardware.camera2.CameraExtensionSession (4)
- android.hardware.camera2.params.MultiResolutionStreamInfo (4)
- android.view.InputDevice$MotionRange (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.os.DropBoxManager$Entry (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.BitmapRegionDecoder (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
verify: 0 of 32076 app methods have code the JVM cannot map
lx: translated and assembled on Linux (15M for both iPhone and Simulator)
autostub: 46 classes generated (44 overrides inherited from the runtime), 79 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.microedition.util.ContextHolder, javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 4 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'J2ME Loader' -> opened a dialog
- tap 'Search' -> opened a dialog
- tap 'view' -> opened a dialog
- tap 'Warning' -> opened a dialog
- tap 'OK' -> the screen changed
- tap 'Search…' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 46 views measured
- one-view relayout: 0.18 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 3.1 ms, worst 13.3 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ru.playsoftware.j2meloader density 3.0 screen 1170x2289
I/a: ACRA is enabled for ru.playsoftware.j2meloader, initializing...
I/a: ACRA is disabled for ru.playsoftware.j2meloader
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for ru.playsoftware.j2meloader
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{61078690 id 7f09024a}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{61078690 id 7f09024a}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
