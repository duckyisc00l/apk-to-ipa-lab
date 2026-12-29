SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: splash screen exit: java.lang.NoSuchMethodError: 'org.threeten.bp.Instant android.window.SplashScreenView.getIconAnimationStart()'

## Exploring (taps on the app's screens)
- tap 'Grocy for Android' -> the screen changed
- tap 'Next' -> the screen changed
- tap 'Intuitive design' -> nothing changed
- tap 'Open and consume with one swipe' -> nothing changed
- tap 'Previous' -> the screen changed
- tap 'Self-hosted grocery management' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 39 views measured
- one-view relayout: 0.13 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 4.8 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start xyz.zedler.patrick.grocy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ColorResLoaderCreator: Table created, length: 9900
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(Unknown Source)
	at com.google.android.material.color.HarmonizedColors.applyToContextIfAvailable(Unknown Source)
	at xyz.zedler.patrick.grocy.util.UiUtil.setTheme(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.MainActivity.onCreate(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

I/ColorResLoaderCreator: Table created, length: 11376
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at com.google.android.material.color.ResourcesLoaderUtils.addResourcesLoaderToContext(Unknown Source)
	at com.google.android.material.color.HarmonizedColors.applyToContextIfAvailable(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.MainActivity.onCreate(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.SplashActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

droid: Conscrypt replaced by the platform TLS
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: splash screen exit: java.lang.NoSuchMethodError: 'org.threeten.bp.Instant android.window.SplashScreenView.getIconAnimationStart()'
	at xyz.zedler.patrick.grocy.activity.SplashActivity$$ExternalSyntheticAPIConversion0.m(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.SplashActivity.$r8$lambda$TeGrPagpGLLqLV8_P5GqGkGUhXY(Unknown Source)
	at xyz.zedler.patrick.grocy.activity.SplashActivity$$ExternalSyntheticLambda1.onSplashScreenExit(Unknown Source)
	at android.app.Activity$4$1$1.run(Activity.java:357)
	at lab.droid.Droid.guard(Droid.java:467)
	at android.app.Activity$4$1.run(Activity.java:357)
	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:158)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:133)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

D/ProfileInstaller: Installing profile for xyz.zedler.patrick.grocy
```
