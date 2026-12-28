# Android-lite: fDrausible

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 608K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1482 classes
ctorfix: 308 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 949 shared return tails copied onto their paths in 403 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 104 new arrays given a slot of their own
ctorfix: 308 constructors put back in 288 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1543 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 42
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 71 files from the APK added to app.jar
coverage: 99.3% (14264 of 14361 framework uses), 21 missing classes, 36 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1980 classes, 9672 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)


## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 9672 app methods have code the JVM cannot map
lx: translated and assembled on Linux (37M for both iPhone and Simulator)
autostub: 25 classes generated (16 overrides inherited from the runtime), 38 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start io.github.cheesymoon.drausible.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-la

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.cheesymoon.drausible density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at D0.f.a(Unknown Source)
	at A0.g.<init>(Unknown Source)
	at z0.d.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/jdk.internal.loader.NativeLibraries.load(Native Method)
	at java.base/jdk.internal.loader.NativeLibraries$NativeLibraryImpl.open(NativeLibraries.java:388)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:232)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:174)
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2394)
	at java.base/java.lang.Runtime.load0(Runtime.java:755)
	at java.base/java.lang.System.load(System.java:1970)
	at lab.natives.Natives.load(Natives.java:36)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at D0.d.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start io.github.cheesymoon.drausible.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at D0.f.a(Unknown Source)
	at A0.g.<init>(Unknown Source)
	at z0.d.onCreate(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start io.github.cheesymoon.drausible.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/ (3)
native code folders in the APK: arm64-v8a (3 files)
download sha1 a4166886bbf058335d427fe70c11c142fac50cdb, sha256 52b35df3e579d7ce00235c70c6d866755ba2a5d90ef2ec4e3f8c360db67b8f80
signer Owner: CN=cheesymoon, O=Drausible, C=DE
signer SHA1: F6:E5:6C:A7:2A:43:5E:83:A1:48:CF:FF:CB:4F:4E:5C:D4:42:9C:1C
signer SHA256: 33:19:22:EE:CC:7C:66:67:9C:2D:8B:C2:37:82:2B:2B:2A:53:1D:4B:D2:9E:3F:DF:F7:08:3D:34:F4:CF:32:65
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 25 classes generated (16 overrides inherited from the runtime), 38 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Drausible 1.5.0 (105003), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 10453 methods, under 60000: every class is kept
case fix: 359 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app datastore_shared_counter flutter for MobiVM (4 archives per target)
    libapp.so: code 6664 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x270050, BSS at 0x690060, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x2868d0, BSS at 0x690070, found from the writable segment) re-aimed at the moved data
    libdatastore_shared_counter.so: code 4 KB, data 17 KB, 18 pointers, 9 exports, ADRP re-aimed 20, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libflutter.so: code 10659 KB, data 552 KB, 40209 pointers, 50 exports, ADRP re-aimed 15329, canary loads 0, thread pointer stubs 1093, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 470 bound (340 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2651 of 2723
Simulator build: exit 0 in 63 s
classes unchanged since the last arm64 build: 2651 of 2723
