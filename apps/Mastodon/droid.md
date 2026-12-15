# Android-lite: Mastodon

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 1 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 2516 classes
ctorfix: 410 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 412 constructors put back in 383 classes
app classes: 2598 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 5 files from the APK added to app.jar
coverage: 99.6% (30794 of 30907 framework uses), 22 missing classes, 20 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (13)
- android.graphics.Movie (8)
- android.view.RoundedCorner (8)
- android.media.ExifInterface (6)
- android.renderscript.Allocation (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.transition.Transition (4)
- android.view.textclassifier.TextLanguage (4)
- android.icu.text.BreakIterator (3)
- android.transition.Fade (3)
- android.transition.TransitionManager (3)
- android.app.assist.AssistContent (2)
- android.drm.DrmManagerClient (2)
- android.media.MediaDrm (2)
- android.media.MediaScannerConnection (2)
- android.transition.ChangeBounds (2)
- android.view.textclassifier.TextLanguage$Request$Builder (2)
- android.renderscript.Element (1)
- android.renderscript.RenderScript (1)
- android.transition.ChangeScroll (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
verify: 0 of 15459 app methods have code the JVM cannot map
autostub: 26 classes generated (16 overrides inherited from the runtime), 26 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Join mastodon.social' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 41 views measured
- one-view relayout: 0.22 ms, 24 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.joinmastodon.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
