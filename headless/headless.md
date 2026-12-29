SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class org.maplibre.nativeffi.internal.memory.NativeMemory

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> the screen changed
- tap 'OpenStreetMap' -> nothing changed
- tap 'the free wiki world map' -> nothing changed
- tap 'Next' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 68.5 ms, worst 95.1 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.westnordost.streetcomplete density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class org.maplibre.nativeffi.internal.memory.NativeMemory
	at j61.<init>(Unknown Source)
	at ql.initialValue(Unknown Source)
	at java.base/java.lang.ThreadLocal.setInitialValue(ThreadLocal.java:195)
	at java.base/java.lang.ThreadLocal.get(ThreadLocal.java:172)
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
	at lab.droid.Droid$6.run(Droid.java:140)
	at lab.droid.Droid.guard(Droid.java:385)
	at lab.droid.Droid.boot(Droid.java:140)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:66)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: 'int org.maplibre.nativeffi.internal.memory.NativeMemory.addressSizeNative()' [in thread "main"]
	at org.maplibre.nativeffi.internal.memory.NativeMemory.addressSizeNative(Native Method)
	at org.maplibre.nativeffi.internal.memory.NativeMemory.<clinit>(Unknown Source)
	at lab.natives.Lx.start0(Native Method)
	at lab.natives.Lx.start(Lx.java:39)
	at lab.droid.headless.NativeBench.start(NativeBench.java:61)
	at lab.droid.headless.Main.main(Main.java:61)

D/ProfileInstaller: Installing profile for de.westnordost.streetcomplete
```
