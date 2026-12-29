# Android-lite: SecondScreen

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 1929 classes
ctorfix: 369 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 895 shared return tails copied onto their paths in 430 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 369 constructors put back in 331 classes
app classes: 2009 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 57 files from the APK added to app.jar
coverage: 99.7% (33018 of 33107 framework uses), 9 missing classes, 63 missing members
type limit: already in MobiVM's compiler
sootcheck: 2653 classes, 17638 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.content.Intent$ShortcutIconResource (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.RoundedCorner (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.bluetooth.BluetoothAdapter.enable()Z (4)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.app.ActivityManager$RunningServiceInfo.service:Landroid/content/ComponentName; (2)
- android.bluetooth.BluetoothAdapter.disable()Z (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.WindowInsets.getRoundedCorner(I)Landroid/view/RoundedCorner; (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
verify: 0 of 17638 app methods have code the JVM cannot map
autostub: 19 classes generated (30 overrides inherited from the runtime), 61 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.Window.setDecorCaptionShade()

## App errors (first line of each)
- droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" is null

## Exploring (taps on the app's screens)
- tap 'SecondScreen' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 0.5 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.secondscreen.free density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/HiddenApiBypass: setHiddenApiExemptions
java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at org.lsposed.hiddenapibypass.i.b(Unknown Source)
	at com.farmerbb.secondscreen.SecondScreenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$8.run(Droid.java:220)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.boot(Droid.java:220)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.ClassNotFoundException: dalvik.system.VMRuntime
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.Window.setDecorCaptionShade()
droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" is null
	at j0.c.doInBackground(Unknown Source)
	at android.os.AsyncTask$1.call(AsyncTask.java:18)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.setDecorCaptionShade() (2)

## Errors the runtime caught (the app kept going)
- AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" (3)
