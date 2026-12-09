SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.appwidget.AppWidgetHostView.getDefaultPaddingForWidget()
- system service launcherapps
- android.content.pm.LauncherApps$Callback.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ch.deletescape.lawnchair density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Launcher: LauncherAppState inited
droid-missing: android.appwidget.AppWidgetHostView.getDefaultPaddingForWidget()
droid-missing: system service launcherapps
droid-missing: android.content.pm.LauncherApps$Callback.<init>
droid-crash: start ch.deletescape.lawnchair.Launcher: java.lang.NullPointerException: Cannot invoke "android.content.pm.LauncherApps.registerCallback(android.content.pm.LauncherApps$Callback)" because "this.mLauncherApps" is null
	at ch.deletescape.lawnchair.compat.LauncherAppsCompatVL.addOnAppsChangedCallback(Unknown Source)
	at ch.deletescape.lawnchair.LauncherAppState.<init>(Unknown Source)
	at ch.deletescape.lawnchair.LauncherAppState.getInstance(Unknown Source)
	at ch.deletescape.lawnchair.Launcher.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
