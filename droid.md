# Android-lite: fRepeatMe

android.jar: /tmp/android-34.jar
assets: 9 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.6M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 878 classes
ctorfix: 1196 shared return tails copied onto their paths in 515 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 22 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 878 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 26
compat: 4 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.3% (11333 of 11412 framework uses), 7 missing classes, 48 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.Presentation (13)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.view.DragAndDropPermissions (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode; (3)
- android.app.Activity.setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V (2)
- android.app.Activity.setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V (2)
- android.content.ClipData.newIntent(Ljava/lang/CharSequence;Landroid/content/Intent;)Landroid/content/ClipData; (2)
- android.os.ParcelFileDescriptor.fromDatagramSocket(Ljava/net/DatagramSocket;)Landroid/os/ParcelFileDescriptor; (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (1)
- android.app.ActivityManager.getLauncherLargeIconSize()I (1)
- android.app.AppOpsManager.noteProxyOp(Ljava/lang/String;Ljava/lang/String;)I (1)
- android.content.Intent.makeMainSelectorActivity(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent; (1)
- android.os.Environment.getStorageState(Ljava/io/File;)Ljava/lang/String; (1)
- android.view.Gravity.apply(IIILandroid/graphics/Rect;IILandroid/graphics/Rect;I)V (1)
verify: 0 of 7131 app methods have code the JVM cannot map
autostub: 7 classes generated (9 overrides inherited from the runtime), 48 members added, 0 filled in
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
- droid-crash: start com.samarthdesai.repeatme.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String, java.lang.String)'

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.samarthdesai.repeatme density 3.0 screen 1170x2289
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

I/ResourceExtractor: Resource version mismatch res_timestamp-6-1798472294101
I/ResourceExtractor: Extracted baseline resource isolate_snapshot_data
I/ResourceExtractor: Extracted baseline resource vm_snapshot_instr
I/ResourceExtractor: Extracted baseline resource vm_snapshot_data
I/ResourceExtractor: Extracted baseline resource isolate_snapshot_instr
droid-crash: start com.samarthdesai.repeatme.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.String, java.lang.String)'
	at io.flutter.view.FlutterMain.nativeInit(Native Method)
	at io.flutter.view.FlutterMain.ensureInitializationComplete(Unknown Source)
	at io.flutter.app.FlutterActivityDelegate.onCreate(Unknown Source)
	at io.flutter.app.FlutterActivity.onCreate(Unknown Source)
	at com.samarthdesai.repeatme.MainActivity.onCreate(Unknown Source)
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
- start com.samarthdesai.repeatme.MainActivity: java.lang.UnsatisfiedLinkError: 'void io.flutter.view.FlutterMain.nativeInit(android.content.Context, java.lang.String[], java.lang.String, java.lang.Stri (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no flutter in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
