# Android-lite: FossifyClock

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 6.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5361 classes
ctorfix: 35 interface-method calls fixed in 22 classes
ctorfix: 870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1381 shared return tails copied onto their paths in 620 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 240 with too small a max stack, 244 new arrays given a slot of their own
ctorfix: 874 constructors put back in 837 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 5471 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 22 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 611 files from the APK added to app.jar
coverage: 99.6% (44972 of 45175 framework uses), 38 missing classes, 69 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6115 classes, 34459 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaDrm (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.provider.BlockedNumberContract$BlockedNumbers (4)
- android.telephony.PhoneNumberUtils (4)
- android.text.Annotation (4)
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
- android.view.inputmethod.SelectGesture (2)
verify: 0 of 34459 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 55 classes generated (80 overrides inherited from the runtime), 70 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap '11:18:21 AM' -> the screen changed
- tap '11:18:23 AM' -> the screen changed
- tap '11:18:25 AM' -> the screen changed
- tap '11:18:27 AM' -> the screen changed
- tap '11:18:28 AM' -> the screen changed
- tap '11:18:30 AM' -> the screen changed
- tap '11:18:32 AM' -> the screen changed
- tap '11:18:34 AM' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (12 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.8 ms, 101 views measured
- one-view relayout: 0.47 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 1.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
droid: 2 widget provider(s) drawing their iPhone widgets
droid-missing: android.widget.AnalogClock.<init>
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 65 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 38 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.AnalogClock.<init> (2)
