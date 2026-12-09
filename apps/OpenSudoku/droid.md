# Android-lite: OpenSudoku

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3355 classes
ctorfix: 65 interface-method calls fixed in 28 classes
ctorfix: 569 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 68 with too small a max stack
ctorfix: 572 constructors put back in 563 classes
app classes: 3434 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 105
compat: 13 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 18 files from the APK added to app.jar
coverage: 96.6% (8854 of 9168 framework uses), 50 missing classes, 96 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera (19)
- android.hardware.Camera$Parameters (15)
- android.view.textclassifier.TextClassification (12)
- android.hardware.Camera$Size (10)
- android.widget.Magnifier (10)
- android.provider.DocumentsContract (8)
- android.hardware.Camera$CameraInfo (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.text.Annotation (6)
- android.content.UriPermission (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.app.ActivityOptions (4)
- android.media.ToneGenerator (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.BaseInputConnection (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
autostub: 64 classes generated (62 overrides inherited from the runtime), 97 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 15 views measured
- one-view relayout: 0.28 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.opensudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for org.moire.opensudoku
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
