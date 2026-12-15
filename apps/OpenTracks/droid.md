# Android-lite: OpenTracks

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 5 dex files -> 14393 classes
ctorfix: 78 interface-method calls fixed in 42 classes
ctorfix: static initialiser taken out of 6 annotation types (0 reads of their fields redirected)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 427 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 14388 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 51 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 88 files from the APK added to app.jar
coverage: 98.2% (88280 of 89881 framework uses), 307 missing classes, 242 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.health.connect.datatypes.NutritionRecord (87)
- android.health.connect.datatypes.NutritionRecord$Builder (45)
- android.transition.Transition (42)
- android.bluetooth.BluetoothGattCharacteristic (33)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.bluetooth.BluetoothGatt (17)
- android.health.connect.HealthConnectManager (17)
- android.print.PrintAttributes$Builder (17)
- android.bluetooth.BluetoothDevice (16)
- android.media.RoutingSessionInfo$Builder (16)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.media.MediaRoute2Info$Builder (15)
- android.os.TransactionTooLargeException (14)
- android.view.ContentInfo$Builder (14)
- android.media.MediaRoute2Info (13)
- android.media.MediaRouter2 (13)
- android.media.MediaRouter2$RoutingController (13)
- android.media.RemoteControlClient (12)
- android.print.PrintAttributes (12)
verify: 0 of 115065 app methods have code the JVM cannot map
autostub: 372 classes generated (396 overrides inherited from the runtime), 239 members added, 0 filled in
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
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.12 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.dennisguse.opentracks density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Startup: de.dennisguse.opentracks; BuildType: release; VersionName: v4.29.0irreproducible/v4.29.0 VersionCode: 6766
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.dennisguse.opentracks
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
