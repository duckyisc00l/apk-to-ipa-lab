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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start app.organicmaps.SplashActivity: java.lang.NullPointerException: Cannot invoke "app.organicmaps.sdk.display.DisplayManager.isCarDisplayUsed()" because the return value of "app.organicmaps.MwmApplication.getDisplayManager()" is null

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.18 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start app.organicmaps density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LogsManager: Logging started
I/MwmApplication: (main) Initializing application
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no organicmaps in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at app.organicmaps.sdk.OrganicMaps.<clinit>(Unknown Source)
	at app.organicmaps.MwmApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: start app.organicmaps.SplashActivity: java.lang.NullPointerException: Cannot invoke "app.organicmaps.sdk.display.DisplayManager.isCarDisplayUsed()" because the return value of "app.organicmaps.MwmApplication.getDisplayManager()" is null
	at app.organicmaps.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget app_organicmaps_widget_TrackRecordingWidget-small drawn 510x510 px, 2 place(s) to tap, in 50 ms
droid: widget app_organicmaps_widget_TrackRecordingWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 24 ms
droid: widget app_organicmaps_widget_TrackRecordingWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 85 ms
D/ProfileInstaller: Installing profile for app.organicmaps
```
