# Android-lite: AnarchRE

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
own APK kept for native code: 44K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 53 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 53 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 66
compat: 2 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 93.2% (1256 of 1347 framework uses), 13 missing classes, 14 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGatt (19)
- android.bluetooth.BluetoothGattCharacteristic (14)
- android.view.InputDevice$MotionRange (11)
- android.bluetooth.BluetoothDevice (7)
- android.bluetooth.BluetoothGattService (5)
- android.view.inputmethod.BaseInputConnection (5)
- android.bluetooth.BluetoothGattDescriptor (4)
- android.hardware.lights.LightState$Builder (3)
- android.hardware.lights.LightsRequest$Builder (3)
- android.hardware.lights.LightsManager (2)
- android.hardware.lights.LightsManager$LightsSession (2)
- android.bluetooth.BluetoothGattCallback (1)
- android.hardware.lights.Light (1)

## Missing methods and fields in classes the runtime has (uses)
- android.bluetooth.BluetoothAdapter.getBondedDevices()Ljava/util/Set; (1)
- android.bluetooth.BluetoothManager.getConnectionState(Landroid/bluetooth/BluetoothDevice;I)I (1)
- android.view.InputDevice.getDescriptor()Ljava/lang/String; (1)
- android.view.InputDevice.getId()I (1)
- android.view.InputDevice.getLightsManager()Landroid/hardware/lights/LightsManager; (1)
- android.view.InputDevice.getMotionRanges()Ljava/util/List; (1)
- android.view.InputDevice.getProductId()I (1)
verify: 0 of 2675 app methods have code the JVM cannot map
autostub: 16 classes generated (7 overrides inherited from the runtime), 14 members added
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.serwin.AnarchRE density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/SDL: Manufacturer: Apple
V/SDL: Device: iphone
V/SDL: Model: iPhone
V/SDL: onCreate()
V/SDL: onStart()
V/SDL: onResume()
V/SDL: onWindowFocusChanged(): true
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
