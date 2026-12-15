SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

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
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID cf9f89d4-5de7-422b-b11e-a492f4d313dfJob ID 0
D/WM-GreedyScheduler: Starting work for cf9f89d4-5de7-422b-b11e-a492f4d313df
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cf9f89d4-5de7-422b-b11e-a492f4d313df, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
W/LOTTIE: Lottie doesn't support expressions.
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [IK arm.png]
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [Exposure]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cf9f89d4-5de7-422b-b11e-a492f4d313df, generation=0)
D/WM-WorkerWrapper: Starting work for eu.darken.sdmse.stats.core.SpaceMonitorWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=cf9f89d4-5de7-422b-b11e-a492f4d313df, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cf9f89d4-5de7-422b-b11e-a492f4d313df, tags={ eu.darken.sdmse.stats.core.SpaceMonitorWorker } ]
D/WM-Processor: Processor cf9f89d4-5de7-422b-b11e-a492f4d313df executed; reschedule = false
D/WM-SystemJobService: cf9f89d4-5de7-422b-b11e-a492f4d313df executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID cf9f89d4-5de7-422b-b11e-a492f4d313df
D/WM-SystemJobScheduler: Scheduling work ID cf9f89d4-5de7-422b-b11e-a492f4d313dfJob ID 0
D/ProfileInstaller: Installing profile for eu.darken.sdmse
```
