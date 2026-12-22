SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Notally' -> nothing changed
- tap 'Open navigation drawer' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 49 views measured
- one-view relayout: 0.11 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 30.1 ms, worst 30.1 ms over 2 taps
- frame rate after taps: 59.7 fps (1 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.omgodse.notally density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d135a518-a9f9-496b-a5bb-b492de31c5e5, tags={ com.omgodse.notally.AutoBackupWorker } ]
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget com_omgodse_notally_widget_WidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 36 ms
droid: widget com_omgodse_notally_widget_WidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget com_omgodse_notally_widget_WidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
