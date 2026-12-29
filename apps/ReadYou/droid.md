# Android-lite: ReadYou

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.4M
dex2jar: 2 dex files -> 16338 classes
ctorfix: 302 interface-method calls fixed in 114 classes
ctorfix: 4 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 2763 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1681 shared return tails copied onto their paths in 900 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 440 with too small a max stack, 282 new arrays given a slot of their own
ctorfix: 2766 constructors put back in 2727 classes
app classes: 16584 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 164 files from the APK added to app.jar
coverage: 99.3% (33962 of 34196 framework uses), 40 missing classes, 81 missing members
type limit: already in MobiVM's compiler
sootcheck: 17228 classes, 68554 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.widget.Magnifier$Builder (7)
- android.security.KeyChain (6)
- android.text.Annotation (6)
- android.view.textclassifier.TextClassifier (5)
- android.media.MediaDrm (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassificationManager (3)
- android.view.textclassifier.TextLanguage (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.app.ApplicationExitInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.view.ScrollCaptureTarget (2)
- android.view.inputmethod.DeleteGesture (2)
- android.view.inputmethod.InsertGesture (2)
verify: 0 of 68554 app methods have code the JVM cannot map
lx: translated and assembled on Linux (468K for both iPhone and Simulator)
autostub: 59 classes generated (62 overrides inherited from the runtime), 87 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.nio.file.Files)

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
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (18 views measured)
- idle main thread: longest task 44 ms, 4 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.5 ms, worst 14.5 ms over 1 taps
- frame rate after taps: 52.0 fps (12 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s60
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s70
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: nv40

## Not covered yet: Android parts the app called while running (calls)
- android.os.PowerManager.isLowPowerStandbyEnabled() (2)
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
- android.os.PowerManag (1)
