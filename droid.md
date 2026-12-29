# Android-lite: lFossifyCalc

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5280 classes
ctorfix: 34 interface-method calls fixed in 22 classes
ctorfix: 891 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1335 shared return tails copied onto their paths in 596 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 228 with too small a max stack, 234 new arrays given a slot of their own
ctorfix: 895 constructors put back in 861 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 5382 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 19 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.5% (41805 of 42012 framework uses), 39 missing classes, 68 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6026 classes, 33471 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
verify: 0 of 33471 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 55 classes generated (76 overrides inherited from the runtime), 69 members added, 0 filled in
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 177 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language he (730 texts; phone: [he-IL])
droid: locale he_IL, screens right to left
droid: start org.fossify.math density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_math_helpers_MyWidgetProvider-small drawn 510x510 px, 23 place(s) to tap, in 56 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-medium drawn 1092x510 px, 23 place(s) to tap, in 39 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-large drawn 1092x1146 px, 23 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for org.fossify.math
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)
download sha1 f663bda6feb4d904f86525d6de4cf0eb4072c54c, sha256 7c5443c22d6d62c67dfe80df33ea9161ff0fa440f92590bcb45d7008b57613ed
