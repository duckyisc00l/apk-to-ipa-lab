# Android-lite: OpenSudoku

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 31 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.6M
dex2jar: 1 dex files -> 3516 classes
ctorfix: 77 interface-method calls fixed in 34 classes
ctorfix: 586 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2365 shared return tails copied onto their paths in 487 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 68 with too small a max stack, 174 new arrays given a slot of their own
ctorfix: 589 constructors put back in 580 classes
app classes: 3598 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 105
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 18 files from the APK added to app.jar
coverage: 98.0% (9211 of 9399 framework uses), 39 missing classes, 55 missing members
type limit: already in MobiVM's compiler
sootcheck: 4035 classes, 18247 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.text.Annotation (6)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.MediaDrm (4)
- android.media.ToneGenerator (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.text.PositionedGlyphs (2)
- android.view.InputDevice$MotionRange (2)
- android.view.ScrollCaptureSession (2)
- android.view.ScrollCaptureTarget (2)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 18247 app methods have code the JVM cannot map
lx: translated and assembled on Linux (85M for both iPhone and Simulator)
autostub: 47 classes generated (39 overrides inherited from the runtime), 56 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.ToneGenerator.<init>

## Exploring (taps on the app's screens)
- tap 'OpenSudoku' -> opened a dialog
- tap 'Clean, open-source Sudoku' -> nothing changed
- tap '🎲  Play random puzzle' -> the screen changed
- tap 'Puzzle #19' -> the screen changed
- tap 'Mistakes: 0' -> the screen changed
- tap 'Hints: 0' -> nothing changed
- tap '⏱ 00:01' -> nothing changed
- tap '⏱ 00:02' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 15 views measured
- one-view relayout: 0.40 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 17.2 ms, worst 192.3 ms over 8 taps
- frame rate after taps: 59.3 fps (9 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.opensudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for org.moire.opensudoku
droid-missing: android.media.ToneGenerator.<init>
```

## Not covered yet: Android parts the app called while running (calls)
- android.media.ToneGenerator.<init> (2)
