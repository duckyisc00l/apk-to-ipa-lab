SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.graphics.RenderNode.setRenderEffect()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Exploring (taps on the app's screens)
- tap 'Last fetch: 13:56' -> the screen changed
- tap 'Next fetch: 14:11' -> opened a dialog
- tap 'Today Stocks' -> nothing changed
- tap 'Watchlist' -> the screen changed
- tap 'Trending' -> the screen changed
- tap 'Widgets' -> nothing changed
- tap 'News' -> nothing changed
- tap 'ASTS' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.06 ms, 7 views measured

## Speed on the bench (taps)
- tap response: median 23.4 ms, worst 60.3 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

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
D/f: NotificationsHandler enqueueDailySummaryNotification 2026-12-22T17:00:23.092Z delay:11039995ms
D/AlarmScheduler: enqueueDailySummaryNotification delay:11039995ms
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=regular delayMs=900002 at=2026-12-22T14:11:23.137Z
D/WM-SystemJobScheduler: Scheduling work ID d10291e7-4c49-49c5-8d0d-b3c0613237dcJob ID 0
D/WM-SystemJobScheduler: Scheduling work ID 3a1475d5-f084-4860-b065-18608fc9d035Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID ac391f3d-d623-4226-b513-ff370669a2f4Job ID 2
D/WM-GreedyScheduler: Starting work for ac391f3d-d623-4226-b513-ff370669a2f4
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=ac391f3d-d623-4226-b513-ff370669a2f4, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
droid-missing: android.graphics.RenderNode.setRenderEffect()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ac391f3d-d623-4226-b513-ff370669a2f4, generation=0)
D/WM-WorkerWrapper: Starting work for com.github.premnirmal.ticker.portfolio.CleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=ac391f3d-d623-4226-b513-ff370669a2f4, generation=0) is already enqueued for processing
D/CleanupWorker: Cleanup success
D/WM-SystemJobScheduler: Scheduling work ID d945ddea-f764-4600-852d-56e29c987353Job ID 3
D/WM-GreedyScheduler: Starting work for d945ddea-f764-4600-852d-56e29c987353
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ac391f3d-d623-4226-b513-ff370669a2f4, tags={ com.github.premnirmal.ticker.portfolio.CleanupWorker,CleanupWorker_Periodic } ]
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=d945ddea-f764-4600-852d-56e29c987353, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d945ddea-f764-4600-852d-56e29c987353, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ac391f3d-d623-4226-b513-ff370669a2f4Job ID 2
D/WM-Processor: s ac391f3d-d623-4226-b513-ff370669a2f4 executed; reschedule = false
D/WM-SystemJobService: ac391f3d-d623-4226-b513-ff370669a2f4 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 07fb98a4-d4d2-45c3-9b62-a721e46eb48aJob ID 4
D/WM-Processor: Work WorkGenerationalId(workSpecId=d945ddea-f764-4600-852d-56e29c987353, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID ac391f3d-d623-4226-b513-ff370669a2f4
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID ce8e8fd2-b3de-4c9b-ad56-abc33266a3d2Job ID 5
D/WM-GreedyScheduler: Starting work for ce8e8fd2-b3de-4c9b-ad56-abc33266a3d2
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=ce8e8fd2-b3de-4c9b-ad56-abc33266a3d2, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ce8e8fd2-b3de-4c9b-ad56-abc33266a3d2, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ce8e8fd2-b3de-4c9b-ad56-abc33266a3d2, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 9aa95fd6-9277-4e7a-8faf-8bbf3325a799Job ID 6
D/WM-GreedyScheduler: Starting work for 9aa95fd6-9277-4e7a-8faf-8bbf3325a799
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=9aa95fd6-9277-4e7a-8faf-8bbf3325a799, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9aa95fd6-9277-4e7a-8faf-8bbf3325a799, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9aa95fd6-9277-4e7a-8faf-8bbf3325a799, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
E/c: [StocksApi] Yahoo quote fetch failed with code 401
E/c: [StocksApi] Yahoo quote fetch failed with code 401
droid: widget com_github_premnirmal_ticker_widget_StockWidget-small drawn 510x510 px, 0 place(s) to tap, in 32 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget com_github_premnirmal_ticker_widget_StockWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 13 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-small drawn 510x510 px, 0 place(s) to tap, in 5 ms
D/StocksProvider$fetch: Fetch succeeded stocks=5
D/f: NotificationsHandler enqueueDailySummaryNotification 2026-12-22T17:00:24.653Z delay:11040000ms
D/AlarmScheduler: enqueueDailySummaryNotification delay:11040000ms
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=fetch_success delayMs=900000 at=2026-12-22T14:11:24.655Z
D/WM-Processor: Processor cancelling d10291e7-4c49-49c5-8d0d-b3c0613237dc
D/WM-Processor: WorkerWrapper could not be found for d10291e7-4c49-49c5-8d0d-b3c0613237dc
D/WM-GreedyScheduler: Cancelling work ID d10291e7-4c49-49c5-8d0d-b3c0613237dc
D/WM-SystemJobScheduler: Scheduling work ID c8627e4a-d616-4efa-ada9-ca9a10f83896Job ID 7
D/StocksProvider$fetch: Fetch succeeded stocks=5
droid: widget com_github_premnirmal_ticker_widget_StockWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget com_github_premnirmal_ticker_widget_StockWidget-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid-missing: android.graphics.RuntimeShader.<init>
droid-missing: android.graphics.RuntimeShader.setFloatUniform()
D/U: [StocksApi] getStocks: requesting 100 symbols
D/U: [StocksApi] getStocks: requesting 100 symbols
D/ProfileInstaller: Installing profile for com.github.premnirmal.tickerwidget
I/NavController: Ignoring popBackStack to route Trending as it was not found on the current back stack
```
