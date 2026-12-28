# Android-lite: fWorkTime

android.jar: /tmp/android-34.jar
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
autostub: 1 classes generated (3 overrides inherited from the runtime), 5 members added, 0 filled in
the app's 32-bit native code isn't run here: 
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> FAIL (nothing handles a tap there)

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

I/ResourceExtractor: Resource version mismatch res_timestamp-4-1798471331453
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
