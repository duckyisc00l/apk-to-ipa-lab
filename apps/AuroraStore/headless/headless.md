SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- dalvik.system.BaseDexClassLoader.<init>
- dalvik.system.PathClassLoader.<init>

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime

## Exploring (taps on the app's screens)
- tap 'About' -> opened a dialog
- tap 'Learn more about Aurora Store' -> opened a dialog
- tap 'FAQs' -> the screen changed
- tap 'Have questions? Find out the a' -> nothing changed
- tap 'Source code' -> the screen changed
- tap 'Find out what's inside' -> nothing changed
- tap 'Learn how Aurora Store uses yo' -> the screen changed
- tap 'Disclaimer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/POLICY.md
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/DISCLAIMER.md

## Log (last 200 lines)
```
droid: start com.aurora.store density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HttpClient: Proxy is disabled
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: dalvik.system.BaseDexClassLoader.<init>
droid-missing: dalvik.system.PathClassLoader.<init>
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at nk3.a(Unknown Source)
	at com.aurora.store.AuroraApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.ClassNotFoundException: dalvik.system.VMRuntime
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 6 more

I/MigrationReceiver: No need to run migrations
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for com.aurora.store
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/POLICY.md
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/DISCLAIMER.md
```
