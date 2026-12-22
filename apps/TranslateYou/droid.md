# Android-lite: TranslateYou

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.4M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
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
coverage: 98.7% (12640 of 12811 framework uses), 38 missing classes, 55 missing members
type limit: big methods are typed with Soot's older type assigner when it can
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
- android.app.PictureInPictureUiState (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.graphics.text.PositionedGlyphs (2)
- android.view.InputDevice$MotionRange (2)
- android.view.ScrollCaptureSession (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.InsertGesture (2)
verify: 0 of 22833 app methods have code the JVM cannot map
lx: translated and assembled on Linux (20M for both iPhone and Simulator)
autostub: 54 classes generated (54 overrides inherited from the runtime), 58 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isRecognitionAvailable()

## Exploring (taps on the app's screens)
- tap 'Enter text' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Auto' -> opened a dialog
- tap 'English' -> the screen changed
- tap 'Translate You' -> nothing changed
- tap 'TRANSLATION ENGINE' -> nothing changed
- tap 'Selected engine' -> opened a menu or pop-up
- tap 'Mozhi' -> nothing changed
- tap 'Instance' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 25.1 ms, worst 58.8 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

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
I/OkHttp: <-- 200 OK https://mozhi.aryak.me/api/target_languages/?engine=google (1064ms)
I/OkHttp: Access-Control-Allow-Origin: *
I/OkHttp: Alt-Svc: h3=":443"; ma=2592000
I/OkHttp: Content-Security-Policy: default-src 'self'; style-src 'self' 'unsafe-inline'; img-src 'self' data:; font-src 'self'; script-src 'self' 'unsafe-inline'; frame-ancestors 'self'; form-action 'self'; base-uri 'self'; connect-src 'self';
I/OkHttp: Content-Type: application/json; charset=utf-8
I/OkHttp: Date: Tue, 22 Dec 2026 14:01:19 GMT
I/OkHttp: Referrer-Policy: no-referrer
I/OkHttp: Strict-Transport-Security: max-age=31536000; includeSubDomains; preload
I/OkHttp: Vary: Accept-Encoding
I/OkHttp: Via: 1.1 Caddy
I/OkHttp: X-Content-Type-Options: nosniff
I/OkHttp: X-Frame-Options: SAMEORIGIN
I/OkHttp: X-Xss-Protection: 1; mode=block
I/OkHttp: 

## Not covered yet: Android parts the app called while running (calls)
- android.speech.SpeechRecognizer.isRecognitionAvailable() (2)
