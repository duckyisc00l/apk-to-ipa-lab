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
- full relayout: 0.0 ms, 2 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.anuke.mindustry density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start mindustry.android.AndroidLauncher: java.lang.RuntimeException: can't create activity mindustry.android.AndroidLauncher
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more
Caused by: arc.util.ArcRuntimeException: Couldn't load shared library 'libarc64.so' for target: Linux, 64-bit
	at arc.util.SharedLibraryLoader.load(Unknown Source)
	at arc.util.ArcNativesLoader.load(Unknown Source)
	at arc.backend.android.AndroidApplication.<clinit>(Unknown Source)
	... 7 more
Caused by: arc.util.ArcRuntimeException: Unable to read file for extraction: libarc64.so
	at arc.util.SharedLibraryLoader.readFile(Unknown Source)
	at arc.util.SharedLibraryLoader.loadFile(Unknown Source)
	... 10 more

```
