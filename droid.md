# Android-lite: fWatermark

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 348K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1232 classes
ctorfix: 395 shared return tails copied onto their paths in 197 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 76 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1232 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 38
compat: 7 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 38 files from the APK added to app.jar
coverage: 98.5% (4368 of 4434 framework uses), 14 missing classes, 21 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1669 classes, 7600 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (17)
- android.app.AppComponentFactory (6)
- android.view.textservice.SentenceSuggestionsInfo (4)
- android.view.textservice.TextServicesManager (3)
- android.text.style.TtsSpan$Builder (2)
- android.view.textservice.SpellCheckerSession (2)
- android.view.textservice.SuggestionsInfo (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.hardware.HardwareBuffer (1)
- android.media.MediaScannerConnection (1)
- android.text.DynamicLayout (1)
- android.view.PixelCopy (1)
- android.view.textservice.SpellCheckerInfo (1)
- android.view.textservice.TextInfo (1)

## Missing methods and fields in classes the runtime has (uses)
- android.content.Intent.createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;Landroid/content/IntentSender;)Landroid/content/Intent; (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.graphics.Bitmap.wrapHardwareBuffer(Landroid/hardware/HardwareBuffer;Landroid/graphics/ColorSpace;)Landroid/graphics/Bitmap; (1)
- android.graphics.drawable.Icon.createWithAdaptiveBitmapContentUri(Landroid/net/Uri;)Landroid/graphics/drawable/Icon; (1)
verify: 0 of 7600 app methods have code the JVM cannot map
lx: translated and assembled on Linux (33M for both iPhone and Simulator)
autostub: 18 classes generated (20 overrides inherited from the runtime), 20 members added, 0 filled in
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
- droid-crash: start com.example.free_watermark.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.freewatermark.mobileapp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/FlutterLoader: Flutter initialization failed.
java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.util.concurrent.FutureTask.report(FutureTask.java:122)
	at java.base/java.util.concurrent.FutureTask.get(FutureTask.java:191)
	at x.d.e(Unknown Source)
	at io.flutter.embedding.engine.a.<init>(Unknown Source)
	at io.flutter.embedding.engine.a.<init>(Unknown Source)
	at io.flutter.embedding.android.e.G(Unknown Source)
	at io.flutter.embedding.android.e.p(Unknown Source)
	at io.flutter.embedding.android.d.onCreate(Unknown Source)
	at com.example.free_watermark.MainActivity.onCreate(Unknown Source)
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
	at x.d$a.b(Unknown Source)
	at x.d$a.call(Unknown Source)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: start com.example.free_watermark.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at x.d.e(Unknown Source)
	at io.flutter.embedding.engine.a.<init>(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.example.free_watermark.MainActivity: java.lang.RuntimeException: java.util.concurrent.ExecutionException: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/ (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 85c2c25a7865efd6b9e81a6f0f95d78145ec2a92, sha256 185f8011ed2ceee036e8c5f20009b4d3922f238db3714fb4cabaa7dd8502d9fd
signer Owner: CN=heng ly, OU=it, O=freewatermark, L=PhnomPenh, ST=PhnomPenh, C=kh
signer SHA1: 59:31:1B:1D:56:FB:AA:47:07:4C:17:65:E4:DF:3F:BF:AF:C8:11:CA
signer SHA256: BF:1C:0D:32:01:6B:F6:1E:F9:F6:05:93:7F:AE:51:08:58:AF:B9:D7:06:DB:86:46:6E:5F:17:CF:69:80:A0:9B
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 18 classes generated (20 overrides inherited from the runtime), 20 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Watermarking 1.1.4 (7002), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: share
reach: 8462 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated app flutter for MobiVM (3 archives per target)
    libapp.so: code 5907 KB, data 0 KB, 0 pointers, 5 exports, ADRP re-aimed 0, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: Dart Vm snapshot: distance to its BSS (header word at 0x204050, BSS at 0x5c8000, found from the writable segment) re-aimed at the moved data
      note: Dart Isolate snapshot: distance to its BSS (header word at 0x2099d0, BSS at 0x5c8008, found from the writable segment) re-aimed at the moved data
    libflutter.so: code 8628 KB, data 1234 KB, 37220 pointers, 3 exports, ADRP re-aimed 14957, canary loads 0, thread pointer stubs 0, unwind table fixes 0
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 449 bound (321 shim), 0 missing
tree shaker: off (native code looks Java up by name)
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2664 of 2716
Simulator build: exit 0 in 40 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

classes unchanged since the last arm64 build: 2664 of 2716
