# Android-lite: ConnectBot

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.2M
dex2jar: 1 dex files -> 6695 classes
ctorfix: 106 interface-method calls fixed in 55 classes
ctorfix: 848 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 341 with too small a max stack
ctorfix: 852 constructors put back in 835 classes
app classes: 6785 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 374
compat: 21 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 119 files from the APK added to app.jar
coverage: 98.7% (22694 of 23002 framework uses), 55 missing classes, 87 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.text.PositionedGlyphs (15)
- android.app.ApplicationExitInfo (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.graphics.Movie (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.icu.text.Bidi (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.media.MediaDrm (4)
- android.text.Annotation (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.icu.lang.UCharacter (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 31936 app methods have code the JVM cannot map
autostub: 75 classes generated (81 overrides inherited from the runtime), 87 members added, 0 filled in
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

## Exploring (taps on the app's screens)
- tap 'No hosts configured' -> nothing changed
- tap 'Add host' -> the screen changed
- tap 'Nickname' -> nothing changed; keyboard came up, typed text showed
- tap 'Protocol' -> opened a menu or pop-up
- tap 'ssh' -> nothing changed
- tap 'Username' -> nothing changed; keyboard came up, typed text showed
- tap 'Host' -> nothing changed
- tap 'Port' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.connectbot density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /tmp/wide/ConnectBot/out/work/bundle/res/raw/bell.ogg
droid: Conscrypt replaced by the platform TLS
audio: can't read /tmp/wide/ConnectBot/out/work/bundle/res/raw/bell.ogg: java.io.IOException: Failed to instantiate extractor.
D/ProfileInstaller: Installing profile for org.connectbot
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
