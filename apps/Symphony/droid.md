# Android-lite: Symphony

android.jar: /tmp/android-34.jar
assets: 20 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4324 classes
ctorfix: 62 interface-method calls fixed in 34 classes
ctorfix: 729 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3345 shared return tails copied onto their paths in 962 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 136 with too small a max stack, 136 new arrays given a slot of their own
ctorfix: 731 constructors put back in 727 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 4412 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 75 files from the APK added to app.jar
coverage: 98.9% (8584 of 8681 framework uses), 23 missing classes, 34 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 5056 classes, 23716 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (16)
- android.widget.Magnifier$Builder (7)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
- android.app.AppComponentFactory (1)
- android.os.NetworkOnMainThreadException (1)
- android.text.GraphemeClusterSegmentFinder (1)
- android.text.style.TtsSpan$Builder (1)
- android.text.style.TtsSpan$VerbatimBuilder (1)
- android.view.ActionMode$Callback2 (1)
- android.view.ScrollCaptureSession (1)
- android.view.inputmethod.HandwritingGesture (1)
- android.view.inputmethod.JoinOrSplitGesture (1)
- android.view.translation.TranslationRequestValue (1)
- android.view.translation.TranslationResponseValue (1)
verify: 0 of 23716 app methods have code the JVM cannot map
lx: translated and assembled on Linux (372K for both iPhone and Simulator)
autostub: 31 classes generated (36 overrides inherited from the runtime), 41 members added, 0 filled in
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
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Title' -> opened a dialog
- tap '0 songs' -> the screen changed
- tap 'Damn, this is so empty!' -> the screen changed
- tap 'Hint: You can add media folder' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 15 views measured
- one-view relayout: 0.20 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 14.5 ms, worst 41.7 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.zyrouge.symphony density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
D/ProfileInstaller: Installing profile for io.github.zyrouge.symphony
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
