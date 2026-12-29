# Android-lite: SquircleCE

android.jar: /tmp/android-34.jar
assets: 92 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: 2 dex files -> 11474 classes
ctorfix: 246 interface-method calls fixed in 152 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 2218 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1380 shared return tails copied onto their paths in 770 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 633 with too small a max stack, 910 new arrays given a slot of their own
ctorfix: 2221 constructors put back in 2191 classes
app classes: 11667 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 58 missing methods rewritten, 5 without helper, 5 classes absent from the rt
java resources: 4787 files from the APK added to app.jar
coverage: 98.8% (12128 of 12272 framework uses), 26 missing classes, 53 missing members
type limit: already in MobiVM's compiler
sootcheck: 12311 classes, 52096 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.lang.UCharacter (15)
- android.widget.Magnifier (10)
- android.widget.Magnifier$Builder (7)
- android.text.DynamicLayout$Builder (6)
- android.icu.text.BreakIterator (4)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.text.DynamicLayout (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.PixelCopy (1)
- android.view.ScrollCaptureSession (1)
- android.view.inputmethod.HandwritingGesture (1)
verify: 0 of 52096 app methods have code the JVM cannot map
lx: translated and assembled on Linux (468K for both iPhone and Simulator)
autostub: 38 classes generated (35 overrides inherited from the runtime), 55 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.reflect.RecordComponent)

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
- tap 'No open files' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 2.1 ms, worst 2.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.blacksquircle.ui density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/RootBeer: RootBeer: a() [-1] - /bin/su binary detected!
V/RootBeer: RootBeer: a() [-1] - /usr/bin/su binary detected!
D/ProfileInstaller: Installing profile for com.blacksquircle.ui
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
