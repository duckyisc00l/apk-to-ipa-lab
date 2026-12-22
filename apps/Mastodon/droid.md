# Android-lite: Mastodon

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 1 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 2516 classes
ctorfix: 410 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 370 shared return tails copied onto their paths in 147 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 160 new arrays given a slot of their own
ctorfix: 412 constructors put back in 383 classes
app classes: 2598 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 5 files from the APK added to app.jar
coverage: 99.7% (30824 of 30907 framework uses), 16 missing classes, 19 missing members
type limit: already in MobiVM's compiler
sootcheck: 3035 classes, 15459 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Movie (8)
- android.view.RoundedCorner (8)
- android.media.ExifInterface (6)
- android.renderscript.Allocation (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.view.textclassifier.TextLanguage (4)
- android.icu.text.BreakIterator (3)
- android.app.assist.AssistContent (2)
- android.drm.DrmManagerClient (2)
- android.media.MediaDrm (2)
- android.media.MediaScannerConnection (2)
- android.view.textclassifier.TextLanguage$Request$Builder (2)
- android.renderscript.Element (1)
- android.renderscript.RenderScript (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (8)
- android.widget.Toolbar.getNavigationIcon()Landroid/graphics/drawable/Drawable; (3)
- android.content.ComponentName.createRelative(Landroid/content/Context;Ljava/lang/String;)Landroid/content/ComponentName; (2)
- android.view.View.overScrollBy(IIIIIIIIZ)Z (2)
verify: 0 of 15459 app methods have code the JVM cannot map
autostub: 19 classes generated (13 overrides inherited from the runtime), 25 members added, 0 filled in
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
- full relayout: 0.1 ms, 41 views measured
- one-view relayout: 0.09 ms, 24 views measured

## Speed on the bench (taps)
- tap response: median 4.3 ms, worst 4.3 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.joinmastodon.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
