SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 16 views measured
- one-view relayout: 0.75 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.nextcloud.deck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 58 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
D/ProfileInstaller: Installing profile for it.niedermann.nextcloud.deck
```
