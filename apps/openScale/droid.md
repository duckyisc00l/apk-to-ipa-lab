# Android-lite: openScale

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 37586 classes
ctorfix: 776 interface-method calls fixed in 410 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 44 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 484 with too small a max stack
ctorfix: 45 constructors put back in 45 classes
app classes: 37585 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 22 missing methods rewritten, 8 without helper, 48 classes absent from the rt
java resources: 200 files from the APK added to app.jar
coverage: 94.3% (15239 of 16165 framework uses), 122 missing classes, 210 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (49)
- android.bluetooth.BluetoothDevice (36)
- android.bluetooth.le.ScanResult (26)
- android.bluetooth.BluetoothGattDescriptor (25)
- android.transition.Transition (20)
- android.bluetooth.le.ScanRecord (17)
- android.transition.TransitionSet (17)
- android.view.WindowInsetsAnimationController (17)
- android.bluetooth.BluetoothGatt (16)
- android.bluetooth.BluetoothAdapter (15)
- android.view.textclassifier.TextClassification (15)
- android.icu.text.DateFormat$HourCycle (13)
- android.provider.DocumentsContract (12)
- android.app.Notification$ProgressStyle (11)
- android.system.Os (10)
- android.widget.Magnifier (10)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (10)
- android.bluetooth.BluetoothGattServer (9)
- android.bluetooth.BluetoothGattService (9)
- android.view.FrameMetrics (9)
- android.bluetooth.le.ScanSettings$Builder (8)
- android.media.ApplicationMediaCapabilities$Builder (7)
autostub: 165 classes generated (157 overrides inherited from the runtime), 212 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.os.ParcelUuid.fromString()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
D/OpenScaleApp: Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: LogManager initialized. File logging enabled: false
I/OpenScaleApp: First app start detected. Inserting default measurement types...
I/DatabaseRepository: Found 32 new measurement types to insert.
D/UserSettingsRepository: Setting current user ID to: null
D/UserSettingsRepository: Setting first app start completed to: false
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.os.ParcelUuid.fromString()
I/BluetoothFacade: User context updated -> none
D/ProfileInstaller: Installing profile for com.health.openscale
```

## Not covered yet: Android parts the app called while running (calls)
- android.os.ParcelUuid.fromString() (2)
