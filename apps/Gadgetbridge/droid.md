# Android-lite: Gadgetbridge

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 253 files in the APK, 0 under names that start with a dot
own APK kept for native code: 14M
dex2jar: 4 dex files -> 17410 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4856 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4978 shared return tails copied onto their paths in 2679 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 2116 new arrays given a slot of their own
ctorfix: 4866 constructors put back in 4751 classes
app classes: 17712 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 4
compat: 20 missing methods rewritten, 2 without helper, 10 classes absent from the rt
java resources: 180 files from the APK added to app.jar
coverage: 98.4% (104983 of 106642 framework uses), 148 missing classes, 167 missing members
type limit: already in MobiVM's compiler
sootcheck: 18356 classes, 128667 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (396)
- android.bluetooth.BluetoothDevice (203)
- android.bluetooth.BluetoothGatt (123)
- android.bluetooth.BluetoothGattService (73)
- android.bluetooth.BluetoothGattDescriptor (39)
- android.bluetooth.le.ScanSettings$Builder (19)
- android.bluetooth.BluetoothSocket (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.bluetooth.BluetoothGattServer (16)
- android.service.quicksettings.Tile (15)
- android.bluetooth.le.ScanFilter$Builder (14)
- android.bluetooth.le.ScanResult (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.bluetooth.BluetoothGattCallback (13)
- android.drm.DrmManagerClient (13)
- android.media.MediaDrm (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.app.Notification$ProgressStyle (11)
- android.bluetooth.BluetoothClass (11)
- android.service.notification.NotificationListenerService (11)
- android.bluetooth.le.BluetoothLeScanner (10)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 128667 app methods have code the JVM cannot map
lx: translated and assembled on Linux (464K for both iPhone and Simulator)
autostub: 241 classes generated (277 overrides inherited from the runtime), 166 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> nothing changed
- tap 'Gadgetbridge' -> nothing changed
- tap 'Show dropdown menu' -> opened a menu or pop-up
- tap 'Break free from the proprietar' -> nothing changed
- tap 'apps and cloud services of' -> nothing changed
- tap 'gadget vendors.' -> nothing changed
- tap 'System' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 33 views measured
- one-view relayout: 0.38 ms, 22 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.4 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start nodomain.freeyourgadget.gadgetbridge density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/greenDAO: Creating tables for schema version 160
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 6ed6f85b-c844-4c32-8b45-fe7974a3deb4Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID b76a493e-f076-4285-a619-9cc28addb7b9Job ID 1
D/WM-GreedyScheduler: Starting work for b76a493e-f076-4285-a619-9cc28addb7b9
D/WM-SystemJobScheduler: Scheduling work ID 1d06f3b5-625c-41b8-9484-00c27ffb9819Job ID 2
D/WM-GreedyScheduler: Starting work for 1d06f3b5-625c-41b8-9484-00c27ffb9819
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b76a493e-f076-4285-a619-9cc28addb7b9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1d06f3b5-625c-41b8-9484-00c27ffb9819, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e11f10ac-d8b4-4837-a53e-b2886edce6daJob ID 3
D/WM-GreedyScheduler: Starting work for e11f10ac-d8b4-4837-a53e-b2886edce6da
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b76a493e-f076-4285-a619-9cc28addb7b9, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1d06f3b5-625c-41b8-9484-00c27ffb9819, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
