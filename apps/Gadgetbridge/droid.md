# Android-lite: Gadgetbridge

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 253 files in the APK, 0 under names that start with a dot
own APK kept for native code: 14M
dex2jar: 4 dex files -> 17410 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4856 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 4866 constructors put back in 4751 classes
app classes: 17712 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 4
compat: 20 missing methods rewritten, 2 without helper, 10 classes absent from the rt
java resources: 180 files from the APK added to app.jar
coverage: 98.4% (104916 of 106642 framework uses), 158 missing classes, 173 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (396)
- android.bluetooth.BluetoothDevice (203)
- android.bluetooth.BluetoothGatt (123)
- android.bluetooth.BluetoothGattService (73)
- android.bluetooth.BluetoothGattDescriptor (39)
- android.transition.Transition (22)
- android.bluetooth.le.ScanSettings$Builder (19)
- android.bluetooth.BluetoothSocket (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.bluetooth.BluetoothGattServer (16)
- android.transition.TransitionSet (16)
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

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 128667 app methods have code the JVM cannot map
autostub: 253 classes generated (285 overrides inherited from the runtime), 172 members added, 0 filled in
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
- one-view relayout: 0.34 ms, 22 views measured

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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for nodomain.freeyourgadget.gadgetbridge
droid: focus com.google.android.material.textfield.MaterialAutoCompleteTextView{4dafba3e id 7f0a00d9}
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
