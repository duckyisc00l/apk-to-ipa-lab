SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to My Expenses' -> nothing changed
- tap '100% Private & Local-First Per' -> nothing changed
- tap 'First things first' -> nothing changed
- tap 'Your financial data stays excl' -> nothing changed
- tap 'your device' -> nothing changed
- tap 'storage (WebDAV, Nextcloud, Dr' -> nothing changed
- tap 'Dropbox)' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 11.1 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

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
I/ColorResLoaderCreator: Table created, length: 1568
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at r8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.d0.f(Unknown Source)
	at r8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.g8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.o8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "help". This can cause unintended behaviour, please use unique keys for every preference.
I/ColorResLoaderCreator: Table created, length: 1568
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at r8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.d0.f(Unknown Source)
	at r8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.g8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.o8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)
	at lab.droid.Droid.guard(Droid.java:391)
	at lab.droid.Droid.create(Droid.java:220)
	at lab.droid.Droid$10.run(Droid.java:214)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget org_totschnig_myexpenses_widget_TemplateWidget-small drawn 510x510 px, 1 place(s) to tap, in 38 ms
droid: widget org_totschnig_myexpenses_widget_BudgetWidget-small drawn 510x510 px, 1 place(s) to tap, in 15 ms
droid: widget org_totschnig_myexpenses_widget_TemplateWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 31 ms
droid: widget org_totschnig_myexpenses_widget_AccountWidget-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget org_totschnig_myexpenses_widget_TemplateWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget org_totschnig_myexpenses_widget_BudgetWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget org_totschnig_myexpenses_widget_BudgetWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 41 ms
droid: widget org_totschnig_myexpenses_widget_AccountWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget org_totschnig_myexpenses_widget_AccountWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
D/ProfileInstaller: Installing profile for org.totschnig.myexpenses
```
