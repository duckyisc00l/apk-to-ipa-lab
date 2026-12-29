# Android-lite: SimpleAlarm

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 13292 classes
ctorfix: 17 interface-method calls fixed in 17 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 4195 shared return tails copied onto their paths in 2363 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 255 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 13291 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 79 missing methods rewritten, 5 without helper, 52 classes absent from the rt
java resources: 69 files from the APK added to app.jar
coverage: 99.4% (64145 of 64514 framework uses), 44 missing classes, 137 missing members
type limit: already in MobiVM's compiler
sootcheck: 13935 classes, 89834 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (11)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (3)
- android.os.DropBoxManager$Entry (3)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
verify: 0 of 89834 app methods have code the JVM cannot map
autostub: 58 classes generated (40 overrides inherited from the runtime), 138 members added, 0 filled in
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
- intent android.intent.action.RINGTONE_PICKER null

## Exploring (taps on the app's screens)
- tap '8:30' -> nothing changed
- tap 'AM' -> opened a dialog
- tap 'Mon, Tue, Wed, Thu, Fri' -> the screen changed
- tap 'Repeat' -> opened a dialog
- tap 'Ringtone' -> nothing changed
- tap 'Default' -> nothing changed
- tap 'Gentle pre-alarm' -> the screen changed
- tap 'OK' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 81 views measured
- one-view relayout: 0.12 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 17.4 ms, worst 48.4 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.better.alarm density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for com.better.alarm, initializing...
D/DataStoreAlarmsRepository: [main] - create() took 26ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Store took 2ms

W/Alarms: [main] - migrateDatabase() found 0 alarms in SQLite database...

D/Alarms: [main] - insertDefaultAlarms() adding default alarms ...

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - added 0 [ ] 0:0 _______ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Store took 13ms

D/Alarms: [main] - [Alarm 0] entering [RootState, DisabledState]

D/Alarms: [main] - [Alarm 0] event Change(value=0 [ ] 8:30 mtwtf__ ) -> (DisabledState > RootState)

## Not covered yet: Android parts the app called while running (calls)
- intent android.intent.action.RINGTONE_PICKER null (2)
