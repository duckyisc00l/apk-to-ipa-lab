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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.01 ms, 2 views measured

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
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
	at eu.faircode.email.ApplicationEx.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Log.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	... 1 more

droid-crash: start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Helper
	at eu.faircode.email.ActivityMain.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$9.run(Droid.java:136)
	... 4 more
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Helper.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	... 1 more

D/ProfileInstaller: Installing profile for eu.faircode.email
```
