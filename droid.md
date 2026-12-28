# Android-lite: fParti

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 292K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1108 classes
ctorfix: 341 shared return tails copied onto their paths in 175 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 30 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1081 (dropped 27 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 48
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 28 files from the APK added to app.jar
coverage: 98.7% (3287 of 3331 framework uses), 10 missing classes, 13 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1518 classes, 6839 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.ImageReader$Builder (10)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.app.Presentation (3)
- android.view.textservice.TextServicesManager (3)
- android.hardware.SyncFence (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.text.DynamicLayout (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.media.Image.getFence()Landroid/hardware/SyncFence; (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.media.Image.getHardwareBuffer()Landroid/hardware/HardwareBuffer; (1)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.View.checkInputConnectionProxy(Landroid/view/View;)Z (1)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.ViewStructure.setAutofillId(Landroid/view/autofill/AutofillId;I)V (1)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (1)
- android.widget.FrameLayout.checkInputConnectionProxy(Landroid/view/View;)Z (1)
verify: 0 of 6839 app methods have code the JVM cannot map
lx: translated and assembled on Linux (31M for both iPhone and Simulator)
autostub: 15 classes generated (12 overrides inherited from the runtime), 12 members added, 0 filled in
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
- droid-crash: start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.gitlab.carsten_scholtes.parti density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at o.d.f(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.g.I(Unknown Source)
	at io.flutter.embedding.android.g.q(Unknown Source)
	at io.flutter.embedding.android.f.onCreate(Unknown Source)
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
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at io.flutter.embedding.engine.FlutterJNI.loadLibrary(Unknown Source)
	at o.d$a.b(Unknown Source)
	at o.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at o.d.f(Unknown Source)
	at io.flutter.embedding.engine.d.<init>(Unknown Source)
	at io.flutter.embedding.android.g.I(Unknown Source)
	at io.flutter.embedding.android.g.q(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.example.parti.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/ (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 75668f8282044bc5068e608782b00f74bd84caf4, sha256 32f30a3184df5308a9580a1c532ed7b936c9b3241b438662a813661ab81c5583
signer Owner: CN=Carsten Scholtes, OU=dev, O=cscho, L=Eppelborn, ST=Saarland, C=de
signer SHA1: C2:06:70:81:8A:B7:10:FA:56:82:8D:14:38:76:98:AA:A9:95:84:5B
signer SHA256: 24:47:98:90:AC:D9:5E:7C:7E:71:BE:F0:C6:66:6F:8C:54:FF:FB:57:FB:A7:4E:D2:16:09:61:A7:A9:55:5F:78
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 15 classes generated (12 overrides inherited from the runtime), 12 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Parti 1.0.0 (104), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 7645 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 4683 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x1b0050, BSS at 0x4a0000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x1c65d0, BSS at 0x4a0018, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 9966 KB, data 517 KB, 38531 pointers, 3 exports, ADRP re-aimed 14452, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 1 instructions moved to stubs that keep it per thread
    imports: 447 bound (324 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2710 of 2713
Simulator build: exit 0 in 16 s
classes unchanged since the last arm64 build: 2710 of 2713
