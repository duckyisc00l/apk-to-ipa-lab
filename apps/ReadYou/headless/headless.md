SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.ash.reader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/RLog: onCreate: androidx.profileinstaller.ProfileInstallerInitializer$Result@7bd69e82
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 6f2aa2bc-6030-4f38-8654-9dff62069b29Job ID 0
D/WM-GreedyScheduler: Starting work for 6f2aa2bc-6030-4f38-8654-9dff62069b29
D/WM-SystemJobScheduler: Scheduling work ID 7d1755cf-273d-4e66-b4b1-5a282163fc80Job ID 1
D/WM-GreedyScheduler: Starting work for 7d1755cf-273d-4e66-b4b1-5a282163fc80
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6f2aa2bc-6030-4f38-8654-9dff62069b29, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 2ef547c4-91e3-457c-bb37-ca721f296f8bJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 62c4fb96-0a2a-4cbb-9ee9-f0a78d290aa6Job ID 3
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7d1755cf-273d-4e66-b4b1-5a282163fc80, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/RLog: parseDynamicColor: none
E/RLog: parseDynamicColor: Index: 1, Size: 1
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: n80
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s60
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s70
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: white
E/RLog: parseDynamicColor: Index: 1, Size: 1
I/RLog: parseDynamicColor: none
E/RLog: parseDynamicColor: Index: 1, Size: 1
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: n80
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: s40
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s60
I/RLog: parseDynamicColor: s50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s70
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: nv40
I/RLog: parseDynamicColor: white
E/RLog: parseDynamicColor: Index: 1, Size: 1
E/SVGAndroidRenderer: ClipPath reference '#clip0_7447_23936' not found
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6f2aa2bc-6030-4f38-8654-9dff62069b29, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7d1755cf-273d-4e66-b4b1-5a282163fc80, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.SyncWorker
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=6f2aa2bc-6030-4f38-8654-9dff62069b29, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=7d1755cf-273d-4e66-b4b1-5a282163fc80, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7d1755cf-273d-4e66-b4b1-5a282163fc80, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor 7d1755cf-273d-4e66-b4b1-5a282163fc80 executed; reschedule = false
D/WM-SystemJobService: 7d1755cf-273d-4e66-b4b1-5a282163fc80 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 7d1755cf-273d-4e66-b4b1-5a282163fc80
D/WM-SystemJobScheduler: Scheduling work ID 54bdb4c1-3f4e-47ba-bf08-5372354969c5Job ID 4
D/WM-GreedyScheduler: Starting work for 54bdb4c1-3f4e-47ba-bf08-5372354969c5
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=54bdb4c1-3f4e-47ba-bf08-5372354969c5, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=54bdb4c1-3f4e-47ba-bf08-5372354969c5, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.ReaderWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6f2aa2bc-6030-4f38-8654-9dff62069b29, tags={ me.ash.reader.domain.service.SyncWorker,SYNC_TAG,ONETIME_WORK_TAG } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=54bdb4c1-3f4e-47ba-bf08-5372354969c5, generation=0) is already enqueued for processing
D/WM-Processor: Processor 6f2aa2bc-6030-4f38-8654-9dff62069b29 executed; reschedule = false
D/WM-SystemJobService: 6f2aa2bc-6030-4f38-8654-9dff62069b29 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 6f2aa2bc-6030-4f38-8654-9dff62069b29
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=54bdb4c1-3f4e-47ba-bf08-5372354969c5, tags={ me.ash.reader.domain.service.ReaderWorker,READER_TAG,ONETIME_WORK_TAG } ]
I/WM-WorkerWrapper: Setting status to enqueued for 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f
D/WM-Processor: Processor 54bdb4c1-3f4e-47ba-bf08-5372354969c5 executed; reschedule = false
D/WM-SystemJobService: 54bdb4c1-3f4e-47ba-bf08-5372354969c5 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 54bdb4c1-3f4e-47ba-bf08-5372354969c5
D/WM-SystemJobScheduler: Scheduling work ID 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2fJob ID 5
D/WM-GreedyScheduler: Starting work for 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f executed; reschedule = false
D/WM-SystemJobService: 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 5fc5d7f6-9fc7-49ea-bb42-3ea8e04b2c2f
D/ProfileInstaller: Installing profile for me.ash.reader
```
