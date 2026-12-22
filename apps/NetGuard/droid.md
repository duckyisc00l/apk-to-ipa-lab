# Android-lite: NetGuard

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.8M
dex2jar: 1 dex files -> 1940 classes
ctorfix: 620 shared return tails copied onto their paths in 332 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 90 new arrays given a slot of their own
ctorfix: 173 constructors put back in 169 classes
app classes: 1935 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 11
compat: 8 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 99.4% (26326 of 26496 framework uses), 12 missing classes, 58 missing members
type limit: already in MobiVM's compiler
sootcheck: 2579 classes, 16043 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyMapper (57)
- android.net.VpnService$Builder (13)
- android.view.inspector.PropertyReader (12)
- android.net.VpnService (7)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.service.quicksettings.Tile (3)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.net.wifi.WifiConfiguration (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Paint.isElegantTextHeight()Z (3)
- android.widget.ImageView.getImageTintMode()Landroid/graphics/PorterDuff$Mode; (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.ContentResolver.getStreamTypes(Landroid/net/Uri;Ljava/lang/String;)[Ljava/lang/String; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.view.InputDevice.getMotionRange(II)Landroid/view/InputDevice$MotionRange; (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
verify: 0 of 16043 app methods have code the JVM cannot map
lx: translated and assembled on Linux (560K for both iPhone and Simulator)
autostub: 22 classes generated (22 overrides inherited from the runtime), 56 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running
- droid-crash: start eu.faircode.netguard.ActivityMain: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.netguard.Util

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.faircode.netguard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start eu.faircode.netguard.ActivityMain: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.netguard.Util
	at eu.faircode.netguard.ActivityMain.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception lab.droid.AppQuit: the app asked to quit (System.exit(1)) [in thread "main"]

droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget eu_faircode_netguard_WidgetMain-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget eu_faircode_netguard_WidgetMain-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget eu_faircode_netguard_WidgetMain-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget eu_faircode_netguard_WidgetLockdown-small drawn 510x510 px, 1 place(s) to tap, in 19 ms
droid: widget eu_faircode_netguard_WidgetLockdown-medium drawn 1092x510 px, 1 place(s) to tap, in 13 ms
droid: widget eu_faircode_netguard_WidgetLockdown-large drawn 1092x1146 px, 1 place(s) to tap, in 53 ms
D/ProfileInstaller: Installing profile for eu.faircode.netguard
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running (3)
- start eu.faircode.netguard.ActivityMain: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.netguard.Util (3)
