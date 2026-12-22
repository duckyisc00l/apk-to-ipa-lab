SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.Window.setEnterTransition()
- android.view.Window.setExitTransition()

## Exploring (taps on the app's screens)
- tap 'Main View' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'View' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Notebook is the folder that Ma' -> nothing changed
- tap 'folder of your files.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 29 views measured
- one-view relayout: 0.61 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 4.3 ms, worst 13.5 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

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
droid: widget other_writeily_widget_WrMarkorWidgetProvider-small drawn 510x510 px, 5 place(s) to tap, in 65 ms
droid: widget other_writeily_widget_WrMarkorWidgetProvider-medium drawn 1092x510 px, 5 place(s) to tap, in 36 ms
droid: widget other_writeily_widget_WrMarkorWidgetProvider-large drawn 1092x1146 px, 5 place(s) to tap, in 47 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 58 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 15 ms
droid: widget net_gsantner_markor_widget_TodoWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 41 ms
D/ProfileInstaller: Installing profile for net.gsantner.markor
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Main View has been deselected.
D/Log: AppIntroBaseFragm: Slide View has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```
