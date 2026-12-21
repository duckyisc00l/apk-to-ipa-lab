# Android-lite: LeapOn

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 140 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 130 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 130 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 50
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.7% (1553 of 1558 framework uses), 1 missing classes, 4 missing members
sootcheck: 567 classes, 2931 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)
- android.view.Display.getAppVsyncOffsetNanos()J (1)
- android.view.Display.getPresentationDeadlineNanos()J (1)

## Missing uses by package
- android.view: 3
- android.media: 2
verify: 0 of 2931 app methods have code the JVM cannot map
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
droid: start com.DefaultCompany.LeapOn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: armeabi-v7a (6 files)
download sha1 ac5b733234d46578f8993454a83a6b084a3d9c10, sha256 41621fa239b6d691c4f54d3b495c3c88e2b2fed2693cca81718ea8a7d78a3cf1
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: 07:99:C4:C7:16:0F:02:90:4C:AA:B6:0B:C6:90:AB:EA:3E:2E:86:0D
signer SHA256: AF:FF:C3:85:28:92:64:BA:23:06:40:B9:26:BC:F3:B2:6B:28:5C:62:B5:98:C7:D7:77:84:CB:62:91:5C:18:D2
no arm64-v8a: this APK's native code is for other processors only, so it can't be translated (look for the APK built for 64-bit ARM)
