# Android-lite: openScale

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: 3 dex files -> 37794 classes
ctorfix: 797 interface-method calls fixed in 419 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 44 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2070 shared return tails copied onto their paths in 1855 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 485 with too small a max stack, 2051 new arrays given a slot of their own
ctorfix: 45 constructors put back in 45 classes
app classes: 37792 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 34 missing methods rewritten, 2 without helper, 11 classes absent from the rt
java resources: 200 files from the APK added to app.jar
coverage: 96.3% (15621 of 16216 framework uses), 84 missing classes, 102 missing members
type limit: already in MobiVM's compiler
sootcheck: 38436 classes, 133198 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (49)
- android.bluetooth.BluetoothDevice (38)
- android.bluetooth.le.ScanResult (31)
- android.bluetooth.BluetoothGattDescriptor (25)
- android.bluetooth.le.ScanRecord (22)
- android.view.WindowInsetsAnimationController (17)
- android.bluetooth.BluetoothGatt (16)
- android.view.textclassifier.TextClassification (15)
- android.icu.text.DateFormat$HourCycle (13)
- android.app.Notification$ProgressStyle (11)
- android.widget.Magnifier (10)
- android.bluetooth.BluetoothGattServer (9)
- android.bluetooth.BluetoothGattService (9)
- android.view.FrameMetrics (9)
- android.bluetooth.le.ScanSettings$Builder (8)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppComponentFactory (6)
- android.app.RemoteAction (6)
- android.bluetooth.le.ScanFilter$Builder (6)
- android.bluetooth.BluetoothGattCallback (5)
- android.bluetooth.BluetoothSocket (5)
verify: 0 of 133198 app methods have code the JVM cannot map
lx: translated and assembled on Linux (496K for both iPhone and Simulator)
autostub: 114 classes generated (108 overrides inherited from the runtime), 104 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()

## Exploring (taps on the app's screens)
- tap 'No User Active' -> nothing changed
- tap 'Please create a new user or se' -> nothing changed
- tap 'existing one to see and manage' -> nothing changed
- tap 'measurements.' -> nothing changed
- tap 'Add User' -> the screen changed
- tap 'Overview' -> the screen changed
- tap 'Name' -> the screen changed; keyboard came up, typed text showed
- tap 'Height' -> the screen changed; keyboard came up, typed text showed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.07 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 18.5 ms, worst 150.0 ms over 8 taps
- frame rate after taps: 59.5 fps (6 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/OpenScaleApp: LogManager initialized. File logging enabled: false
E/LogManager_NotInit: LogManager not initialized! Attempted to log: [OpenScaleApp] Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: First app start detected. Inserting default measurement types...
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
I/DatabaseRepository: Found 33 new measurement types to insert.
D/UserSettingsRepository: Setting first app start completed to: false
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/UserSettingsRepository: Setting current user ID to: null
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/BluetoothFacade: User context updated -> none
droid: 1 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID 90fc5154-c00f-4925-9cd2-e7c0f4ce54f6 (androidx.glance.session.SessionWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 90fc5154-c00f-4925-9cd2-e7c0f4ce54f6
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=90fc5154-c00f-4925-9cd2-e7c0f4ce54f6, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e6bf30ee-9dec-4d56-acad-9495c9167608 (androidx.glance.session.SessionWorker), Job ID 1

## Not covered yet: Android parts the app called while running (calls)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
