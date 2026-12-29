# Android-lite: FlappyBirdApple

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 131 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 129 classes
ctorfix: 4 shared return tails copied onto their paths in 3 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 127 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.8% (1507 of 1510 framework uses), 1 missing classes, 2 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 564 classes, 2918 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.PixelCopy (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.AudioManager.startBluetoothSco()V (1)
- android.media.AudioManager.stopBluetoothSco()V (1)

## Missing uses by package
- android.media: 2
- android.view: 1
verify: 0 of 2918 app methods have code the JVM cannot map
a32: 32-bit libraries recompiled and assembled on Linux (248M for both iPhone and Simulator)
a32: 6133106 instructions, 62 not translated, 537 imports (report: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.report.txt)
not translated, by instruction: ldcl 16, stcl 16, ldc2 7, stc2 5, cdp2 3, eorseq 2, ldrsbteq 2, andseq 2, ldc2l 2, fldmiax 1, fstmiax 1, eoreq 1, usada8 1, ldcne 1, mcr2 1, stc2l 1
a32java: 1 Java_* functions for the Java side, 2 without a descriptor in the jar (left out)
autostub: 2 classes generated (0 overrides inherited from the runtime), 2 members added, 0 filled in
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
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.DefaultCompany.FlappyBird density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: armeabi-v7a (6 files)
download sha1 07dde73a9fda8eefaf3bb81a484a14fc6ce9149b, sha256 a547e489a92e04125e2d2f5eadba8134f299c901e841175cbb0db6411b758853
signer Owner: C=US, O=Android, CN=Android Debug
signer SHA1: 72:D6:5E:44:AF:9E:9B:4D:D4:CD:F7:60:E0:5D:2D:68:B3:61:DA:D1
signer SHA256: 21:D7:10:38:86:86:3D:E9:8A:F4:C5:F1:1E:74:9E:0C:F7:BC:09:CA:9A:11:E7:1C:B9:0A:90:1D:A1:2E:F1:91
no arm64-v8a: this APK's native code is 32-bit ARM, recompiled to 64-bit by ci/natives/a32
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 2 classes generated (0 overrides inherited from the runtime), 2 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Flappy Bird 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3351 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translated for MobiVM (1 archives per target)
a32: 32-bit MonoPosixHelper _burst_generated main mono-native monobdwgc-2.0 unity recompiled for MobiVM (7 archives per target)
    a32: 6133106 instructions, 62 not translated, 537 imports (report: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.report.txt)
    not translated, by instruction: ldcl 16, stcl 16, ldc2 7, stc2 5, cdp2 3, eorseq 2, ldrsbteq 2, andseq 2, ldc2l 2, fldmiax 1, fstmiax 1, eoreq 1, usada8 1, ldcne 1, mcr2 1, stc2l 1
    a32java: 1 Java_* functions for the Java side, 2 without a descriptor in the jar (left out)
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2714 of 2714
Simulator build: exit 0 in 14 s
classes unchanged since the last arm64 build: 2714 of 2714
