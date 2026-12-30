# Android-lite: LifeCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 17 classes
ctorfix: 3 shared return tails copied onto their paths in 1 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 31 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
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

## Hung: where the main thread was stuck
    droid-watch: step 'wait 240000' running 41 s, heap 28 of 2048 MB; main thread TIMED_WAITING
    	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
    	at app//lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:145)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:128)
    	at app//lab.droid.headless.Main.main(Main.java:78)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 1500` -> ok
- `shot 01-start` -> saved 01-start.png
- `histo 0-start` -> saved histo-0-start.txt, heap 11 MB in use; 409: 1 160 lab.lifecheck.MainActivity; 1249: 1 16 lab.lifecheck.MainActivity$1; 1250: 1 16 lab.lifecheck.MainActivity$2; 1251: 1 16 lab.lifecheck.MainActivity$3; 1252: 1 16 lab.lifecheck.MainActivity$4; 1253: 1 16 lab.lifecheck.MainActivity$5; 
- `tap text:Start churn` -> ok
- `wait 60000` -> ok
- `histo 1-after-1min` -> saved histo-1-after-1min.txt, heap 12 MB in use; 411: 1 160 lab.lifecheck.MainActivity; 1257: 1 16 lab.lifecheck.MainActivity$1; 1258: 1 16 lab.lifecheck.MainActivity$2; 1259: 1 16 lab.lifecheck.MainActivity$3; 1260: 1 16 lab.lifecheck.MainActivity$4; 1261: 1 16 lab.lifecheck.MainActivity$5; 1262: 1 16 lab.lifecheck.MainActivity$7; 
- `wait 240000` -> ok
- `histo 2-after-5min` -> saved histo-2-after-5min.txt, heap 12 MB in use; 411: 1 160 lab.lifecheck.MainActivity; 1257: 1 16 lab.lifecheck.MainActivity$1; 1258: 1 16 lab.lifecheck.MainActivity$2; 1259: 1 16 lab.lifecheck.MainActivity$3; 1260: 1 16 lab.lifecheck.MainActivity$4; 1261: 1 16 lab.lifecheck.MainActivity$5; 1262: 1 16 lab.lifecheck.MainActivity$7; 
- `shot 02-after` -> saved 02-after.png

## Missing Android features hit

## Smoothness
- idle layouts: 2 in 1 s (1221 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.01 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted
I/lifecheck: life: started
I/lifecheck: life: resumed
I/lifecheck: churn 1100 rounds, java heap 15 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 5b0d0a5827af1f580236db31252942d205f005b5, sha256 b389c6857fda678c76d89cf6e0709a54fd909b84c449ff13ef21537cd03099ce
signer Owner: CN=Lab
signer SHA1: 32:65:83:AE:4F:AB:CB:E8:2B:D5:6D:CB:5E:55:46:65:26:F7:1F:5B
signer SHA256: DB:55:FA:F9:F6:AB:4B:0F:60:36:95:27:62:ED:42:27:BA:24:4F:A0:E4:3C:50:44:2A:BB:68:AF:53:76:79:77
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 0 classes generated (0 overrides inherited from the runtime), 0 members added, 0 filled in
app: Life Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 2690 methods, under 60000: every class is kept
case fix: no class names that differ only in case
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 3119 of 3119
Simulator build: exit 0 in 12 s
