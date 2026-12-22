SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.RemoteViews.setColorStateListAttr()

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
- droid-crash: start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.faircode.email density 3.0 screen 1170x2289
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Log.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
	at eu.faircode.email.ApplicationEx.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Log.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	... 2 more

droid-crash: start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain
	at lab.droid.Droid$11.run(Droid.java:196)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Helper
	at eu.faircode.email.ActivityMain.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$11.run(Droid.java:195)
	... 5 more
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Helper.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	... 1 more

droid: receiver eu.faircode.email.Widget: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Helper
droid: receiver eu.faircode.email.WidgetUnified: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Helper
droid: 3 widget provider(s) drawing their iPhone widgets
droid: receiver eu.faircode.email.Widget: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Widget
droid: receiver eu.faircode.email.WidgetUnified: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.WidgetUnified
droid-missing: android.widget.RemoteViews.setColorStateListAttr()
droid: widget drawing (no widget placed yet) eu.faircode.email.WidgetSync: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
D/ProfileInstaller: Installing profile for eu.faircode.email
```
