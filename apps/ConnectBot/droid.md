# Android-lite: ConnectBot

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.9M
dex2jar: 2 dex files -> 8931 classes
ctorfix: 194 interface-method calls fixed in 101 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 1208 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5322 shared return tails copied onto their paths in 1220 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 274 with too small a max stack, 647 new arrays given a slot of their own
ctorfix: 1212 constructors put back in 1192 classes
app classes: 9038 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 402
compat: 36 missing methods rewritten, 6 without helper, 2 classes absent from the rt
java resources: 123 files from the APK added to app.jar
coverage: 98.4% (24707 of 25118 framework uses), 58 missing classes, 102 missing members
type limit: already in MobiVM's compiler
sootcheck: 9475 classes, 40339 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.text.PositionedGlyphs (27)
- android.view.textclassifier.TextClassification (16)
- android.app.ApplicationExitInfo (15)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.icu.text.BreakIterator (11)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.nfc.tech.IsoDep (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.graphics.Movie (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.nfc.tech.Ndef (6)
- android.icu.text.Bidi (5)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.text.Annotation (4)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (4)
- android.view.inputmethod.InsertGesture (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 40339 app methods have code the JVM cannot map
lx: translated and assembled on Linux (8.5M for both iPhone and Simulator)
autostub: 81 classes generated (73 overrides inherited from the runtime), 103 members added, 0 filled in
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

## Speed on the bench (taps)
- tap response: median 25.7 ms, worst 158.1 ms over 8 taps
- frame rate after taps: 59.4 fps (7 of 720 frames dropped)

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
