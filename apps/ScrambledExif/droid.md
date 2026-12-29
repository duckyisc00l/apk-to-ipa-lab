# Android-lite: ScrambledExif

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.7M
dex2jar: 1 dex files -> 3300 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 586 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 992 shared return tails copied onto their paths in 408 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 226 new arrays given a slot of their own
ctorfix: 589 constructors put back in 561 classes
app classes: 3390 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 102 files from the APK added to app.jar
coverage: 99.7% (38030 of 38146 framework uses), 20 missing classes, 65 missing members
type limit: already in MobiVM's compiler
sootcheck: 3827 classes, 19396 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.RoundedCorner (4)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.PictureInPictureUiState (2)
- android.drm.DrmManagerClient (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm (2)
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

## Missing methods and fields in classes the runtime has (uses)
verify: 0 of 19396 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 26 classes generated (44 overrides inherited from the runtime), 62 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Scrambled Exif' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 38 views measured
- one-view relayout: 0.22 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 0.5 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.jarsilio.android.scrambledeggsif density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.jarsilio.android.scrambledeggsif
```

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "getprop": an iPhone app can't start other programs (2)
