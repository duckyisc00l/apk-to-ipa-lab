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

droid-crash: start de.grobox.transportr.map.MapActivity: kotlin.UninitializedPropertyAccessException: lateinit property component has not been initialized
	at de.grobox.transportr.TransportrApplication.getComponent(Unknown Source)
	at de.grobox.transportr.TransportrActivity.getComponent(Unknown Source)
	at de.grobox.transportr.TransportrActivity.onCreate(Unknown Source)
	at de.grobox.transportr.map.MapActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

```
