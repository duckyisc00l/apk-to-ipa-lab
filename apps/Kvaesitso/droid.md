# Android-lite: Kvaesitso

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 25631 classes
ctorfix: 1363 interface-method calls fixed in 676 classes
ctorfix: 99 super calls on indirect superinterfaces routed through a direct one in 38 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2736 shared return tails copied onto their paths in 1732 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 699 with too small a max stack, 364 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 25626 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 52 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 98.5% (28173 of 28611 framework uses), 77 missing classes, 132 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 26270 classes, 130929 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.util.MeasureUnit (16)
- android.icu.util.Measure (12)
- android.view.textclassifier.TextClassification (10)
- android.widget.Magnifier (10)
- android.service.notification.NotificationListenerService (9)
- android.content.Intent$ShortcutIconResource (8)
- android.icu.text.ListFormatter (8)
- android.renderscript.Allocation (8)
- android.accessibilityservice.AccessibilityService (7)
- android.graphics.HardwareRenderer (7)
- android.graphics.RuntimeShader (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.icu.text.DateIntervalFormat (6)
- android.icu.util.DateInterval (6)
- android.service.notification.NotificationListenerService$Ranking (5)
- android.telephony.PhoneNumberUtils (5)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.icu.text.PluralRules (4)
- android.media.ThumbnailUtils (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.renderscript.Type$Builder (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 130929 app methods have code the JVM cannot map
lx: translated and assembled on Linux (496K for both iPhone and Simulator)
autostub: 104 classes generated (89 overrides inherited from the runtime), 139 members added, 0 filled in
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

## Missing Android features hit
- android.icu.util.LocaleData.getMeasurementSystem()
- android.view.Window.setBackgroundBlurRadius()
- ContentResolver.query content://org.tasks
- intent android.intent.action.SHOW_ALARMS null
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap '02' -> nothing changed
- tap 'Tuesday, December 22, 2026' -> the screen changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'Set Kvaesitso as default home' -> nothing changed
- tap 'shortcuts.' -> nothing changed
- tap 'Turn off' -> the screen changed
- tap 'Web search' -> the screen changed
- tap 'YouTube' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 17.1 ms, worst 85.9 ms over 8 taps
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
- openUrl content://com.android.calendar/time/1797948143803
- open https://www.google.com/search?q=a
- open https://www.youtube.com/results?search_query=a

## Log (last 200 lines)
```
droid: start de.mm20.launcher2.release density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setBackgroundBlurRadius() (2)
- android.icu.util.LocaleData.getMeasurementSystem() (2)
- intent android.intent.action.SHOW_ALARMS null (1)
- ContentResolver.query content://org.tasks (1)
- ContentResolver.openInputStream content://com.android.calendar (1)
