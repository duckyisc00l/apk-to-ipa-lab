SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.Activity.getSplashScreen()
- android.webkit.WebView.getCurrentWebViewPackage()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.homeassistant.companion.android.minimal density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HomeAssistantApplication: Running 2026.11.1-minimal on SDK 34
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.app.Activity.getSplashScreen()
droid-crash: start io.homeassistant.companion.android.launch.LaunchActivity: java.lang.NullPointerException: Cannot invoke "android.window.SplashScreen.setOnExitAnimationListener(android.window.SplashScreen$OnExitAnimationListener)" because "<parameter1>" is null
	at androidx.core.util.HalfKt$$ExternalSyntheticApiModelOutline0.m(Unknown Source)
	at androidx.core.splashscreen.SplashScreen$Impl31.setOnExitAnimationListener(Unknown Source)
	at androidx.core.splashscreen.SplashScreen.setOnExitAnimationListener(Unknown Source)
	at io.homeassistant.companion.android.launch.LaunchActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.webkit.WebView.getCurrentWebViewPackage()
D/HomeAssistantApplication: Current webview package null and version null
D/ProfileInstaller: Installing profile for io.homeassistant.companion.android.minimal
```
