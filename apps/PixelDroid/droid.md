# Android-lite: PixelDroid

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.6M
dex2jar: 2 dex files -> 5223 classes
ctorfix: 66 interface-method calls fixed in 41 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 777 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1752 shared return tails copied onto their paths in 497 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 398 with too small a max stack, 451 new arrays given a slot of their own
ctorfix: 779 constructors put back in 731 classes
app classes: 5373 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 24
compat: 22 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 134 files from the APK added to app.jar
coverage: 99.8% (63200 of 63353 framework uses), 22 missing classes, 55 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (21)
- android.graphics.Gainmap (17)
- android.media.ImageWriter (5)
- android.view.RoundedCorner (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.MediaDrm (4)
- android.hardware.camera2.DngCreator (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.app.PictureInPictureUiState (2)
- android.graphics.YuvImage (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaScannerConnection (1)
- android.text.DynamicLayout (1)
- android.view.PixelCopy (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 29824 app methods have code the JVM cannot map
lx: translated and assembled on Linux (88M for both iPhone and Simulator)
autostub: 32 classes generated (66 overrides inherited from the runtime), 56 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'What's an instance?' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 28 views measured
- one-view relayout: 0.34 ms, 28 views measured

## Speed on the bench (taps)
- tap response: median 26.2 ms, worst 26.2 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.pixeldroid.app density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
