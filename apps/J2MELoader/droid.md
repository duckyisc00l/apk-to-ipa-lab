# Android-lite: J2MELoader

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 13 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6538 classes
ctorfix: 1052 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1052 constructors put back in 1005 classes
app classes: 6699 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 344
compat: 13 missing methods rewritten, 1 without helper, 279 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 99.1% (35254 of 35564 framework uses), 43 missing classes, 84 missing members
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
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.hardware.camera2.CameraExtensionSession (4)
- android.hardware.camera2.params.MultiResolutionStreamInfo (4)
- android.text.PrecomputedText$Params (4)
- android.view.InputDevice$MotionRange (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.os.DropBoxManager$Entry (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
verify: 0 of 32076 app methods have code the JVM cannot map
autostub: 54 classes generated (57 overrides inherited from the runtime), 82 members added, 0 filled in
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
- full relayout: 0.3 ms, 46 views measured
- one-view relayout: 0.11 ms, 14 views measured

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
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3954d008 id 7f09024a}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3954d008 id 7f09024a}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
