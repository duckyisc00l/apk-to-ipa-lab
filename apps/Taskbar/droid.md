# Android-lite: Taskbar

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 3460 classes
ctorfix: 139 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1043 shared return tails copied onto their paths in 579 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 110 new arrays given a slot of their own
ctorfix: 139 constructors put back in 123 classes
app classes: 3492 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 12 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 59 files from the APK added to app.jar
coverage: 99.7% (40046 of 40178 framework uses), 16 missing classes, 79 missing members
type limit: already in MobiVM's compiler
sootcheck: 4136 classes, 26946 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.service.quicksettings.TileService (11)
- android.app.AppComponentFactory (6)
- android.accessibilityservice.AccessibilityService (4)
- android.service.quicksettings.Tile (4)
- android.content.Intent$ShortcutIconResource (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ActivityManager$RecentTaskInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.service.notification.NotificationListenerService (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.telephony.SignalStrength (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.Intent.resolveActivityInfo(Landroid/content/pm/PackageManager;I)Landroid/content/pm/ActivityInfo; (2)
- android.content.pm.PackageManager.checkSignatures(Ljava/lang/String;Ljava/lang/String;)I (2)
verify: 0 of 26946 app methods have code the JVM cannot map
autostub: 30 classes generated (42 overrides inherited from the runtime), 77 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start com.farmerbb.taskbar.activity.MainActivity: java.lang.ExceptionInInitializerError

## Exploring (taps on the app's screens)
- tap 'Taskbar' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 15 views measured
- one-view relayout: 0.06 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 0.4 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.taskbar density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start com.farmerbb.taskbar.activity.MainActivity: java.lang.ExceptionInInitializerError
	at org.lsposed.hiddenapibypass.k.<clinit>(Unknown Source)
	at com.farmerbb.taskbar.util.g0.u(Unknown Source)
	at com.farmerbb.taskbar.util.g0.E0(Unknown Source)
	at com.farmerbb.taskbar.util.g0.T0(Unknown Source)
	at com.farmerbb.taskbar.util.g0.R0(Unknown Source)
	at com.farmerbb.taskbar.util.g0.P0(Unknown Source)
	at com.farmerbb.taskbar.activity.MainActivity.O0(Unknown Source)
	at com.farmerbb.taskbar.activity.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.NoSuchMethodException: sun.misc.Unsafe.getUnsafe()
	at java.base/java.lang.Class.getDeclaredMethod(Class.java:2677)
	... 16 more

D/ProfileInstaller: Installing profile for com.farmerbb.taskbar

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.farmerbb.taskbar.activity.MainActivity: java.lang.ExceptionInInitializerError (3)
