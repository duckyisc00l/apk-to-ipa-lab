# Android-lite: FlappyBird

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 131 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 129 classes
ctorfix: 4 shared return tails copied onto their paths in 3 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 8 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 127 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 48
compat: 0 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 99.8% (1507 of 1510 framework uses), 1 missing classes, 2 missing members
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
- one-view relayout: 0.05 ms, 8 views measured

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
missing parts: 0 Android parts called but not translated; 99.8% of Android uses covered
java library: 7 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 2 classes generated (0 overrides inherited from the runtime), 2 members added, 0 filled in
app: Flappy Bird 1.0 (1), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 3351 methods, under 60000: every class is kept
case fix: no class names that differ only in case
angle: lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (388 KB) for the iPhone (6416 KB), lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB) for the Simulator
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated for MobiVM (1 archives per target)
a32: 32-bit MonoPosixHelper _burst_generated main mono-native monobdwgc-2.0 unity recompiled for MobiVM (7 archives per target)
    a32: 6133106 instructions, 62 not translated, 537 imports (report: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.report.txt)
    not translated, by instruction: ldcl 16, stcl 16, ldc2 7, stc2 5, cdp2 3, eorseq 2, ldrsbteq 2, andseq 2, ldc2l 2, fldmiax 1, fstmiax 1, eoreq 1, usada8 1, ldcne 1, mcr2 1, stc2l 1
    a32java: 1 Java_* functions for the Java side, 2 without a descriptor in the jar (left out)
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 3153 (no earlier build here)
Simulator build: exit 0 in 126 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in FlappyBird.app
