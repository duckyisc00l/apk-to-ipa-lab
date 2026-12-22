SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> the screen changed
- tap 'OpenStreetMap' -> nothing changed
- tap 'the free wiki world map' -> nothing changed
- tap 'Next' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 7 views measured
- one-view relayout: 0.12 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 23.4 ms, worst 35.4 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.westnordost.streetcomplete density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no maplibre-native-ffi-jni in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.maplibre.nativeffi.internal.c.Jni.<clinit>(Unknown Source)
	at i01.z(Unknown Source)
	at v51.I(Unknown Source)
	at u01.w(Unknown Source)
	at bj.i(Unknown Source)
	at oi2.a(Unknown Source)
	at zr5.a(Unknown Source)
	at zr5.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at i4.i(Unknown Source)
	at oi2.a(Unknown Source)
	at oi2.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at oj0.i(Unknown Source)
	at oi2.a(Unknown Source)
	at zr5.a(Unknown Source)
	at zr5.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at sa4.h(Unknown Source)
	at oj0.i(Unknown Source)
	at oi2.a(Unknown Source)
	at zr5.a(Unknown Source)
	at zr5.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at jj0.i(Unknown Source)
	at oi2.a(Unknown Source)
	at zr5.a(Unknown Source)
	at zr5.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at oj0.i(Unknown Source)
	at oi2.a(Unknown Source)
	at oi2.b(Unknown Source)
	at lf5.f(Unknown Source)
	at lf5.g(Unknown Source)
	at lf5.e(Unknown Source)
	at cz5.a(Unknown Source)
	at ya6.getValue(Unknown Source)
	at de.westnordost.streetcomplete.StreetCompleteApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/ProfileInstaller: Installing profile for de.westnordost.streetcomplete
```
