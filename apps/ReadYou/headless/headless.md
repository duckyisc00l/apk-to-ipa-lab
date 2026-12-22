SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (21 views measured)
- idle main thread: longest task 37 ms, 3 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 21.3 ms, worst 21.3 ms over 1 taps
- frame rate after taps: 55.3 fps (7 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 875923da-d5e6-4a11-8a7d-5be8a7c25bddJob ID 8
D/WM-GreedyScheduler: Starting work for 875923da-d5e6-4a11-8a7d-5be8a7c25bdd
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=875923da-d5e6-4a11-8a7d-5be8a7c25bdd, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=875923da-d5e6-4a11-8a7d-5be8a7c25bdd, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=875923da-d5e6-4a11-8a7d-5be8a7c25bdd, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID b4bd5957-3897-4bdc-9be7-006411a4a273Job ID 9
D/WM-GreedyScheduler: Starting work for b4bd5957-3897-4bdc-9be7-006411a4a273
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b4bd5957-3897-4bdc-9be7-006411a4a273, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b4bd5957-3897-4bdc-9be7-006411a4a273, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=b4bd5957-3897-4bdc-9be7-006411a4a273, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f64397f3-4765-4f1e-97b9-42d8fe871790Job ID 10
D/WM-GreedyScheduler: Starting work for f64397f3-4765-4f1e-97b9-42d8fe871790
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f64397f3-4765-4f1e-97b9-42d8fe871790, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f64397f3-4765-4f1e-97b9-42d8fe871790, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f64397f3-4765-4f1e-97b9-42d8fe871790, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=70841842-faad-4077-919b-aab626848154, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor 70841842-faad-4077-919b-aab626848154 executed; reschedule = false
D/WM-SystemJobService: 70841842-faad-4077-919b-aab626848154 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 70841842-faad-4077-919b-aab626848154
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 52 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 25 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 20 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 102 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 23 ms
D/WM-SystemJobScheduler: Scheduling work ID dabaee79-3cdb-4ab6-8781-f8a410954c69Job ID 11
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dabaee79-3cdb-4ab6-8781-f8a410954c69, generation=0)
D/WM-GreedyScheduler: Starting work for dabaee79-3cdb-4ab6-8781-f8a410954c69
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=90022827-1b80-4345-b4f4-118c123ec972, tags={ me.ash.reader.domain.service.SyncWorker,SYNC_TAG,ONETIME_WORK_TAG } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=dabaee79-3cdb-4ab6-8781-f8a410954c69, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=dabaee79-3cdb-4ab6-8781-f8a410954c69, generation=0) is already enqueued for processing
D/WM-Processor: Processor 90022827-1b80-4345-b4f4-118c123ec972 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 90022827-1b80-4345-b4f4-118c123ec972
D/WM-SystemJobService: 90022827-1b80-4345-b4f4-118c123ec972 executed on JobScheduler
D/WM-StopWorkRunnable: StopWorkRunnable for 90022827-1b80-4345-b4f4-118c123ec972; Processor.stopWork = false
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.ReaderWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=dabaee79-3cdb-4ab6-8781-f8a410954c69, tags={ me.ash.reader.domain.service.ReaderWorker,READER_TAG,ONETIME_WORK_TAG } ]
I/WM-WorkerWrapper: Setting status to enqueued for bd5631d0-485f-4a2f-bdab-95570aa3dc7a
D/WM-Processor: Processor dabaee79-3cdb-4ab6-8781-f8a410954c69 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID dabaee79-3cdb-4ab6-8781-f8a410954c69
D/WM-SystemJobService: dabaee79-3cdb-4ab6-8781-f8a410954c69 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID bd5631d0-485f-4a2f-bdab-95570aa3dc7aJob ID 12
D/WM-GreedyScheduler: Starting work for bd5631d0-485f-4a2f-bdab-95570aa3dc7a
D/WM-StopWorkRunnable: StopWorkRunnable for dabaee79-3cdb-4ab6-8781-f8a410954c69; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bd5631d0-485f-4a2f-bdab-95570aa3dc7a, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bd5631d0-485f-4a2f-bdab-95570aa3dc7a, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=bd5631d0-485f-4a2f-bdab-95570aa3dc7a, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 31 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=bd5631d0-485f-4a2f-bdab-95570aa3dc7a, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor bd5631d0-485f-4a2f-bdab-95570aa3dc7a executed; reschedule = false
D/WM-SystemJobService: bd5631d0-485f-4a2f-bdab-95570aa3dc7a executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID bd5631d0-485f-4a2f-bdab-95570aa3dc7a
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 60 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 30 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 37 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 26 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 22 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
D/ProfileInstaller: Installing profile for me.ash.reader
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 27 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 37 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 37 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 36 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
```
