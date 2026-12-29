# Android-lite: fKakuroPre

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 224K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 614 classes
ctorfix: 95 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 106 shared return tails copied onto their paths in 54 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 67 with too small a max stack, 56 new arrays given a slot of their own
ctorfix: 97 constructors put back in 94 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 632 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 48
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 44 files from the APK added to app.jar
coverage: 98.0% (3481 of 3553 framework uses), 16 missing classes, 24 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1069 classes, 4733 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (7)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.view.textservice.TextServicesManager (3)
- android.app.Presentation (2)
- android.hardware.SyncFence (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)
- android.view.RoundedCorner (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (4)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.app.ActivityOptions.setAllowPassThroughOnTouchOutside(Z)V (1)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 4733 app methods have code the JVM cannot map
lx: translated and assembled on Linux (33M for both iPhone and Simulator)
autostub: 19 classes generated (17 overrides inherited from the runtime), 27 members added, 0 filled in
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
- droid-crash: start com.sidhant.kakuro.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headle

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.sidhant.kakuro density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at t7.a(Unknown Source)
	at g7.<init>(Unknown Source)
	at t6.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:247)
	at lab.droid.Droid.guard(Droid.java:402)
	at lab.droid.Droid.create(Droid.java:231)
	at lab.droid.Droid$10.run(Droid.java:225)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/jdk.internal.loader.NativeLibraries.load(Native Method)
	at java.base/jdk.internal.loader.NativeLibraries$NativeLibraryImpl.open(NativeLibraries.java:388)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:232)
	at java.base/jdk.internal.loader.NativeLibraries.loadLibrary(NativeLibraries.java:174)
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2394)
	at java.base/java.lang.Runtime.load0(Runtime.java:755)
	at java.base/java.lang.System.load(System.java:1970)
	at lab.natives.Natives.load(Natives.java:39)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at r7.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.sidhant.kakuro.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at t7.a(Unknown Source)
	at g7.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.sidhant.kakuro.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless (3)
native code folders in the APK: arm64-v8a (3 files)
download sha1 f64ce12405ca6f7224c920fc9e957b34b911b664, sha256 9a7e54fc3fcb83d120b1edb374cfc019815a8f80f711c11299b8f7452962a365
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: F9:34:E4:45:82:21:F5:E0:AE:25:2A:C4:FB:20:3A:E2:27:BE:52:7F
signer SHA256: 05:3E:81:B0:61:A2:64:69:1D:70:B8:4E:3A:42:CE:D7:A9:9C:9E:80:20:E9:EB:A9:7E:C3:1B:E5:FB:84:68:0E
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 19 classes generated (17 overrides inherited from the runtime), 27 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Kakuro 1.0.0 (12), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 5289 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: OpenGL ES through Metal (ANGLE) linked in
lx: translated app dartjni flutter for MobiVM (4 archives per target)
    libapp.so: code 4017 KB, data 0 KB, 0 pointers, 3 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart one-image snapshot: distance to its BSS (header word at 0x180050, BSS at 0x3f0060, found from the writable segment) re-aimed at the moved data
    libdartjni.so: code 123 KB, data 22 KB, 331 pointers, 313 exports, ADRP re-aimed 786, canary loads 0, thread pointer stubs 50, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
    libflutter.so: code 11103 KB, data 494 KB, 33291 pointers, 70 exports, ADRP re-aimed 15250, canary loads 0, thread pointer stubs 1070, unwind table fixes 0
      note: lookup tables of distances into the writable data (switches that pick a pointer): 3 re-aimed
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 477 bound (349 shim), 0 missing
    lx: arm64: OpenGL ES through Metal (ANGLE chromium/8118.1)
    lx: arm64-simulator: OpenGL ES through Metal (ANGLE lab build: chromium/8118.1 + lab sim.patch d39da9a, ANGLE's shaders compiled ahead (356 KB))
licences: notices for 3 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2816 (no earlier build here)
Simulator build: exit 0 in 178 s
OpenGL ES through Metal: libLabGL.dylib (6468 KB) in fKakuroPre.app
classes unchanged since the last arm64 build: 0 of 2816 (no earlier build here)
