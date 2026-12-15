SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Theme' -> nothing changed
- tap 'System default' -> nothing changed
- tap 'Font size' -> nothing changed
- tap 'Transaction list' -> nothing changed
- tap 'My Expenses adapts to your preference' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Your data stays in your hands' -> nothing changed
- tap 'Experimental' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 4.6 ms, 153 views measured
- one-view relayout: 1.81 ms, 59 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.totschnig.myexpenses density 3.0 screen 1170x2289
I/a: ACRA is enabled for org.totschnig.myexpenses, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ColorResLoaderCreator: Table created, length: 1576
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at w8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.c0.a(Unknown Source)
	at w8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.q7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.y7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "help". This can cause unintended behaviour, please use unique keys for every preference.
I/ColorResLoaderCreator: Table created, length: 1576
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at w8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.c0.a(Unknown Source)
	at w8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.q7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.y7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
droid-missing: drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)
D/ProfileInstaller: Installing profile for org.totschnig.myexpenses
```
