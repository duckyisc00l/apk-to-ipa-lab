SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.graphics.RenderNode.setRenderEffect()
- android.graphics.RuntimeShader.<init>
- android.graphics.RuntimeShader.setFloatUniform()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.11 ms, 7 views measured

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
D/AlarmScheduler: Scheduled for 870 minutes
D/StocksProvider: Scheduled next refresh reason=regular delayMs=52200000 at=2026-12-10T09:30:10.564Z
D/WM-SystemJobScheduler: Scheduling work ID b7ffb85a-7735-4f0e-9c89-256a7ac59308Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 3bbec0e1-6ade-4d10-9448-e3dc57a0918bJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebfJob ID 2
D/WM-GreedyScheduler: Starting work for 2adac2d2-4111-4eca-a37f-135b0f9a2ebf
D/WM-Processor: s: processing WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/P: [NewsProvider] initCache: prefetching market news + trending stocks
D/StocksProvider$fetch: Starting fetch allowScheduling=false tickers=5
D/U: [StocksApi] getStocks: requesting 5 symbols
E/c: [StocksApi] Yahoo quote fetch failed with code 401
E/c: [StocksApi] Yahoo quote fetch failed with code 401
droid-missing: android.graphics.RenderNode.setRenderEffect()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0)
D/WM-WorkerWrapper: Starting work for com.github.premnirmal.ticker.portfolio.CleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, generation=0) is already enqueued for processing
D/CleanupWorker: Cleanup success
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2adac2d2-4111-4eca-a37f-135b0f9a2ebf, tags={ com.github.premnirmal.ticker.portfolio.CleanupWorker,CleanupWorker_Periodic } ]
D/WM-Processor: s 2adac2d2-4111-4eca-a37f-135b0f9a2ebf executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebf
D/WM-SystemJobService: 2adac2d2-4111-4eca-a37f-135b0f9a2ebf executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 2adac2d2-4111-4eca-a37f-135b0f9a2ebfJob ID 2
D/WM-StopWorkRunnable: StopWorkRunnable for 2adac2d2-4111-4eca-a37f-135b0f9a2ebf; Processor.stopWork = false
D/StocksProvider$fetch: Fetch succeeded stocks=5
D/AlarmScheduler: Scheduled for 870 minutes
D/StocksProvider: Scheduled next refresh reason=fetch_success delayMs=52200000 at=2026-12-10T09:30:11.707Z
D/WM-Processor: Processor cancelling b7ffb85a-7735-4f0e-9c89-256a7ac59308
D/WM-Processor: WorkerWrapper could not be found for b7ffb85a-7735-4f0e-9c89-256a7ac59308
D/WM-GreedyScheduler: Cancelling work ID b7ffb85a-7735-4f0e-9c89-256a7ac59308
D/StocksProvider$fetch: Fetch succeeded stocks=5
D/WM-SystemJobScheduler: Scheduling work ID ab1203cb-cd4c-4efc-b304-eb9673acda4bJob ID 3
droid-missing: android.graphics.RuntimeShader.<init>
droid-missing: android.graphics.RuntimeShader.setFloatUniform()
D/U: [StocksApi] getStocks: requesting 100 symbols
D/U: [StocksApi] getStocks: requesting 100 symbols
D/ProfileInstaller: Installing profile for com.github.premnirmal.tickerwidget
```
