# Android-lite: fElements

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 11 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 1400 classes
ctorfix: 473 shared return tails copied onto their paths in 248 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 37 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 1380 (dropped 20 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 48
compat: 5 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 28 files from the APK added to app.jar
coverage: 98.8% (3241 of 3280 framework uses), 11 missing classes, 13 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1817 classes, 9078 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.ImageReader$Builder (5)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.hardware.SyncFence (1)
- android.text.DynamicLayout (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.media.Image.getFence()Landroid/hardware/SyncFence; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.View.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V (1)
- android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V (1)
verify: 0 of 9078 app methods have code the JVM cannot map
lx: translated and assembled on Linux (32M for both iPhone and Simulator)
autostub: 14 classes generated (12 overrides inherited from the runtime), 12 members added, 0 filled in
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
- droid-crash: start io.github.vendelin8.elements.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.vendelin8.elements density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at r.d.f(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)
	at n.f.I(Unknown Source)
	at n.f.q(Unknown Source)
	at n.e.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:230)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.create(Droid.java:214)
	at lab.droid.Droid$10.run(Droid.java:208)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at r.d$a.b(Unknown Source)
	at r.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start io.github.vendelin8.elements.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at r.d.f(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)
	at n.f.I(Unknown Source)
	at n.f.q(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start io.github.vendelin8.elements.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/package (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 a2fff887ee08e9905146ec7433e919709e1b3ace, sha256 4139df0b2f66cd6e47a4751b30f1587ce17586b98258cea68dd7af59815c384b
signer Owner: CN=Gergely Bódi, OU=Unknown, O=Unknown, L=Tata, ST=Unknown, C=HU
signer SHA1: 29:C6:2F:58:EB:F2:51:50:E9:8C:64:93:3F:BB:96:36:95:74:D4:B7
signer SHA256: FD:1B:30:8C:F1:92:41:B7:5E:90:1B:B9:DC:0F:AA:48:84:86:4F:4B:C6:A4:4D:60:C8:15:B0:21:B7:FE:A6:67
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 14 classes generated (12 overrides inherited from the runtime), 12 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Elements 1.0.0 (1003), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 10079 methods, under 60000: every class is kept
case fix: 145 classes renamed so no two names differ only in case (a Mac's disk ignores case)
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 4924 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x1e0050, BSS at 0x4d0000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x1f65d0, BSS at 0x4d0018, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 10071 KB, data 516 KB, 38528 pointers, 3 exports, ADRP re-aimed 14679, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 447 bound (324 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2642 of 2714
Simulator build: exit 0 in 35 s
classes unchanged since the last arm64 build: 2642 of 2714
