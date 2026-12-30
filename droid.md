# Android-lite: Ricochlime

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 35 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1592 classes
ctorfix: 280 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 396 shared return tails copied onto their paths in 184 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 108 with too small a max stack, 102 new arrays given a slot of their own
ctorfix: 282 constructors put back in 261 classes
java library: 35 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
app classes: 1651 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 48
compat: 9 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 68 files from the APK added to app.jar
coverage: 99.5% (23985 of 24106 framework uses), 19 missing classes, 63 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2295 classes, 13349 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Builder (7)
- android.view.SurfaceControl$Transaction (6)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.view.textservice.TextServicesManager (3)
- android.app.Presentation (2)
- android.hardware.SyncFence (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.AttachedSurfaceControl (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (4)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 13349 app methods have code the JVM cannot map
lx: translated and assembled on Linux (41M for both iPhone and Simulator)
autostub: 24 classes generated (31 overrides inherited from the runtime), 63 members added, 0 filled in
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
- droid-crash: start com.adilhanney.ricochlime.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.adilhanney.ricochlime density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at z2.d.a(Unknown Source)
	at v2.h.<init>(Unknown Source)
	at u2.c.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:107)
	at lab.droid.Droid$14.run(Droid.java:369)
	at lab.droid.Droid.guard(Droid.java:528)
	at lab.droid.Droid.create(Droid.java:352)
	at lab.droid.Droid$13.run(Droid.java:310)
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
	at z2.b.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.adilhanney.ricochlime.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/app_lib/libflutter.so: cannot open shared object file: No such file or directory (Possible cause: can't load AARCH64 .so on a AMD 64 platform)
	at z2.d.a(Unknown Source)
	at v2.h.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.adilhanney.ricochlime.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/h (3)
native code folders in the APK: arm64-v8a (5 files)
download sha1 c90839d174f39de5c76142163cc07bdd622ebffc, sha256 af58344d8fa208b357eebcdb1bbe2aaf36ee18815246364384543635ace63e91
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 41:4F:12:A0:25:14:FA:B9:76:28:E9:6E:75:6A:9C:6B:0D:25:64:9D
signer SHA256: 90:D6:0F:A8:1A:0B:B2:92:B6:1D:D1:C7:0D:E9:0A:95:29:29:3B:13:A0:4E:C2:09:74:52:EE:F7:49:4B:48:A9
