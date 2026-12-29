# Android-lite: bFossifyNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5156 classes
ctorfix: 32 interface-method calls fixed in 20 classes
ctorfix: 788 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1436 shared return tails copied onto their paths in 623 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 239 with too small a max stack, 241 new arrays given a slot of their own
ctorfix: 792 constructors put back in 756 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 5262 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 16 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.5% (44022 of 44245 framework uses), 46 missing classes, 73 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5699 classes, 30493 methods read, 0 MobiVM can't read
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
- android.text.method.ArrowKeyMovementMethod (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.media.MediaScannerConnection (2)
- android.print.PrintAttributes$Builder (2)
- android.view.ScrollCaptureTarget (2)
verify: 0 of 30493 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 61 classes generated (97 overrides inherited from the runtime), 74 members added, 0 filled in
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
- full relayout: 0.2 ms, 22 views measured
- one-view relayout: 0.15 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus org.fossify.commons.views.MyEditText{457c9034 id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{457c9034 id 7f0903b7}
droid: 1 widget provider(s) drawing their iPhone widgets
droid: focus org.fossify.commons.views.MyEditText{401f7633 id 7f0903b7}
droid: focus org.fossify.commons.views.MyEditText{401f7633 id 7f0903b7}
D/ProfileInstaller: Installing profile for org.fossify.notes
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (1 files),armeabi-v7a (1 files),x86 (1 files),x86_64 (1 files)
download sha1 639ed10e967eb3b963f17ce32a64b62e499062e5, sha256 5a56e0e39cc488e1f3b947d3801006d3b7450ec73c67f03195c64c5fd3b6bced
