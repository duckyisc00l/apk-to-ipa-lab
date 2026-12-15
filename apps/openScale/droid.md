# Android-lite: openScale

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.3M
dex2jar: 3 dex files -> 37586 classes
ctorfix: 776 interface-method calls fixed in 410 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 44 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 484 with too small a max stack
ctorfix: 45 constructors put back in 45 classes
app classes: 37584 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 10
compat: 31 missing methods rewritten, 2 without helper, 11 classes absent from the rt
java resources: 200 files from the APK added to app.jar
coverage: 95.7% (15466 of 16159 framework uses), 93 missing classes, 134 missing members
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
- android.view.textclassifier.TextClassification (15)
- android.icu.text.DateFormat$HourCycle (13)
- android.app.Notification$ProgressStyle (11)
- android.widget.Magnifier (10)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (10)
- android.bluetooth.BluetoothGattServer (9)
- android.bluetooth.BluetoothGattService (9)
- android.view.FrameMetrics (9)
- android.bluetooth.le.ScanSettings$Builder (8)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppComponentFactory (6)
- android.app.RemoteAction (6)
verify: 0 of 131679 app methods have code the JVM cannot map
autostub: 130 classes generated (127 overrides inherited from the runtime), 136 members added, 0 filled in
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

## Exploring (taps on the app's screens)
- tap 'No User Active' -> nothing changed
- tap 'Please create a new user or se' -> nothing changed
- tap 'existing one to see and manage' -> nothing changed
- tap 'measurements.' -> nothing changed
- tap 'Add User' -> the screen changed
- tap 'Name' -> the screen changed; keyboard came up, typed text showed
- tap 'Height' -> the screen changed; keyboard came up, typed text didn't show
- tap 'CM' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.health.openscale density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/OpenScaleApp: Checking for first app start. isFirstAppStart: true
I/OpenScaleApp: First app start detected. Inserting default measurement types...
I/openScaleLog: LogManager initialized. Logging to file: disabled.
I/DatabaseProvider: DatabaseProvider initialized with file logging = false
W/openScaleLog: LogManager already initialized. Ignoring subsequent init call.
I/OpenScaleApp: LogManager initialized. File logging enabled: false
I/DatabaseRepository: Found 32 new measurement types to insert.
D/UserSettingsRepository: Setting first app start completed to: false
D/UserSettingsRepository: Setting current user ID to: null
I/OpenScaleApp: Default measurement types inserted and first start marked as completed.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/BluetoothFacade: User context updated -> none
D/ProfileInstaller: Installing profile for com.health.openscale
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x28001, action 0)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x2002, action 6)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
