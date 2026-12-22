# Android-lite: ClockYou

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: 2 dex files -> 4883 classes
ctorfix: 846 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2732 shared return tails copied onto their paths in 698 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 279 new arrays given a slot of their own
ctorfix: 850 constructors put back in 816 classes
app classes: 5004 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 98.9% (22322 of 22561 framework uses), 42 missing classes, 84 missing members
type limit: already in MobiVM's compiler
sootcheck: 5441 classes, 27692 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (16)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.widget.AnalogClock (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.text.Annotation (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.view.RoundedCorner (3)
- android.view.ScrollCaptureSession (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.drm.DrmManagerClient (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 27692 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 52 classes generated (54 overrides inherited from the runtime), 82 members added, 0 filled in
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

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap 'Full-screen alarms' -> nothing changed
- tap 'appear over the lock screen.' -> nothing changed
- tap 'Maybe later' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 17.0 ms, worst 39.0 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bnyro.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 447 ms
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 41 ms
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 48 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 19 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 50 ms
droid-missing: android.widget.AnalogClock.<init>
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 6 ms
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
D/ProfileInstaller: Installing profile for com.bnyro.clock
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.AnalogClock.<init> (2)
