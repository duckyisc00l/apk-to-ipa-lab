# Android-lite: BooksStory

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 114 files in the APK, 0 under names that start with a dot
own APK kept for native code: 24M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 12293 classes
ctorfix: 326 interface-method calls fixed in 163 classes
ctorfix: 1 super calls on indirect superinterfaces routed through a direct one in 1 classes
ctorfix: 923 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1246 shared return tails copied onto their paths in 589 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 269 with too small a max stack, 341 new arrays given a slot of their own
ctorfix: 2 package-private classes used from other packages made public
ctorfix: 926 constructors put back in 903 classes
app classes: 12484 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 34 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 178 files from the APK added to app.jar
coverage: 99.1% (15388 of 15524 framework uses), 27 missing classes, 57 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 13128 classes, 45810 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.media.MediaDrm (4)
- android.text.Annotation (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.view.ActionMode$Callback2 (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.os.NetworkOnMainThreadException (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.method.MetaKeyKeyListener (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ScrollCaptureSession (1)
- android.view.inputmethod.HandwritingGesture (1)
- android.view.inputmethod.JoinOrSplitGesture (1)
verify: 0 of 45810 app methods have code the JVM cannot map
lx: translated and assembled on Linux (456K for both iPhone and Simulator)
autostub: 39 classes generated (36 overrides inherited from the runtime), 62 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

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

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'To a world where words charm,' -> nothing changed
- tap 'incredible adventures! Let's s' -> nothing changed
- tap 'Language preferences' -> nothing changed
- tap 'Deutsch' -> the screen changed
- tap 'English' -> the screen changed
- tap 'Español' -> the screen changed
- tap 'Français' -> the screen changed
- tap 'Italiano' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 8 views measured
- one-view relayout: 0.14 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 22.4 ms, worst 40.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ua.acclorite.book_story density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/INFO: Updating setting: [theme_contrast].
I/INFO: Updating setting: [font].
I/INFO: Updating setting: [font_style].
I/INFO: Updating setting: [guide].
I/INFO: Successfully initialized setting: [pure_dark].
I/INFO: Updating setting: [pure_dark].
I/INFO: Updating setting: [theme].
I/INFO: Successfully initialized setting: [font].
I/INFO: Updating setting: [double_press_exit].
I/INFO: Updating setting: [dark_theme].
I/INFO: Successfully initialized setting: [dark_theme].
I/INFO: Updating setting: [font_thickness].
I/INFO: Updating setting: [font_size].
I/INFO: Successfully initialized setting: [font_size].
I/INFO: Updating setting: [line_height].
I/INFO: Successfully initialized setting: [theme].
I/INFO: Updating setting: [language].
I/INFO: Successfully initialized setting: [theme_contrast].
I/INFO: Successfully initialized setting: [font_thickness].
I/INFO: Successfully initialized setting: [line_height].

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
