# Android-lite: RommeCup

android.jar: /tmp/android-34.jar
assets: 21 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 226 classes
ctorfix: 5 shared return tails copied onto their paths in 4 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 18 with too small a max stack, 9 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 226 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 78
compat: 5 missing methods rewritten, 7 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 96.9% (1641 of 1693 framework uses), 5 missing classes, 14 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.ApplicationExitInfo (15)
- android.bluetooth.BluetoothDevice (8)
- android.bluetooth.BluetoothSocket (7)
- android.bluetooth.BluetoothServerSocket (2)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.bluetooth.BluetoothAdapter.cancelDiscovery()Z (2)
- android.bluetooth.BluetoothAdapter.isDiscovering()Z (2)
- android.media.AudioManager.startBluetoothSco()V (2)
- android.media.AudioManager.stopBluetoothSco()V (2)
- android.widget.EditText.onSelectionChanged(II)V (2)
- android.bluetooth.BluetoothAdapter.getBondedDevices()Ljava/util/Set; (1)
- android.bluetooth.BluetoothAdapter.getName()Ljava/lang/String; (1)
- android.bluetooth.BluetoothAdapter.getRemoteDevice(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice; (1)
- android.bluetooth.BluetoothAdapter.isEnabled()Z (1)
- android.bluetooth.BluetoothAdapter.listenUsingInsecureRfcommWithServiceRecord(Ljava/lang/String;Ljava/util/UUID;)Landroid/bluetooth/BluetoothServerSocket; (1)
- android.bluetooth.BluetoothAdapter.startDiscovery()Z (1)
- android.view.View.releasePointerCapture()V (1)
- android.view.View.requestPointerCapture()V (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)

verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 3236 app methods have code the JVM cannot map
autostub: 6 classes generated (9 overrides inherited from the runtime), 14 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 45 in g 2289x1170, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.domezos.rommecupvariety density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: full screen on
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
