# Android-lite: DoodleEscape

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 110 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 154 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 7 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 154 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 53
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 99.6% (1689 of 1696 framework uses), 1 missing classes, 5 missing members
sootcheck: 591 classes, 2968 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.stopBluetoothSco()V (2)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.view.Display.getAppVsyncOffsetNanos()J (1)
- android.view.Display.getPresentationDeadlineNanos()J (1)
- android.widget.TextView.onSelectionChanged(II)V (1)

## Missing uses by package
- android.media: 3
- android.view: 3
- android.widget: 1
verify: 0 of 2968 app methods have code the JVM cannot map
autostub: 2 classes generated (0 overrides inherited from the runtime), 5 members added, 0 filled in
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
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.QuasiFungi.Doodlescape density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: armeabi-v7a (6 files)
download sha1 8776d2e8bbc223e56932382231b123c1fb999470, sha256 18059f6bcb389bf406f80a28df72246908b3449bcf3e618c28eaf0c1baa6f488
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: BC:94:5A:A9:DE:56:B8:A4:45:3C:18:46:F8:79:F4:8C:1A:82:7F:8E
signer SHA256: 74:8C:D1:4B:3A:CD:B7:4B:6C:3E:B9:4B:DC:7F:10:A8:33:4D:8C:45:FE:D5:BF:89:F3:14:B2:B0:20:BE:49:5D
no arm64-v8a: this APK's native code is for other processors only, so it can't be translated (look for the APK built for 64-bit ARM)
