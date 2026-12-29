# Android-lite: Forecastie

android.jar: /tmp/android-34.jar
assets: 8 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 4395 classes
ctorfix: 534 shared return tails copied onto their paths in 446 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 122 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 4394 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.6% (52354 of 52565 framework uses), 22 missing classes, 108 missing members
type limit: already in MobiVM's compiler
sootcheck: 5038 classes, 42283 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.location.GnssStatus$Callback (2)
- android.telephony.mbms.ServiceInfo (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.drm.DrmManagerClient (1)
- android.media.MediaDrm (1)
- android.os.NetworkOnMainThreadException (1)
- android.view.DragAndDropPermissions (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
verify: 0 of 42283 app methods have code the JVM cannot map
autostub: 35 classes generated (16 overrides inherited from the runtime), 109 members added, 0 filled in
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
- tap 'London, GB' -> nothing changed
- tap 'Refresh' -> nothing changed
- tap 'Search' -> opened a dialog
- tap '11.3 °C' -> nothing changed
- tap 'Overcast clouds' -> nothing changed
- tap 'Wind: 4.1 m/s ↗' -> nothing changed
- tap 'Pressure: 1013.0 hPa/mBar' -> nothing changed
- tap 'Humidity: 84 %' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 209 views measured
- one-view relayout: 0.27 ms, 29 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 20.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cz.martykan.forecastie density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
droid: 4 widget provider(s) drawing their iPhone widgets
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
