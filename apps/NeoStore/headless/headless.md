SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Personalization' -> nothing changed
- tap 'Language' -> opened a dialog
- tap 'System' -> opened a dialog
- tap 'Theme' -> opened a dialog
- tap 'Dynamic System' -> opened a dialog
- tap 'Default tab' -> opened a dialog
- tap 'Latest' -> opened a dialog
- tap 'Layout' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 11.6 ms, worst 1095.3 ms over 8 taps
- frame rate after taps: 54.4 fps (67 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.fdroid density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 44 definitions in 0.388 ms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Cache: Deleting file /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data/no_backup/androidx.work.workdb.lck
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data/no_backup
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/InstallQueue: Queue health check completed. Queued packages: 0, Processing: false, Current task: null
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/InstallQueue: Queue health check completed. Queued packages: 0, Processing: false, Current task: null
D/WM-SystemJobScheduler: Scheduling work ID fc92b727-6fbb-467b-ad65-eb563cf97ece (com.machiav3lli.fdroid.manager.work.BatchSyncWorker), Job ID 0
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/InstallUtils: Found 0 install tasks to verify and re-enqueue
D/ProfileInstaller: Installing profile for com.machiav3lli.fdroid
```
