# Android-lite: Kvaesitso

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.9M
dex2jar: 3 dex files -> 25724 classes
ctorfix: 1369 interface-method calls fixed in 670 classes
ctorfix: 99 super calls on indirect superinterfaces routed through a direct one in 38 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2497 shared return tails copied onto their paths in 2284 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 422 with too small a max stack, 381 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 25719 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 51 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 98.8% (28311 of 28649 framework uses), 62 missing classes, 101 missing members
type limit: already in MobiVM's compiler
sootcheck: 26363 classes, 130990 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (10)
- android.widget.Magnifier (10)
- android.renderscript.Allocation (9)
- android.service.notification.NotificationListenerService (9)
- android.content.Intent$ShortcutIconResource (8)
- android.icu.text.ListFormatter (8)
- android.accessibilityservice.AccessibilityService (7)
- android.graphics.HardwareRenderer (7)
- android.graphics.RuntimeShader (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.icu.text.DateIntervalFormat (6)
- android.icu.util.DateInterval (6)
- android.service.notification.NotificationListenerService$Ranking (5)
- android.telephony.PhoneNumberUtils (5)
- android.icu.text.PluralRules (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.renderscript.Type$Builder (4)
- android.text.Annotation (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.graphics.HardwareRenderer$FrameRenderRequest (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 130990 app methods have code the JVM cannot map
lx: translated and assembled on Linux (508K for both iPhone and Simulator)
autostub: 86 classes generated (82 overrides inherited from the runtime), 108 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.icu.util.LocaleData.getMeasurementSystem()
- android.view.Window.setBackgroundBlurRadius()
- ContentResolver.query content://org.tasks
- intent android.intent.action.SHOW_ALARMS null
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap '11' -> nothing changed
- tap '33' -> nothing changed
- tap 'Tuesday, December 29, 2026' -> the screen changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'Set Kvaesitso as default home' -> nothing changed
- tap 'shortcuts.' -> nothing changed
- tap 'Turn off' -> the screen changed
- tap 'Web search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 4.4 ms, worst 80.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 1000 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 1000 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- openUrl content://com.android.calendar/time/1798544004668
- open https://www.google.com/search?q=a

## Log (last 200 lines)
```
droid: start de.mm20.launcher2.release density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setBackgroundBlurRadius() (2)
- android.icu.util.LocaleData.getMeasurementSystem() (2)
- intent android.intent.action.SHOW_ALARMS null (1)
- ContentResolver.query content://org.tasks (1)
- ContentResolver.openInputStream content://com.android.calendar (1)
