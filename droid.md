# Android-lite: fWorkTime

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 1035 classes
ctorfix: 724 shared return tails copied onto their paths in 349 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 11 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 1035 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 25
compat: 3 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 265 files from the APK added to app.jar
coverage: 99.0% (1996 of 2017 framework uses), 1 missing classes, 7 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 1472 classes, 9794 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (13)

## Missing methods and fields in classes the runtime has (uses)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.view.MotionEvent$PointerCoords.<init>(Landroid/view/MotionEvent$PointerCoords;)V (1)
- android.view.SurfaceView.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.view.SurfaceView.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V (1)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.widget.FrameLayout.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (1)
- android.widget.FrameLayout.requestUnbufferedDispatch(Landroid/view/MotionEvent;)V (1)

## Missing uses by package
- android.app: 13
- android.view: 6
- android.widget: 2
verify: 0 of 9794 app methods have code the JVM cannot map
a32: recompiling the 32-bit libraries failed:     sli v16.1d, v14.1d, #4         ^ 
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:5499:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:5605:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:5634:9: error: invalid operand for instruction
a32-error: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:5658:9: error: invalid operand for instruction
autostub: 1 classes generated (3 overrides inherited from the runtime), 5 members added, 0 filled in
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
- droid-crash: start com.androidfromfrankfurt.workingtimealert.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String, java.lang.String)'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.androidfromfrankfurt.workingtimealert density 3.0 screen 1170x2289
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

I/ResourceExtractor: Resource version mismatch res_timestamp-4-1798471284066
I/ResourceExtractor: Extracted baseline resource assets/isolate_snapshot_data
I/ResourceExtractor: Extracted baseline resource assets/vm_snapshot_instr
I/ResourceExtractor: Extracted baseline resource assets/vm_snapshot_data
I/ResourceExtractor: Extracted baseline resource assets/isolate_snapshot_instr
droid-crash: start com.androidfromfrankfurt.workingtimealert.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String, java.lang.String)'
	at io.flutter.view.FlutterMain.nativeInit(Native Method)
	at io.flutter.view.FlutterMain.ensureInitializationComplete(Unknown Source)
	at io.flutter.app.FlutterActivityDelegate.onCreate(Unknown Source)
	at io.flutter.app.FlutterActivity.onCreate(Unknown Source)
	at com.androidfromfrankfurt.workingtimealert.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)


## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.androidfromfrankfurt.workingtimealert.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: armeabi-v7a (1 files)
download sha1 ed1d7d6fc6165809c9a6c7fd4d70d4c158b39828, sha256 d85838fc8455eb60b4738274f70cba5ade609d795c800cdc20106813514178a8
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: FC:46:EC:71:0E:B5:29:F1:01:0F:38:29:C0:6F:89:25:95:9A:43:F9
signer SHA256: A7:77:F2:2C:7C:3F:8A:75:E3:EE:43:97:99:DC:27:FB:43:98:33:C0:AC:EA:A6:19:B2:A9:0C:8D:77:4B:A4:C2
no arm64-v8a: this APK's native code is 32-bit ARM, recompiled to 64-bit by ci/natives/a32
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 1 classes generated (3 overrides inherited from the runtime), 5 members added, 0 filled in
phone check: on (play, then take a screenshot to see the report)
app: Working Time Alert 1.2 (4), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
reach: 10546 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translated for MobiVM (1 archives per target)
/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/a32/tr/a32.S:3509382:9: error: invalid operand for instruction
    sli v16.1d, v14.1d, #4
        ^
32-bit native libraries: recompiling failed, the app is built without them
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 2669 of 2694
Simulator build: exit 0 in 45 s
classes unchanged since the last arm64 build: 0 of 2694 (no earlier build here)
