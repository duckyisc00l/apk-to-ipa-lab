# Android-lite: LifeCheck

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

## Hung: where the main thread was stuck
    droid-watch: step 'wait 240000' running 41 s, heap 17 of 2048 MB; main thread TIMED_WAITING
    	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
    	at app//lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:144)
    	at app//lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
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
- one-view relayout: 0.02 ms, 7 views measured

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
I/lifecheck: churn 1100 rounds, java heap 29 MB
I/lifecheck: life: paused
I/lifecheck: life: state saved
I/lifecheck: life: stopped
I/lifecheck: life: restarted

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 d70a5a36b7015025391263682a392a36fa973983, sha256 77c4791f0d0f2fbb8b0b4d9e3b24fbd248fdf4d288d8a9db7b9fd3ef4bf521e1
signer Owner: CN=Lab
signer SHA1: E6:01:AF:53:92:57:A6:AB:20:AD:BA:91:A2:B4:B1:0D:1D:82:7C:0E
signer SHA256: F2:65:3E:3D:17:03:C0:6C:2D:C7:3B:B3:32:A3:51:FD:D6:BE:1B:3F:CE:D6:68:1D:01:18:1C:A6:DF:40:ED:33
