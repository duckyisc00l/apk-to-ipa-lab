SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'No torrents' -> opened a dialog
- tap 'Add torrent' -> opened a menu or pop-up
- tap 'Pause all' -> nothing changed
- tap 'Resume all' -> nothing changed
- tap 'Select or add a torrent' -> nothing changed
- tap 'Torrents' -> nothing changed
- tap 'RSS' -> the screen changed
- tap 'Refresh' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 164 views measured
- one-view relayout: 0.23 ms, 31 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 43.7 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- notify Session error: Error: Operation not supported, code 95

## Log (last 200 lines)
```
droid: start org.proninyaroslav.libretorrent density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for org.proninyaroslav.libretorrent, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/TorrentService: Start TorrentService
I/TorrentSession: Peer fingerprint: -Lr4110-
I/TorrentSession: User agent: LibreTorrent 4.1.1
headless: notification Session error / Error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
E/TorrentSession: Session error: Operation not supported, code 95
I/TorrentStreamServer: Start TorrentStreamServer
W/Chip: Do not set the background; Chip manages its own background drawable.
D/ProfileInstaller: Installing profile for org.proninyaroslav.libretorrent
I/FloatingActionButton: Setting a custom background is not supported.
D/WM-SystemJobScheduler: Scheduling work ID e6d15d35-b8f1-4cac-a356-de172e5ae861Job ID 0
D/WM-GreedyScheduler: Starting work for e6d15d35-b8f1-4cac-a356-de172e5ae861
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e6d15d35-b8f1-4cac-a356-de172e5ae861, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e6d15d35-b8f1-4cac-a356-de172e5ae861, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e6d15d35-b8f1-4cac-a356-de172e5ae861, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.proninyaroslav.libretorrent.service.FeedFetcherWorker
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e6d15d35-b8f1-4cac-a356-de172e5ae861, tags={ org.proninyaroslav.libretorrent.service.FeedFetcherWorker } ]
D/WM-Processor: Processor e6d15d35-b8f1-4cac-a356-de172e5ae861 executed; reschedule = false
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/WM-SystemJobService: e6d15d35-b8f1-4cac-a356-de172e5ae861 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e6d15d35-b8f1-4cac-a356-de172e5ae861
```
