# Android-lite: WaveUp

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3422 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 593 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1095 shared return tails copied onto their paths in 429 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 170 new arrays given a slot of their own
ctorfix: 597 constructors put back in 564 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 3516 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 105 files from the APK added to app.jar
coverage: 99.7% (37881 of 38011 framework uses), 22 missing classes, 71 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3953 classes, 19974 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.view.RoundedCorner (4)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityService (2)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.service.quicksettings.Tile (2)
- android.view.ScrollCaptureSession (2)
- android.view.ScrollCaptureTarget (2)
- android.view.SoundEffectConstants (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
- android.view.translation.ViewTranslationResponse (1)
verify: 0 of 19974 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 29 classes generated (49 overrides inherited from the runtime), 68 members added, 0 filled in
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
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Service' -> opened a dialog
- tap 'Enable' -> opened a dialog
- tap 'WaveUp modes' -> opened a dialog
- tap 'Wave mode' -> opened a dialog
- tap 'Pocket mode' -> opened a dialog
- tap 'Lock screen' -> opened a dialog
- tap 'Lock in landscape mode' -> opened a dialog
- tap 'Cover time before locking' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 117 views measured
- one-view relayout: 0.22 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 2.9 ms, worst 19.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.jarsilio.android.waveup density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "prefs_general". This can cause unintended behaviour, please use unique keys for every preference.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ProfileInstaller: Installing profile for com.jarsilio.android.waveup
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
