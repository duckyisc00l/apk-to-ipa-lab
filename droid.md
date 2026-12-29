# Android-lite: xAegis

android.jar: /tmp/android-34.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.2M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 4405 classes
ctorfix: 852 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 728 shared return tails copied onto their paths in 452 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 476 new arrays given a slot of their own
ctorfix: 857 constructors put back in 790 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4562 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 6
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 124 files from the APK added to app.jar
coverage: 99.8% (45183 of 45289 framework uses), 17 missing classes, 48 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.media.ImageWriter (6)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.quicksettings.Tile (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.drm.DrmManagerClient (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.media.MediaDrm (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.PixelCopy (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 30511 app methods have code the JVM cannot map
autostub: 26 classes generated (50 overrides inherited from the runtime), 46 members added, 0 filled in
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
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Aegis is a free, secure and op' -> nothing changed
- tap 'app' -> nothing changed
- tap 'setup first and then head over' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 20 views measured
- one-view relayout: 0.36 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.1 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.beemdevelopment.aegis density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.beemdevelopment.aegis
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
