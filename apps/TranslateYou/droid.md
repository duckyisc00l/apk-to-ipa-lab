# Android-lite: TranslateYou

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.4M
dex2jar: 1 dex files -> 4103 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: 626 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2404 shared return tails copied onto their paths in 537 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 229 new arrays given a slot of their own
ctorfix: 631 constructors put back in 621 classes
app classes: 4189 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 19; native methods with no stand-in: 24
compat: 18 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 105 files from the APK added to app.jar
coverage: 98.9% (12646 of 12793 framework uses), 35 missing classes, 40 missing members
type limit: already in MobiVM's compiler
sootcheck: 4626 classes, 22833 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.view.textclassifier.TextClassification (7)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.PictureInPictureUiState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.ScrollCaptureSession (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.InsertGesture (2)
- android.view.inputmethod.RemoveSpaceGesture (2)
- android.view.inputmethod.SelectGesture (2)
verify: 0 of 22833 app methods have code the JVM cannot map
lx: translated and assembled on Linux (20M for both iPhone and Simulator)
autostub: 49 classes generated (54 overrides inherited from the runtime), 43 members added, 0 filled in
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
- `explore 8` -> 4 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.speech.SpeechRecognizer.isRecognitionAvailable()

## Exploring (taps on the app's screens)
- tap 'Enter text' -> opened a menu or pop-up; keyboard came up, typed text showed
- tap 'Auto' -> opened a dialog
- tap 'English' -> opened a dialog
- tap 'Translate You' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.08 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.7 ms, worst 29.8 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bnyro.translate density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/engine: Mozhi
I/OkHttp: --> GET https://mozhi.aryak.me/api/target_languages/?engine=google
I/OkHttp: --> END GET
droid-missing: android.speech.SpeechRecognizer.isRecognitionAvailable()
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
D/ProfileInstaller: Installing profile for com.bnyro.translate
bench: keyboard up for r6 (input type 0x28001, action 6)
bench: keyboard up for r6 (input type 0x28001, action 6)
I/OkHttp: <-- HTTP FAILED: java.net.SocketException: Network is unreachable. https://mozhi.aryak.me/api/target_languages/?engine=google (10261ms)
E/Fetching languages: java.net.SocketException: Network is unreachable
droid-toast: Network is unreachable
I/OkHttp: --> POST https://mozhi.aryak.me/api/translate/
I/OkHttp: Content-Type: multipart/form-data; boundary=6e110b27-cb98-4970-996e-3a224bc199b0
I/OkHttp: Content-Length: 715
I/OkHttp: 
I/OkHttp: --6e110b27-cb98-4970-996e-3a224bc199b0
Content-Disposition: form-data; name="engine"
Content-Transfer-Encoding: binary
Content-Type: text/plain; charset=UTF-8


## Not covered yet: Android parts the app called while running (calls)
- android.speech.SpeechRecognizer.isRecognitionAvailable() (2)
