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
droid: start dev.patrickgold.florisboard density 3.0 screen 1170x2289
droid: application class dev.patrickgold.florisboard.FlorisApplication failed: java.lang.UnsatisfiedLinkError: no fl_native in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start dev.patrickgold.florisboard.app.FlorisAppActivity: java.lang.RuntimeException: can't create activity dev.patrickgold.florisboard.app.FlorisAppActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NullPointerException
	at dev.patrickgold.florisboard.FlorisApplicationKt.florisApplication(Unknown Source)
	at dev.patrickgold.florisboard.FlorisApplicationKt.appContext(Unknown Source)
	at dev.patrickgold.florisboard.app.FlorisAppActivity.<init>(Unknown Source)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.ReflectAccess.newInstance(ReflectAccess.java:128)
	at java.base/jdk.internal.reflect.ReflectionFactory.newInstance(ReflectionFactory.java:347)
	at java.base/java.lang.Class.newInstance(Class.java:647)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more

D/ProfileInstaller: Installing profile for dev.patrickgold.florisboard
```
