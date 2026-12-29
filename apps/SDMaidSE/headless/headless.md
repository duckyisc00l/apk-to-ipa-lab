SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 6.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID eaaee251-c788-43ed-a11f-1c424d92fcc4Job ID 0
D/WM-GreedyScheduler: Starting work for eaaee251-c788-43ed-a11f-1c424d92fcc4
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=eaaee251-c788-43ed-a11f-1c424d92fcc4, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ab41727e-d546-4d48-b247-738c5aca2570Job ID 1
D/WM-GreedyScheduler: Starting work for ab41727e-d546-4d48-b247-738c5aca2570
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ab41727e-d546-4d48-b247-738c5aca2570, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID c0482974-5726-4098-9058-8bfafed4dcb9Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 46133310-ba13-46b8-9d1e-87e00a30b52aJob ID 3
D/WM-GreedyScheduler: Starting work for 46133310-ba13-46b8-9d1e-87e00a30b52a
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=46133310-ba13-46b8-9d1e-87e00a30b52a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 9e060cc4-871a-4ec3-9e2c-0770c08f4167Job ID 4
D/WM-GreedyScheduler: Starting work for 9e060cc4-871a-4ec3-9e2c-0770c08f4167
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9e060cc4-871a-4ec3-9e2c-0770c08f4167, generation=0)
W/LOTTIE: Lottie doesn't support expressions.
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [IK arm.png]
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [Exposure]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=eaaee251-c788-43ed-a11f-1c424d92fcc4, generation=0)
D/WM-WorkerWrapper: Starting work for eu.darken.sdmse.stats.core.SpaceMonitorWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ab41727e-d546-4d48-b247-738c5aca2570, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=46133310-ba13-46b8-9d1e-87e00a30b52a, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9e060cc4-871a-4ec3-9e2c-0770c08f4167, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=eaaee251-c788-43ed-a11f-1c424d92fcc4, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=ab41727e-d546-4d48-b247-738c5aca2570, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=46133310-ba13-46b8-9d1e-87e00a30b52a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=9e060cc4-871a-4ec3-9e2c-0770c08f4167, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=eaaee251-c788-43ed-a11f-1c424d92fcc4, tags={ eu.darken.sdmse.stats.core.SpaceMonitorWorker } ]
D/WM-Processor: Processor eaaee251-c788-43ed-a11f-1c424d92fcc4 executed; reschedule = false
D/WM-SystemJobService: eaaee251-c788-43ed-a11f-1c424d92fcc4 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID eaaee251-c788-43ed-a11f-1c424d92fcc4
D/WM-SystemJobScheduler: Scheduling work ID eaaee251-c788-43ed-a11f-1c424d92fcc4Job ID 0
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 57 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget eu_darken_sdmse_widget_SdmHomeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
D/ProfileInstaller: Installing profile for eu.darken.sdmse
```
