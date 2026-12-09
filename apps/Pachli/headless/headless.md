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
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start app.pachli density 3.0 screen 1170x2289
droid: application class app.pachli.PachliApplication failed: java.lang.NoClassDefFoundError: dagger/hilt/android/internal/managers/ApplicationComponentManager
droid: provider com.canhub.cropper.CropFileProvider not created: java.lang.ClassNotFoundException: com.canhub.cropper.CropFileProvider
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start app.pachli.feature.intentrouter.IntentRouterActivity: java.lang.RuntimeException: can't create activity app.pachli.feature.intentrouter.IntentRouterActivity
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ClassNotFoundException: app.pachli.feature.intentrouter.IntentRouterActivity
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more

```
