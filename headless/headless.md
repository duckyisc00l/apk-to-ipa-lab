SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- NativeActivity: ANativeActivity_onCreate in libmain.so (the app's native code isn't in this build)

## App errors (first line of each)
- droid-crash: start com.github.m374lx.alexvsbus.NativeLoader: java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.04 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.m374lx.alexvsbus density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: NativeActivity: ANativeActivity_onCreate in libmain.so (the app's native code isn't in this build)
droid-crash: start com.github.m374lx.alexvsbus.NativeLoader: java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.github.m374lx.alexvsbus.NativeLoader.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:81)
	at lab.droid.Droid$10.run(Droid.java:176)
	at lab.droid.Droid.guard(Droid.java:320)
	at lab.droid.Droid.create(Droid.java:160)
	at lab.droid.Droid$9.run(Droid.java:154)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:42)

```
