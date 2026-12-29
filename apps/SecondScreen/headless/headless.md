SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.Window.setDecorCaptionShade()

## App errors (first line of each)
- droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" is null

## Exploring (taps on the app's screens)
- tap 'SecondScreen' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 22 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 0.5 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.secondscreen.free density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/HiddenApiBypass: setHiddenApiExemptions
java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at org.lsposed.hiddenapibypass.i.b(Unknown Source)
	at com.farmerbb.secondscreen.SecondScreenApplication.onCreate(Unknown Source)
	at lab.droid.Droid$8.run(Droid.java:220)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.boot(Droid.java:220)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:70)
Caused by: java.lang.ClassNotFoundException: dalvik.system.VMRuntime
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 7 more

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.Window.setDecorCaptionShade()
droid-crash: AsyncTask.doInBackground: java.lang.NullPointerException: Cannot read field "activityInfo" because the return value of "android.content.pm.PackageManager.resolveActivity(android.content.Intent, int)" is null
	at j0.c.doInBackground(Unknown Source)
	at android.os.AsyncTask$1.call(AsyncTask.java:18)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for com.farmerbb.secondscreen.free
```
