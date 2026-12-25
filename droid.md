# Android-lite: ColorBlockJam

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 17 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 174 classes
ctorfix: 10 shared return tails copied onto their paths in 6 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 7 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 173 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 50
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.8% (1757 of 1761 framework uses), 1 missing classes, 3 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 610 classes, 3003 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.widget.EditText.onSelectionChanged(II)V (1)

## Missing uses by package
- android.media: 2
- android.view: 1
- android.widget: 1
verify: 0 of 3003 app methods have code the JVM cannot map
lx: translated and assembled on Linux (247M for both iPhone and Simulator)
autostub: 2 classes generated (0 overrides inherited from the runtime), 4 members added, 0 filled in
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
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.furkantokkan.colorblockjamcase2026 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (4 files)
download sha1 c4f9f0a4bd7c18f93d9ad9a947fa2830c14764ee, sha256 db9d2c90561b81d023c6442ba0217b33e8dedbdaba8b90605a7def676d972bfe
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: C9:79:BE:1F:4B:22:73:7F:AB:D4:A0:B2:77:83:66:0A:76:C4:DA:C2
signer SHA256: 49:F2:1E:37:2A:F2:94:20:20:A0:71:1B:EE:44:C8:9D:EF:50:42:F1:9E:18:EF:ED:4B:6C:13:7E:F0:28:2A:7F
