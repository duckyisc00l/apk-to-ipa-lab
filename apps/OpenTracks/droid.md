# Android-lite: OpenTracks

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 5 dex files -> 14829 classes
ctorfix: 83 interface-method calls fixed in 43 classes
ctorfix: static initialiser taken out of 6 annotation types (0 reads of their fields redirected)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1236 shared return tails copied onto their paths in 1166 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 425 with too small a max stack, 472 new arrays given a slot of their own
ctorfix: 6 constructors put back in 6 classes
app classes: 14820 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 52 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 98.7% (88606 of 89759 framework uses), 221 missing classes, 198 missing members
type limit: already in MobiVM's compiler
sootcheck: 15464 classes, 117607 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (86)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.bluetooth.BluetoothGattCharacteristic (33)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.bluetooth.BluetoothGatt (17)
- android.print.PrintAttributes$Builder (17)
- android.bluetooth.BluetoothDevice (16)
- android.media.RoutingSessionInfo$Builder (16)
- android.location.GnssStatus (15)
- android.media.MediaRoute2Info$Builder (15)
- android.os.TransactionTooLargeException (14)
- android.media.RemoteControlClient (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.health.connect.datatypes.ExerciseSessionRecord (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
verify: 0 of 117607 app methods have code the JVM cannot map
autostub: 262 classes generated (248 overrides inherited from the runtime), 195 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'OpenTracks is a sport' -> nothing changed
- tap 'tracking application that' -> nothing changed
- tap 'completely respects your' -> nothing changed
- tap 'application that completely' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 14 views measured
- one-view relayout: 0.14 ms, 12 views measured

## Speed on the bench (taps)
- tap response: median 0.0 ms, worst 0.5 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.dennisguse.opentracks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Startup: de.dennisguse.opentracks; BuildType: release; VersionName: v4.29.1irreproducible/v4.29.1 VersionCode: 6792
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.dennisguse.opentracks
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
