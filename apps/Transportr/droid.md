# Android-lite: Transportr

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4051 classes
ctorfix: 18 interface-method calls fixed in 6 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 105 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 4051 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 522
compat: 14 missing methods rewritten, 2 without helper, 4 classes absent from the rt
java resources: 49 files from the APK added to app.jar
coverage: 98.9% (40164 of 40629 framework uses), 31 missing classes, 189 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (20)
- android.widget.PopupMenu (20)
- android.transition.TransitionSet (17)
- android.app.AppComponentFactory (6)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.TextureView (5)
- android.view.inputmethod.InputContentInfo (5)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputConnectionWrapper (4)
- android.widget.TimePicker (4)
- android.text.PrecomputedText (3)
- android.view.ViewAnimationUtils (3)
- android.app.ActivityOptions (2)
- android.app.AppOpsManager (2)
- android.database.AbstractWindowedCursor (2)
- android.system.Os (2)
- android.transition.Transition$EpicenterCallback (2)
- android.app.DatePickerDialog (1)
autostub: 43 classes generated (57 overrides inherited from the runtime), 187 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 4 views measured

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
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: 'void com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize()'
	at com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize(Native Method)
	at com.mapbox.mapboxsdk.net.NativeConnectivityListener.<init>(Unknown Source)
	at com.mapbox.mapboxsdk.net.ConnectivityReceiver.instance(Unknown Source)
	at com.mapbox.mapboxsdk.Mapbox.getInstance(Unknown Source)
	at de.grobox.transportr.TransportrApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start de.grobox.transportr.map.MapActivity: kotlin.UninitializedPropertyAccessException: lateinit property component has not been initialized
	at de.grobox.transportr.TransportrApplication.getComponent(Unknown Source)
	at de.grobox.transportr.TransportrActivity.getComponent(Unknown Source)
	at de.grobox.transportr.TransportrActivity.onCreate(Unknown Source)
	at de.grobox.transportr.map.MapActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start de.grobox.transportr.map.MapActivity: kotlin.UninitializedPropertyAccessException: lateinit property component has not been initialized (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'void com.mapbox.mapboxsdk.net.NativeConnectivityListener.initialize()' (2)
