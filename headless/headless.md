SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 295 views measured
- one-view relayout: 0.40 ms, 99 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language ja (731 texts; phone: [ja-JP])
droid: locale ja_JP
droid: start org.fossify.calendar density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-small drawn 510x510 px, 1 place(s) to tap, in 220 ms
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 32 ms
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 53 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-small drawn 510x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 28 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 47 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-small drawn 510x510 px, 44 place(s) to tap, in 102 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-medium drawn 1092x510 px, 44 place(s) to tap, in 48 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-large drawn 1092x1146 px, 44 place(s) to tap, in 68 ms
D/ProfileInstaller: Installing profile for org.fossify.calendar
```
