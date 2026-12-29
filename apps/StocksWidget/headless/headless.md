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
- android.graphics.RenderNode.setRenderEffect()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Exploring (taps on the app's screens)
- tap 'Last fetch: 11:18' -> opened a dialog
- tap 'Next fetch: 11:33' -> nothing changed
- tap 'Today Stocks' -> nothing changed
- tap 'Watchlist' -> the screen changed
- tap 'Trending' -> the screen changed
- tap 'Widgets' -> nothing changed
- tap 'News' -> nothing changed
- tap 'KO' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.07 ms, 7 views measured

## Speed on the bench (taps)
- tap response: median 5.7 ms, worst 14.1 ms over 8 taps
- frame rate after taps: 59.7 fps (4 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.premnirmal.tickerwidget density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/StocksProvider$fetch: Starting fetch allowScheduling=true tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=regular delayMs=900001 at=2026-12-29T11:33:05.136Z
D/WM-SystemJobScheduler: Scheduling work ID 79cb544a-085d-4665-b27b-cc5abdbc3f12Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID c0004779-3d2a-4333-9bbb-c277ba0afb8cJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1583a52e-7c76-4881-9763-3a07b5e317afJob ID 2
D/WM-GreedyScheduler: Starting work for 1583a52e-7c76-4881-9763-3a07b5e317af
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=1583a52e-7c76-4881-9763-3a07b5e317af, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
E/c: [StocksApi] Yahoo quote fetch failed with code 401
E/c: [StocksApi] Yahoo quote fetch failed with code 401
droid-missing: android.graphics.RenderNode.setRenderEffect()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1583a52e-7c76-4881-9763-3a07b5e317af, generation=0)
D/WM-WorkerWrapper: Starting work for com.github.premnirmal.ticker.portfolio.CleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=1583a52e-7c76-4881-9763-3a07b5e317af, generation=0) is already enqueued for processing
D/CleanupWorker: Cleanup success
D/WM-SystemJobScheduler: Scheduling work ID eef9e56c-8a49-42b9-9b14-acd97414ff95Job ID 3
D/WM-GreedyScheduler: Starting work for eef9e56c-8a49-42b9-9b14-acd97414ff95
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=eef9e56c-8a49-42b9-9b14-acd97414ff95, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID a5895dc9-bfe0-4aa4-8388-c2b8f3f158f8Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=eef9e56c-8a49-42b9-9b14-acd97414ff95, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/f: NotificationsHandler enqueueDailySummaryNotification 2026-12-29T17:00:06.219Z delay:20520000ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1583a52e-7c76-4881-9763-3a07b5e317af, tags={ com.github.premnirmal.ticker.portfolio.CleanupWorker,CleanupWorker_Periodic } ]
D/AlarmScheduler: enqueueDailySummaryNotification delay:20520000ms
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=fetch_success delayMs=900000 at=2026-12-29T11:33:06.222Z
D/WM-Processor: Work WorkGenerationalId(workSpecId=eef9e56c-8a49-42b9-9b14-acd97414ff95, generation=0) is already enqueued for processing
D/WM-Processor: s 1583a52e-7c76-4881-9763-3a07b5e317af executed; reschedule = false
D/WM-SystemJobService: 1583a52e-7c76-4881-9763-3a07b5e317af executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 1583a52e-7c76-4881-9763-3a07b5e317afJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 13d6a70e-fadb-434d-aa42-8eaabbe68483Job ID 5
D/WM-GreedyScheduler: Starting work for 13d6a70e-fadb-434d-aa42-8eaabbe68483
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=13d6a70e-fadb-434d-aa42-8eaabbe68483, generation=0)
D/WM-Processor: Processor cancelling 79cb544a-085d-4665-b27b-cc5abdbc3f12
D/WM-Processor: WorkerWrapper could not be found for 79cb544a-085d-4665-b27b-cc5abdbc3f12
D/WM-GreedyScheduler: Cancelling work ID 79cb544a-085d-4665-b27b-cc5abdbc3f12
D/WM-SystemJobScheduler: Scheduling work ID 534d033b-10c0-417a-83cc-c04306a69950Job ID 6
D/WM-GreedyScheduler: Cancelling work ID 1583a52e-7c76-4881-9763-3a07b5e317af
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=13d6a70e-fadb-434d-aa42-8eaabbe68483, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=13d6a70e-fadb-434d-aa42-8eaabbe68483, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID bedf03c5-afff-4281-8074-e2a33e77c883Job ID 7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bedf03c5-afff-4281-8074-e2a33e77c883, generation=0)
D/WM-GreedyScheduler: Starting work for bedf03c5-afff-4281-8074-e2a33e77c883
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=bedf03c5-afff-4281-8074-e2a33e77c883, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=bedf03c5-afff-4281-8074-e2a33e77c883, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/StocksProvider$fetch: Fetch succeeded stocks=5
D/StocksProvider$fetch: Fetch succeeded stocks=5
droid: 1 widget provider(s) drawing their iPhone widgets
D/U: [StocksApi] getStocks: requesting 100 symbols
D/U: [StocksApi] getStocks: requesting 100 symbols
droid: widget com_github_premnirmal_ticker_widget_StockWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 49 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid-missing: android.graphics.RuntimeShader.<init>
droid-missing: android.graphics.RuntimeShader.setFloatUniform()
D/ProfileInstaller: Installing profile for com.github.premnirmal.tickerwidget
I/NavController: Ignoring popBackStack to route Trending as it was not found on the current back stack
```
