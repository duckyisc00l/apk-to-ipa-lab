# Android-lite: Gadgetbridge

android.jar: /tmp/android-34.jar
assets: 254 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: 4 dex files -> 17593 classes
ctorfix: 161 interface-method calls fixed in 91 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4933 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4576 shared return tails copied onto their paths in 2650 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 882 with too small a max stack, 1877 new arrays given a slot of their own
ctorfix: 4941 constructors put back in 4845 classes
app classes: 17873 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 4
compat: 82 missing methods rewritten, 2 without helper, 10 classes absent from the rt
java resources: 244 files from the APK added to app.jar
coverage: 98.5% (105440 of 107048 framework uses), 131 missing classes, 132 missing members
type limit: already in MobiVM's compiler
sootcheck: 18517 classes, 128471 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (409)
- android.bluetooth.BluetoothDevice (210)
- android.bluetooth.BluetoothGatt (124)
- android.bluetooth.BluetoothGattService (76)
- android.bluetooth.BluetoothGattDescriptor (46)
- android.bluetooth.le.ScanFilter$Builder (20)
- android.bluetooth.le.ScanSettings$Builder (19)
- android.bluetooth.BluetoothSocket (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.bluetooth.BluetoothGattServer (16)
- android.bluetooth.le.ScanResult (16)
- android.service.quicksettings.Tile (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.bluetooth.BluetoothGattCallback (13)
- android.media.MediaDrm (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.bluetooth.BluetoothClass (11)
- android.bluetooth.le.BluetoothLeScanner (10)
- android.bluetooth.le.ScanRecord (10)
- android.service.quicksettings.TileService (10)
- android.companion.AssociationInfo (9)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 128471 app methods have code the JVM cannot map
lx: translated and assembled on Linux (476K for both iPhone and Simulator)
autostub: 213 classes generated (239 overrides inherited from the runtime), 133 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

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
- full relayout: 0.2 ms, 33 views measured
- one-view relayout: 0.22 ms, 22 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 2.7 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start nodomain.freeyourgadget.gadgetbridge density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/greenDAO: Creating tables for schema version 166
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 61c7ba7f-8750-4e3a-8023-a60f0e2b7c48 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 626396ba-4539-49bd-91d4-d0670983c057 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 626396ba-4539-49bd-91d4-d0670983c057
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=626396ba-4539-49bd-91d4-d0670983c057, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 421c997a-72dc-4dc0-9323-d0bf7b56108f (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 421c997a-72dc-4dc0-9323-d0bf7b56108f
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=421c997a-72dc-4dc0-9323-d0bf7b56108f, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 54d47273-ef5a-47f4-90ac-78039fb676e3 (nodomain.freeyourgadget.gadgetbridge.widgets.launcher.LauncherWidgetWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 54d47273-ef5a-47f4-90ac-78039fb676e3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=54d47273-ef5a-47f4-90ac-78039fb676e3, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
