SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'SD Maid SE manages files, apps' -> nothing changed
- tap 'Gain storage space by cleaning' -> nothing changed
- tap 'Continue' -> the screen changed
- tap 'SD Maid has no ads and does no' -> nothing changed
- tap 'data.' -> nothing changed
- tap 'let you know if a newer versio' -> the screen changed
- tap 'available.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.09 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.4 ms, worst 85.8 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID ce01deb4-7452-462e-ab65-7dfa5414ba81Job ID 0
D/WM-GreedyScheduler: Starting work for ce01deb4-7452-462e-ab65-7dfa5414ba81
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ce01deb4-7452-462e-ab65-7dfa5414ba81, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 4fd23cd5-b43f-4779-8daa-2a9781c77a1aJob ID 1
D/WM-GreedyScheduler: Starting work for 4fd23cd5-b43f-4779-8daa-2a9781c77a1a
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4fd23cd5-b43f-4779-8daa-2a9781c77a1a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID a6d4df9f-f6dd-4fe1-a82a-7bd50ec59f60Job ID 2
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 17c42776-3a8c-4dc5-a596-31540f239540Job ID 3
D/WM-GreedyScheduler: Starting work for 17c42776-3a8c-4dc5-a596-31540f239540
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=17c42776-3a8c-4dc5-a596-31540f239540, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 6c711db5-362f-41a1-8853-caa298402904Job ID 4
D/WM-GreedyScheduler: Starting work for 6c711db5-362f-41a1-8853-caa298402904
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6c711db5-362f-41a1-8853-caa298402904, generation=0)
W/LOTTIE: Lottie doesn't support expressions.
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [IK arm.png]
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [Exposure]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ce01deb4-7452-462e-ab65-7dfa5414ba81, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4fd23cd5-b43f-4779-8daa-2a9781c77a1a, generation=0)
D/WM-WorkerWrapper: Starting work for eu.darken.sdmse.stats.core.SpaceMonitorWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=17c42776-3a8c-4dc5-a596-31540f239540, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6c711db5-362f-41a1-8853-caa298402904, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=ce01deb4-7452-462e-ab65-7dfa5414ba81, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=4fd23cd5-b43f-4779-8daa-2a9781c77a1a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=17c42776-3a8c-4dc5-a596-31540f239540, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=6c711db5-362f-41a1-8853-caa298402904, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ce01deb4-7452-462e-ab65-7dfa5414ba81, tags={ eu.darken.sdmse.stats.core.SpaceMonitorWorker } ]
D/WM-Processor: Processor ce01deb4-7452-462e-ab65-7dfa5414ba81 executed; reschedule = false
D/WM-SystemJobService: ce01deb4-7452-462e-ab65-7dfa5414ba81 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID ce01deb4-7452-462e-ab65-7dfa5414ba81
D/WM-SystemJobScheduler: Scheduling work ID ce01deb4-7452-462e-ab65-7dfa5414ba81Job ID 0
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 35 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 34 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 48 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 16 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 29 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 61 ms
D/ProfileInstaller: Installing profile for eu.darken.sdmse
```
