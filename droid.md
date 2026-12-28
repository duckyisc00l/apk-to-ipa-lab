# Android-lite: fLobsters

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2258 classes
ctorfix: 454 shared return tails copied onto their paths in 277 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 77 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 2258 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 26
compat: 5 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 5 files from the APK added to app.jar
coverage: 99.2% (24057 of 24256 framework uses), 27 missing classes, 53 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 2695 classes, 14318 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.media.MediaDrm (16)
- android.app.Presentation (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.FrameMetrics (9)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.pdf.PdfDocument$PageInfo (2)
- android.media.MediaDrm$KeyRequest (2)
- android.media.MediaDrm$KeyStatus (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.print.PrintManager (2)
- android.text.method.SingleLineTransformationMethod (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
verify: 0 of 14318 app methods have code the JVM cannot map
a32: recompiling the 32-bit libraries failed:     frsqrte v16.4h, v0.4h     ^ 
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:1605164:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:3405187:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:3405293:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:3405322:9: error: invalid operand for instruction
autostub: 36 classes generated (23 overrides inherited from the runtime), 53 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start com.example.lobstersapp.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String)'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nikhiljha.lobstersapp density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at io.flutter.view.FlutterMain.startInitialization(Unknown Source)
	at io.flutter.view.FlutterMain.startInitialization(Unknown Source)
	at io.flutter.app.FlutterApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.boot(Droid.java:137)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)

droid-crash: start com.example.lobstersapp.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String)'
	at io.flutter.view.FlutterMain.nativeInit(Native Method)
	at io.flutter.view.FlutterMain.ensureInitializationComplete(Unknown Source)
	at io.flutter.app.FlutterActivityDelegate.onCreate(Unknown Source)
	at io.flutter.app.FlutterActivity.onCreate(Unknown Source)
	at com.example.lobstersapp.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.example.lobstersapp.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: armeabi-v7a (1 files)
download sha1 faf97f140363fa405b4fcc99cd5601962d028ee6, sha256 70c5beb36e4a14f5d2aa7086103b085fdb6236f6de7d05e0735308817ceac787
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 4F:5D:CC:66:B4:05:95:12:A2:8B:28:46:1D:B0:EC:00:C4:A3:76:0F
signer SHA256: 0E:C5:76:6B:D0:CF:FF:1F:95:64:DE:BB:2C:51:88:82:97:38:BF:89:0C:E5:60:23:54:A4:83:47:EF:C8:D2:C9
no arm64-v8a: this APK's native code is 32-bit ARM, recompiled to 64-bit by ci/natives/a32
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 36 classes generated (23 overrides inherited from the runtime), 53 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Lobste.rs 0.0.3 (3), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 15852 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translated for MobiVM (1 archives per target)
/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:4428000:5: error: instruction requires: fullfp16
    frsqrte v16.4h, v0.4h
    ^
32-bit native libraries: recompiling failed, the app is built without them
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2651 of 2729
Simulator build: exit 0 in 66 s
classes unchanged since the last arm64 build: 0 of 2729 (no earlier build here)
