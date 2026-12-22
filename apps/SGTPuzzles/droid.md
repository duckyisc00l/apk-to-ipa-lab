# Android-lite: SGTPuzzles

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 92 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3978 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 737 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 783 shared return tails copied onto their paths in 388 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 191 new arrays given a slot of their own
ctorfix: 737 constructors put back in 706 classes
app classes: 4092 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 43
compat: 9 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.7% (35366 of 35482 framework uses), 21 missing classes, 69 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4529 classes, 23656 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.ScrollFeedbackProvider (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.AppComponentFactory (1)
- android.drm.DrmManagerClient (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.text.method.MetaKeyKeyListener (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
- android.view.translation.ViewTranslationResponse (1)
- android.webkit.SafeBrowsingResponse (1)

verify: 0 of 23656 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.2M for both iPhone and Simulator)
autostub: 36 classes generated (45 overrides inherited from the runtime), 67 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.05 ms, 5 views measured

## Notes (system actions)
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles

## Log (last 200 lines)
```
droid: start name.boyle.chris.sgtpuzzles density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
D/ProfileInstaller: Installing profile for name.boyle.chris.sgtpuzzles
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- the app closed its first screen 8 times in a row at launch; not restarting it again (3)
