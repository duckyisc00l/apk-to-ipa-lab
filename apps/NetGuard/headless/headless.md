SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running
- droid-crash: start eu.faircode.netguard.ActivityMain: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.netguard.Util

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.faircode.netguard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: the app asked to quit (System.exit(1)); an iPhone app can't quit itself, so it keeps running
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start eu.faircode.netguard.ActivityMain: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.netguard.Util
	at eu.faircode.netguard.ActivityMain.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception lab.droid.AppQuit: the app asked to quit (System.exit(1)) [in thread "main"]

droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget eu_faircode_netguard_WidgetMain-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget eu_faircode_netguard_WidgetMain-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget eu_faircode_netguard_WidgetMain-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget eu_faircode_netguard_WidgetLockdown-small drawn 510x510 px, 1 place(s) to tap, in 19 ms
droid: widget eu_faircode_netguard_WidgetLockdown-medium drawn 1092x510 px, 1 place(s) to tap, in 13 ms
droid: widget eu_faircode_netguard_WidgetLockdown-large drawn 1092x1146 px, 1 place(s) to tap, in 53 ms
D/ProfileInstaller: Installing profile for eu.faircode.netguard
```
