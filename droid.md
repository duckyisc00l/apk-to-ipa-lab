# Android-lite: fExHale

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 688K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1520 classes
ctorfix: 271 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 681 shared return tails copied onto their paths in 316 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 71 new arrays given a slot of their own
ctorfix: 271 constructors put back in 249 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1578 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 42
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 81 files from the APK added to app.jar
coverage: 99.4% (14971 of 15063 framework uses), 18 missing classes, 48 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2222 classes, 12042 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.database.AbstractWindowedCursor (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.ApplicationExitInfo (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.hardware.HardwareBuffer (1)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 12042 app methods have code the JVM cannot map
lx: translated and assembled on Linux (35M for both iPhone and Simulator)
autostub: 20 classes generated (29 overrides inherited from the runtime), 50 members added, 0 filled in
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
- droid-crash: start net.retiolus.exhale.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headl

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.retiolus.exhale density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at Q0.f.a(Unknown Source)
	at N0.h.<init>(Unknown Source)
	at M0.d.onCreate(Unknown Source)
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
	at I0.c.c(Unknown Source)
	at I0.c.b(Unknown Source)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at Q0.c.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start net.retiolus.exhale.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start net.retiolus.exhale.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headles (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 de79fe9f79d90a9016c7c08805a7740beebd1a74, sha256 a8e140e9001e30634e9d9ffe4e8c7686cd2fbc9fdbf95a546b370f16b8a7016a
signer Owner: CN=retiolus, OU=Unknown, O=Unknown, L=Unknown, ST=Unknown, C=Unknown
signer SHA1: A5:B9:37:AE:BA:E3:77:C5:F5:D3:64:EC:B3:B7:36:34:20:77:02:C0
signer SHA256: 65:68:8B:1E:CF:75:F1:1E:E1:3A:4A:F8:16:F3:9F:2D:09:7F:07:4B:BA:08:7E:C5:EE:58:AB:47:7E:C6:EA:BD
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 20 classes generated (29 overrides inherited from the runtime), 50 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: exhale 0.3.1 (15003), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: widgets
reach: 13024 methods, under 60000: every class is kept
case fix: 383 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 6154 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x260050, BSS at 0x610060, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x276b90, BSS at 0x610070, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 10205 KB, data 540 KB, 39625 pointers, 49 exports, ADRP re-aimed 14948, canary loads 0, thread pointer stubs 1058, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 462 bound (335 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2650 of 2718
Simulator build: exit 0 in 66 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 2650 of 2718
