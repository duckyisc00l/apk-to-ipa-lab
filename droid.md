# Android-lite: LifeLeak

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 17 classes
ctorfix: 3 shared return tails copied onto their paths in 1 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 33 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 17 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (285 of 285 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 454 classes, 2329 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2329 app methods have code the JVM cannot map
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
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
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.07 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.lifecheck density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/lifecheck: life: created
I/lifecheck: launch 1; saved data first launch (settings 0, file 0, database 0, external file 0, colour null)
I/lifecheck: life: started
I/lifecheck: life: resumed
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 9c4b54981066ec1f81ce7efc953ae7da361e751c, sha256 b47118c57856266f47b551d6e367b63dbf75641bce9453788b9d6b20a86d6f58
signer Owner: CN=Lab
signer SHA1: BD:32:78:EE:01:A1:57:C5:B6:77:0D:77:BF:25:D0:03:F7:37:8B:93
signer SHA256: DF:AA:40:A0:A2:A8:F0:5F:52:1C:34:80:04:61:ED:79:3E:9B:C5:BF:E0:AA:6E:23:C7:35:46:0E:31:1E:76:30
java library: 3 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Life Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 2690 methods, under 60000: every class is kept
case fix: no class names that differ only in case
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 3151 (no earlier build here)
Simulator build: exit 0 in 130 s
