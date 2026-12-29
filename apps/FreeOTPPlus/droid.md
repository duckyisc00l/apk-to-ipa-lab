# Android-lite: FreeOTPPlus

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5537 classes
ctorfix: 121 interface-method calls fixed in 65 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 848 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3093 shared return tails copied onto their paths in 736 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 197 with too small a max stack, 324 new arrays given a slot of their own
ctorfix: 854 constructors put back in 827 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5656 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 15
compat: 23 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 121 files from the APK added to app.jar
coverage: 98.9% (29262 of 29592 framework uses), 53 missing classes, 76 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6093 classes, 28353 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.view.textclassifier.TextClassification (15)
- android.media.ImageWriter (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.MediaDrm (11)
- android.widget.Magnifier (10)
- android.app.RemoteAction (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.widget.Magnifier$Builder (7)
- android.hardware.camera2.CameraExtensionSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 28353 app methods have code the JVM cannot map
lx: translated and assembled on Linux (580K for both iPhone and Simulator)
autostub: 71 classes generated (70 overrides inherited from the runtime), 75 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.reflect.RecordComponent)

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'FreeOTP+' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.9 ms, worst 1.9 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.liberty.android.freeotpplus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.liberty.android.freeotpplus
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
