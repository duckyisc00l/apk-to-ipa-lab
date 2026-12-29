SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.anuke.mindustry density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher
	at lab.droid.Droid$11.run(Droid.java:223)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.ExceptionInInitializerError
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$11.run(Droid.java:222)
	... 7 more
Caused by: arc.util.ArcRuntimeException: Couldn't load shared library 'libarcarm64.so' for target: Linux, 64-bit
	at arc.util.SharedLibraryLoader.load(Unknown Source)
	at arc.util.ArcNativesLoader.load(Unknown Source)
	at arc.backend.android.AndroidApplication.<clinit>(Unknown Source)
	... 10 more
Caused by: arc.util.ArcRuntimeException: Unable to read file for extraction: libarcarm64.so
	at arc.util.SharedLibraryLoader.readFile(Unknown Source)
	at arc.util.SharedLibraryLoader.loadFile(Unknown Source)
	... 13 more

```
