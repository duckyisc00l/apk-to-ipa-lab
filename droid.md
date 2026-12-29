# Android-lite: LifeBisect

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 15 classes
ctorfix: 3 shared return tails copied onto their paths in 1 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 20 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 15 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 100.0% (277 of 277 framework uses), 0 missing classes, 0 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 452 classes, 2325 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
verify: 0 of 2325 app methods have code the JVM cannot map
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
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.05 ms, 7 views measured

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
download sha1 43d7977427dc59b522991a69159f625f9ed7d077, sha256 fba4f67ca7c2f827ccd612106900beab7f0368d75cb1e388defe754c5e1b48fa
signer Owner: CN=Lab
signer SHA1: EA:97:0C:88:1B:09:70:61:24:03:B8:B4:69:41:1E:A0:5F:96:BF:45
signer SHA256: 9E:00:1F:EA:AB:86:BC:7F:E3:59:BD:BE:31:2F:5B:2B:57:4F:1C:EB:FC:BD:A7:C7:44:70:6B:7E:5F:BC:75:54
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Life Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 2686 methods, under 60000: every class is kept
case fix: no class names that differ only in case
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 0 of 2755 (no earlier build here)
sim build: MobiVM crashed (exit 134), trying again
Simulator build: exit 0 in 155 s
