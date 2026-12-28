SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.view.Window.setEnterTransition()
- android.view.Window.setExitTransition()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.5 ms, 29 views measured
- one-view relayout: 0.89 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.gsantner.markor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.Window.setEnterTransition()
droid-missing: android.view.Window.setExitTransition()
D/net.gsantner.markor.activity.MainActivity: Child fragments null in onSaveInstanceState()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Main View has been selected.
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget other_writeily_widget_WrMarkorWidgetProvider-small drawn 510x510 px, 5 place(s) to tap, in 99 ms
droid: widget other_writeily_widget_WrMarkorWidgetProvider-medium drawn 1092x510 px, 5 place(s) to tap, in 52 ms
droid: widget other_writeily_widget_WrMarkorWidgetProvider-large drawn 1092x1146 px, 5 place(s) to tap, in 81 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 83 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 36 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 48 ms
D/ProfileInstaller: Installing profile for net.gsantner.markor
```
