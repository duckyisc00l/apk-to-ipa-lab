# Android-lite: Transportr

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4051 classes
ctorfix: 18 interface-method calls fixed in 6 classes
ctorfix: 1140 shared return tails copied onto their paths in 662 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 105 with too small a max stack, 80 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 4051 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 522
compat: 17 missing methods rewritten, 0 without helper, 4 classes absent from the rt
java resources: 49 files from the APK added to app.jar
coverage: 99.8% (40547 of 40629 framework uses), 7 missing classes, 57 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 4488 classes, 27697 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.database.AbstractWindowedCursor (2)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.View.getDrawingCache()Landroid/graphics/Bitmap; (2)
- android.view.View.onGenericMotionEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.View.onTrackballEvent(Landroid/view/MotionEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
- android.app.Activity.onSaveInstanceState(Landroid/os/Bundle;Landroid/os/PersistableBundle;)V (1)
- android.app.ActivityManager.getLauncherLargeIconSize()I (1)
verify: 0 of 27697 app methods have code the JVM cannot map
lx: translated and assembled on Linux (26M for both iPhone and Simulator)
autostub: 9 classes generated (16 overrides inherited from the runtime), 59 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'void com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize()'
- droid-crash: start de.grobox.transportr.map.MapActivity: kotlin.UninitializedPropertyAccessException: lateinit property component has not been initialized

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.12 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.grobox.liberario density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Mbgl-LibraryLoader: Failed to load native shared library.
java.lang.UnsatisfiedLinkError: no mapbox-gl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.mapbox.mapboxsdk.module.loader.LibraryLoaderProviderImpl$SystemLibraryLoader.load(Unknown Source)
	at com.mapbox.mapboxsdk.LibraryLoader.load(Unknown Source)
	at com.mapbox.mapboxsdk.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at com.mapbox.mapboxsdk.net.ConnectivityReceiver.instance(Unknown Source)
	at com.mapbox.mapboxsdk.Mapbox.getInstance(Unknown Source)
	at de.grobox.transportr.TransportrApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'void com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize()'
	at com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize(Native Method)
	at com.mapbox.mapboxsdk.net.NativeConnectivityListener.<init>(Unknown Source)
	at com.mapbox.mapboxsdk.net.ConnectivityReceiver.instance(Unknown Source)
	at com.mapbox.mapboxsdk.Mapbox.getInstance(Unknown Source)
	at de.grobox.transportr.TransportrApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start de.grobox.transportr.map.MapActivity: kotlin.UninitializedPropertyAccessException: lateinit property component has not been initialized (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'void com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize()' (3)
