# Android-lite: fHalfDot

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 260K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1680 classes
ctorfix: 505 shared return tails copied onto their paths in 295 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 102 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1680 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 39
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 31 files from the APK added to app.jar
coverage: 98.4% (4058 of 4126 framework uses), 12 missing classes, 20 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2117 classes, 10948 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (17)
- android.security.KeyPairGeneratorSpec$Builder (7)
- android.app.AppComponentFactory (6)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
- android.graphics.drawable.Icon.getResPackage()Ljava/lang/String; (1)
- android.graphics.drawable.Icon.getUri()Landroid/net/Uri; (1)
- android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 10948 app methods have code the JVM cannot map
lx: translated and assembled on Linux (34M for both iPhone and Simulator)
autostub: 13 classes generated (12 overrides inherited from the runtime), 19 members added, 0 filled in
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
- droid-crash: start it.davquar.halfdot.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.davquar.halfdot density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at f0.d.e(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.e.I(Unknown Source)
	at io.flutter.embedding.android.e.q(Unknown Source)
	at io.flutter.embedding.android.d.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:30)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at f0.d$a.b(Unknown Source)
	at f0.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start it.davquar.halfdot.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at f0.d.e(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.e.I(Unknown Source)
	at io.flutter.embedding.android.e.q(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start it.davquar.halfdot.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 89625dcec86188a78de857e0d9fd63cca420dcc6, sha256 cdd36d51ca0e5139ba9cfab6e31248c1227e3c12121ab756a2a958c149e82eba
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: E8:9A:A2:11:97:8C:18:E7:44:21:08:DB:0E:75:41:E6:64:28:4E:D6
signer SHA256: 66:B4:EB:8E:CE:3A:9A:41:A1:10:0E:95:09:42:EA:53:88:68:68:98:28:E2:08:9A:2F:1C:DB:B8:EC:51:29:64
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 13 classes generated (12 overrides inherited from the runtime), 19 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: HalfDot 2.1.2 (83), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 12038 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 6181 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x250050, BSS at 0x60c000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x257490, BSS at 0x60c018, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 9027 KB, data 1251 KB, 38148 pointers, 3 exports, ADRP re-aimed 14546, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 444 bound (319 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2662 of 2711
Simulator build: exit 0 in 63 s
classes unchanged since the last arm64 build: 2662 of 2711
