# Android-lite: fShorey

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 18 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1016K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1490 classes
ctorfix: 607 shared return tails copied onto their paths in 309 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 81 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
app classes: 1490 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 37
compat: 6 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 42 files from the APK added to app.jar
coverage: 99.1% (4730 of 4774 framework uses), 5 missing classes, 15 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2134 classes, 12464 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (18)
- android.app.AppComponentFactory (6)
- android.text.style.TtsSpan$Builder (2)
- android.hardware.HardwareBuffer (1)
- android.text.DynamicLayout (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
- android.graphics.drawable.Icon.getResPackage()Ljava/lang/String; (1)
- android.graphics.drawable.Icon.getUri()Landroid/net/Uri; (1)
- android.graphics.drawable.Icon.setTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/graphics/drawable/Icon; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V (1)
- android.widget.FrameLayout.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.widget.FrameLayout.onProvideAutofillVirtualStructure(Landroid/view/ViewStructure;I)V (1)
- android.widget.FrameLayout.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V (1)
verify: 0 of 12464 app methods have code the JVM cannot map
lx: translated and assembled on Linux (38M for both iPhone and Simulator)
autostub: 5 classes generated (11 overrides inherited from the runtime), 14 members added, 0 filled in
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
- droid-crash: start com.elementlo.spark_list.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.elementlo.spark_list density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at io.flutter.embedding.engine.h.d.e(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)
	at io.flutter.embedding.android.f.G(Unknown Source)
	at io.flutter.embedding.android.f.p(Unknown Source)
	at io.flutter.embedding.android.e.onCreate(Unknown Source)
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
	at io.flutter.embedding.engine.h.d$a.a(Unknown Source)
	at io.flutter.embedding.engine.h.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.elementlo.spark_list.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at io.flutter.embedding.engine.h.d.e(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)
	at io.flutter.embedding.engine.b.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.elementlo.spark_list.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/li (3)
native code folders in the APK: arm64-v8a (3 files)
download sha1 074de22264495340f2f3d3905f252378335115d6, sha256 b7e37362d2db259c7266ff7995127d7466b7af0fafdfb1456f8219c8b55735cd
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 51:EA:2F:EF:8A:5C:9F:39:B3:58:37:E3:9D:6B:78:C1:E8:C3:AD:F0
signer SHA256: 95:88:7D:6A:68:34:43:19:BF:A9:09:A7:FE:F6:C0:72:64:AA:DC:3F:C5:9F:FA:9C:49:27:83:98:81:CB:F8:91
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 5 classes generated (11 overrides inherited from the runtime), 14 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Shorey 0.2.0-beta (7), orientation portrait
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 13461 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter sqlite3 for MobiVM (4 archives per target)
    libapp.so: code 8165 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x34c020, BSS at 0x7fc000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x350d90, BSS at 0x7fc008, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 7990 KB, data 1199 KB, 33156 pointers, 3 exports, ADRP re-aimed 14225, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libsqlite3.so: code 1311 KB, data 23 KB, 1264 pointers, 271 exports, ADRP re-aimed 6390, canary loads 0, thread pointer stubs 0, unwind table fixes 0
    imports: 456 bound (326 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 2632 of 2705
Simulator build: exit 0 in 36 s
classes unchanged since the last arm64 build: 2632 of 2705
