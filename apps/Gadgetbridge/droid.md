# Android-lite: Gadgetbridge

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 4 dex files -> 17410 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 4856 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 4866 constructors put back in 4751 classes
app classes: 17712 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 4
compat: 11 missing methods rewritten, 8 without helper, 21 classes absent from the rt
java resources: 180 files from the APK added to app.jar
coverage: 97.1% (103617 of 106718 framework uses), 244 missing classes, 350 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGattCharacteristic (396)
- android.bluetooth.BluetoothDevice (203)
- android.widget.NumberPicker (148)
- android.bluetooth.BluetoothGatt (123)
- android.hardware.camera2.CameraCharacteristics (87)
- android.hardware.camera2.CaptureResult (86)
- android.bluetooth.BluetoothAdapter (83)
- android.bluetooth.BluetoothGattService (73)
- android.os.ParcelUuid (45)
- android.graphics.SurfaceTexture (41)
- android.bluetooth.BluetoothGattDescriptor (39)
- android.hardware.camera2.CaptureRequest (38)
- android.app.SearchableInfo (31)
- android.hardware.camera2.CameraAccessException (25)
- android.hardware.camera2.CameraDevice (23)
- android.transition.Transition (22)
- android.bluetooth.le.ScanSettings$Builder (19)
- android.system.Os (18)
- android.bluetooth.BluetoothSocket (17)
- android.hardware.camera2.CameraManager (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 364 classes generated (389 overrides inherited from the runtime), 318 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service companiondevice

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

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
droid-missing: system service companiondevice
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start nodomain.freeyourgadget.gadgetbridge.activities.ControlCenterv2: android.view.InflateException: Error inflating class com.google.android.material.bottomnavigation.BottomNavigationView: android.content.res.Resources$NotFoundException: Resource ID #0x0
	at android.view.LayoutInflater.createView(LayoutInflater.java:262)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:221)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:68)
	at androidx.appcompat.app.AppCompatDelegateImpl.setContentView(Unknown Source)
	at androidx.appcompat.app.AppCompatActivity.setContentView(Unknown Source)
	at nodomain.freeyourgadget.gadgetbridge.activities.ControlCenterv2.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: android.content.res.Resources$NotFoundException: Resource ID #0x0
	at android.content.res.Resources.name(Resources.java:34)
	at android.content.res.Resources.getValue(Resources.java:94)
	at androidx.tracing.TraceApi29Impl.getColorStateList(Unknown Source)
	at com.google.android.material.navigation.NavigationBarMenuView.createDefaultColorStateList$1(Unknown Source)
	at com.google.android.material.navigation.NavigationBarMenuView.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service companiondevice (2)

## Errors the runtime caught (the app kept going)
- start nodomain.freeyourgadget.gadgetbridge.activities.ControlCenterv2: android.view.InflateException: Error inflating class com.google.android.material.bottomnavigation.BottomNavigationView: android.c (2)
