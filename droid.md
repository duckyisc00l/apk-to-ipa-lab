# Android-lite: fLibreNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 11 files in the APK, 0 under names that start with a dot
own APK kept for native code: 560K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 938 classes
ctorfix: 186 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 553 shared return tails copied onto their paths in 212 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack, 68 new arrays given a slot of their own
ctorfix: 186 constructors put back in 182 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 969 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 42
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 43 files from the APK added to app.jar
coverage: 98.0% (3642 of 3717 framework uses), 18 missing classes, 24 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1406 classes, 6345 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.AppComponentFactory (1)
- android.hardware.HardwareBuffer (1)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.DragAndDropPermissions (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 6345 app methods have code the JVM cannot map
lx: translated and assembled on Linux (45M for both iPhone and Simulator)
autostub: 21 classes generated (14 overrides inherited from the runtime), 26 members added, 0 filled in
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
- droid-crash: start dev.librenotes.app.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headle

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.librenotes.app density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at f0.e.a(Unknown Source)
	at c0.g.<init>(Unknown Source)
	at b0.e.onCreate(Unknown Source)
	at dev.librenotes.app.MainActivity.onCreate(Unknown Source)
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
	at f0.c.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start dev.librenotes.app.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at f0.e.a(Unknown Source)
	at c0.g.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start dev.librenotes.app.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless (3)
native code folders in the APK: arm64-v8a (3 files)
download sha1 13d3c696cbc11956e223ce0b0b3ffce3c017c279, sha256 b871c64d534d080938c97b799997d4d3650a1045d37c082ac560844366eb603e
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 9D:86:1F:5B:34:F7:80:BF:CB:61:C7:63:00:80:F6:AB:76:A7:C8:B6
signer SHA256: DB:CF:9C:B0:77:8E:80:8A:75:36:4C:BC:AF:72:C5:EE:3C:31:3A:39:EE:D3:17:09:ED:3E:59:75:50:27:A3:30
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 21 classes generated (14 overrides inherited from the runtime), 26 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: LibreNotes 1.7.5 (17), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: share
reach: 7009 methods, under 60000: every class is kept
case fix: 224 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter sqlite3 for MobiVM (4 archives per target)
    libapp.so: code 8973 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x320050, BSS at 0x8d0060, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x3368d0, BSS at 0x8d0070, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 10658 KB, data 550 KB, 40202 pointers, 50 exports, ADRP re-aimed 15321, canary loads 0, thread pointer stubs 1093, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    libsqlite3.so: code 1464 KB, data 41 KB, 1507 pointers, 322 exports, ADRP re-aimed 4226, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    imports: 483 bound (347 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2658 of 2719
Simulator build: exit 0 in 65 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 2658 of 2719
