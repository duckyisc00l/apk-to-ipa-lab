# Android-lite: SuperTuxKart

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 5118 files in the APK, 0 under names that start with a dot
own APK kept for native code: 116M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 246 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 31 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 246 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 59
compat: 2 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 95.4% (1532 of 1606 framework uses), 7 missing classes, 12 missing members
sootcheck: 683 classes, 3656 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothGatt (19)
- android.bluetooth.BluetoothGattCharacteristic (14)
- android.view.InputDevice$MotionRange (10)
- android.bluetooth.BluetoothDevice (7)
- android.bluetooth.BluetoothGattService (5)
- android.bluetooth.BluetoothGattDescriptor (4)
- android.bluetooth.BluetoothGattCallback (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.requestPointerCapture()V (2)
- android.widget.EditText.clearComposingText()V (2)
- android.bluetooth.BluetoothAdapter.getBondedDevices()Ljava/util/Set; (1)
- android.bluetooth.BluetoothManager.getConnectionState(Landroid/bluetooth/BluetoothDevice;I)I (1)
- android.view.InputDevice.getDescriptor()Ljava/lang/String; (1)
- android.view.InputDevice.getId()I (1)
- android.view.InputDevice.getMotionRanges()Ljava/util/List; (1)
- android.view.InputDevice.getProductId()I (1)
- android.view.InputDevice.getVendorId()I (1)
- android.view.InputDevice.getVibrator()Landroid/os/Vibrator; (1)
- android.view.InputDevice.hasKeys([I)[Z (1)
- android.view.View.releasePointerCapture()V (1)

verify: 0 of 3656 app methods have code the JVM cannot map
autostub: 8 classes generated (3 overrides inherited from the runtime), 12 members added, 0 filled in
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
- full relayout: 0.1 ms, 15 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.supertuxkart.stk density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/SDL: Device: iphone
V/SDL: Model: iPhone
V/SDL: onCreate()
V/SDL: onStart()
V/SDL: onResume()
V/SDL: onWindowFocusChanged(): true
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (2 files),armeabi-v7a (2 files),x86 (2 files),x86_64 (2 files)
autostub: 8 classes generated (3 overrides inherited from the runtime), 12 members added, 0 filled in
app: SuperTuxKart 1.4 (312), orientation landscape
icon: lab-appicon.png, with an asset catalog
reach: 4120 methods, under 60000: every class is kept
lx: translated main SDL2 for MobiVM (3 archives per target)
    libSDL2.so: code 1553 KB, data 75 KB, 5601 pointers, 2545 exports, ADRP re-aimed 6094, canary loads 0, thread pointer stubs 400, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
    libmain.so: code 26061 KB, data 2369 KB, 98364 pointers, 41855 exports, ADRP re-aimed 78846, canary loads 0, thread pointer stubs 5072, unwind table fixes 99
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 455 bound (275 shim), 1 missing: gethostbyaddr
Simulator build: exit 0 in 145 s
iPhone build: exit 0 in 133 s
total 557064
drwxr-xr-x   5 runner  staff        160 Dec 16 05:45 .
drwxr-xr-x  11 runner  staff        352 Dec 16 05:43 ..
drwxrwxrwx  17 runner  staff        544 Dec 16 05:44 SuperTuxKart.app
drwxrwxrwx   3 runner  staff         96 Dec 16 05:44 SuperTuxKart.app.dSYM
-rw-rw-rw-   1 runner  staff  275663433 Dec 16 05:45 SuperTuxKart.ipa
