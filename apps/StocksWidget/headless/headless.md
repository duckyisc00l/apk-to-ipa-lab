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
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Exploring (taps on the app's screens)
- tap 'Last fetch: 15:50' -> the screen changed
- tap 'Next fetch: 16:05' -> opened a dialog
- tap 'MSFT' -> opened a menu or pop-up
- tap 'Microsoft Corporation' -> nothing changed
- tap '$428.25' -> nothing changed
- tap '+0.06' -> nothing changed
- tap '+0.01%' -> nothing changed
- tap '14:43' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.09 ms, 7 views measured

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
D/StocksProvider: Scheduled next refresh reason=regular delayMs=900001 at=2026-12-15T16:05:43.262Z
D/WM-SystemJobScheduler: Scheduling work ID 50f768c3-1178-4545-b4f6-0c518930d2c1Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID f3793d2d-804a-42fe-b9f4-b899db1f3257Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 1add0804-267b-41ad-9cc3-d9bbbd4c776bJob ID 2
D/WM-GreedyScheduler: Starting work for 1add0804-267b-41ad-9cc3-d9bbbd4c776b
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=1add0804-267b-41ad-9cc3-d9bbbd4c776b, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
E/c: [StocksApi] Yahoo quote fetch failed with code 401
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
E/c: [StocksApi] Yahoo quote fetch failed with code 401
droid-missing: android.graphics.RenderNode.setRenderEffect()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1add0804-267b-41ad-9cc3-d9bbbd4c776b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=1add0804-267b-41ad-9cc3-d9bbbd4c776b, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.github.premnirmal.ticker.portfolio.CleanupWorker
D/CleanupWorker: Cleanup success
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1add0804-267b-41ad-9cc3-d9bbbd4c776b, tags={ com.github.premnirmal.ticker.portfolio.CleanupWorker,CleanupWorker_Periodic } ]
D/WM-Processor: s 1add0804-267b-41ad-9cc3-d9bbbd4c776b executed; reschedule = false
D/WM-SystemJobService: 1add0804-267b-41ad-9cc3-d9bbbd4c776b executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 1add0804-267b-41ad-9cc3-d9bbbd4c776b
D/WM-SystemJobScheduler: Scheduling work ID 1add0804-267b-41ad-9cc3-d9bbbd4c776bJob ID 2
D/f: NotificationsHandler enqueueDailySummaryNotification 2026-12-15T17:00:44.428Z delay:4200000ms
D/AlarmScheduler: enqueueDailySummaryNotification delay:4200000ms
D/AlarmScheduler: Scheduled for 15 minutes
D/StocksProvider: Scheduled next refresh reason=fetch_success delayMs=900000 at=2026-12-15T16:05:44.433Z
D/WM-Processor: Processor cancelling 50f768c3-1178-4545-b4f6-0c518930d2c1
D/WM-Processor: WorkerWrapper could not be found for 50f768c3-1178-4545-b4f6-0c518930d2c1
D/WM-GreedyScheduler: Cancelling work ID 50f768c3-1178-4545-b4f6-0c518930d2c1
D/StocksProvider$fetch: Fetch succeeded stocks=5
D/WM-SystemJobScheduler: Scheduling work ID dc85f70c-90e9-4207-b13a-82854c16802fJob ID 3
D/StocksProvider$fetch: Fetch succeeded stocks=5
droid-missing: android.graphics.RuntimeShader.<init>
droid-missing: android.graphics.RuntimeShader.setFloatUniform()
D/U: [StocksApi] getStocks: requesting 100 symbols
D/U: [StocksApi] getStocks: requesting 100 symbols
D/ProfileInstaller: Installing profile for com.github.premnirmal.tickerwidget
```
