SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Change view' -> opened a dialog
- tap 'Settings' -> opened SettingsActivity
- tap 'Go to previous month' -> the screen changed
- tap 'December' -> opened a dialog
- tap 'Go to next month' -> the screen changed
- tap '29 November' -> the screen changed
- tap 'Go to previous day' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 295 views measured
- one-view relayout: 0.30 ms, 99 views measured

## Speed on the bench (taps)
- tap response: median 10.2 ms, worst 92.3 ms over 8 taps
- frame rate after taps: 59.6 fps (5 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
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
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-small drawn 510x510 px, 1 place(s) to tap, in 54 ms
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 27 ms
droid: widget org_fossify_calendar_helpers_MyWidgetDateProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 58 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-small drawn 510x510 px, 0 place(s) to tap, in 25 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 28 ms
droid: widget org_fossify_calendar_helpers_MyWidgetListProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 57 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-small drawn 510x510 px, 44 place(s) to tap, in 80 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-medium drawn 1092x510 px, 44 place(s) to tap, in 45 ms
droid: widget org_fossify_calendar_helpers_MyWidgetMonthlyProvider-large drawn 1092x1146 px, 44 place(s) to tap, in 64 ms
D/ProfileInstaller: Installing profile for org.fossify.calendar
droid: focus wg{5bd82fed id 7f09052a}
droid: focus wg{5bd82fed id 7f09052a}
droid: focus wg{5bd82fed id 7f09052a}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```
