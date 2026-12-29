SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Timers' -> nothing changed
- tap 'Statistics' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'Pomodoro' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 4.8 ms, 362 views measured
- one-view relayout: 0.55 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 5.2 ms, worst 36.5 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.razeeman.util.simpletimetracker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 5 widget provider(s) drawing their iPhone widgets
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-small drawn 510x510 px, 1 place(s) to tap, in 36 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-small drawn 510x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 28 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 58 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-small drawn 510x510 px, 2 place(s) to tap, in 11 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 43 ms
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 51 ms
D/ProfileInstaller: Installing profile for com.razeeman.util.simpletimetracker
```
