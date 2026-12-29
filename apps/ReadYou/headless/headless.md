SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (18 views measured)
- idle main thread: longest task 44 ms, 4 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.5 ms, worst 14.5 ms over 1 taps
- frame rate after taps: 52.0 fps (12 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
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
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=10495250-0c7a-4b08-a891-1ac076d84ac4, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.SyncWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=fb5cb357-c972-4055-9808-062437b9dae3, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=10495250-0c7a-4b08-a891-1ac076d84ac4, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=fb5cb357-c972-4055-9808-062437b9dae3, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID e1232a1d-bce5-4a35-9042-c7e69574e1aeJob ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e1232a1d-bce5-4a35-9042-c7e69574e1ae, generation=0)
D/WM-GreedyScheduler: Starting work for e1232a1d-bce5-4a35-9042-c7e69574e1ae
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e1232a1d-bce5-4a35-9042-c7e69574e1ae, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e1232a1d-bce5-4a35-9042-c7e69574e1ae, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 53ffee4d-bbef-4d7a-96d4-6ceee20d3614Job ID 5
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID a14d3de7-0d72-464b-893b-1a72de6190a5Job ID 6
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a14d3de7-0d72-464b-893b-1a72de6190a5, generation=0)
D/WM-GreedyScheduler: Starting work for a14d3de7-0d72-464b-893b-1a72de6190a5
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a14d3de7-0d72-464b-893b-1a72de6190a5, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=a14d3de7-0d72-464b-893b-1a72de6190a5, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID b0ee2b87-4c3c-4166-832b-550c92293524Job ID 7
D/WM-GreedyScheduler: Starting work for b0ee2b87-4c3c-4166-832b-550c92293524
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b0ee2b87-4c3c-4166-832b-550c92293524, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b0ee2b87-4c3c-4166-832b-550c92293524, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=b0ee2b87-4c3c-4166-832b-550c92293524, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID e971c06a-c507-4a74-9963-e8222a9ca8ecJob ID 8
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e971c06a-c507-4a74-9963-e8222a9ca8ec, generation=0)
D/WM-GreedyScheduler: Starting work for e971c06a-c507-4a74-9963-e8222a9ca8ec
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e971c06a-c507-4a74-9963-e8222a9ca8ec, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e971c06a-c507-4a74-9963-e8222a9ca8ec, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 31eda600-8ebf-4c5a-8957-3d3744943c93Job ID 9
D/WM-GreedyScheduler: Starting work for 31eda600-8ebf-4c5a-8957-3d3744943c93
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=31eda600-8ebf-4c5a-8957-3d3744943c93, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=31eda600-8ebf-4c5a-8957-3d3744943c93, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=31eda600-8ebf-4c5a-8957-3d3744943c93, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID a60e6f32-9ad1-4aee-9369-faf0a8d5af39Job ID 10
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a60e6f32-9ad1-4aee-9369-faf0a8d5af39, generation=0)
D/WM-GreedyScheduler: Starting work for a60e6f32-9ad1-4aee-9369-faf0a8d5af39
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a60e6f32-9ad1-4aee-9369-faf0a8d5af39, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=a60e6f32-9ad1-4aee-9369-faf0a8d5af39, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=fb5cb357-c972-4055-9808-062437b9dae3, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
D/WM-Processor: Processor fb5cb357-c972-4055-9808-062437b9dae3 executed; reschedule = false
D/WM-SystemJobService: fb5cb357-c972-4055-9808-062437b9dae3 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID fb5cb357-c972-4055-9808-062437b9dae3
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
D/WM-SystemJobScheduler: Scheduling work ID e45f17e6-166f-4be5-a069-3e6e2228e558Job ID 11
D/WM-GreedyScheduler: Starting work for e45f17e6-166f-4be5-a069-3e6e2228e558
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e45f17e6-166f-4be5-a069-3e6e2228e558, generation=0)
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 87 ms
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e45f17e6-166f-4be5-a069-3e6e2228e558, generation=0)
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.ReaderWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=10495250-0c7a-4b08-a891-1ac076d84ac4, tags={ me.ash.reader.domain.service.SyncWorker,SYNC_TAG,ONETIME_WORK_TAG } ]
droid: 2 widget provider(s) drawing their iPhone widgets
D/WM-Processor: Work WorkGenerationalId(workSpecId=e45f17e6-166f-4be5-a069-3e6e2228e558, generation=0) is already enqueued for processing
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 46 ms
D/WM-Processor: Processor 10495250-0c7a-4b08-a891-1ac076d84ac4 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 10495250-0c7a-4b08-a891-1ac076d84ac4
D/WM-SystemJobService: 10495250-0c7a-4b08-a891-1ac076d84ac4 executed on JobScheduler
D/WM-StopWorkRunnable: StopWorkRunnable for 10495250-0c7a-4b08-a891-1ac076d84ac4; Processor.stopWork = false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e45f17e6-166f-4be5-a069-3e6e2228e558, tags={ me.ash.reader.domain.service.ReaderWorker,READER_TAG,ONETIME_WORK_TAG } ]
I/WM-WorkerWrapper: Setting status to enqueued for aecb01b1-ff57-4ff7-998c-a93c2c7242bd
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
D/WM-Processor: Processor e45f17e6-166f-4be5-a069-3e6e2228e558 executed; reschedule = false
D/WM-SystemJobService: e45f17e6-166f-4be5-a069-3e6e2228e558 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e45f17e6-166f-4be5-a069-3e6e2228e558
D/WM-SystemJobScheduler: Scheduling work ID aecb01b1-ff57-4ff7-998c-a93c2c7242bdJob ID 12
D/WM-GreedyScheduler: Starting work for aecb01b1-ff57-4ff7-998c-a93c2c7242bd
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=aecb01b1-ff57-4ff7-998c-a93c2c7242bd, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=aecb01b1-ff57-4ff7-998c-a93c2c7242bd, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=aecb01b1-ff57-4ff7-998c-a93c2c7242bd, generation=0) is already enqueued for processing
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 24 ms
D/WM-WorkerWrapper: Starting work for me.ash.reader.domain.service.WidgetUpdateWorker
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=aecb01b1-ff57-4ff7-998c-a93c2c7242bd, tags={ me.ash.reader.domain.service.WidgetUpdateWorker } ]
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
D/WM-Processor: Processor aecb01b1-ff57-4ff7-998c-a93c2c7242bd executed; reschedule = false
D/WM-SystemJobService: aecb01b1-ff57-4ff7-998c-a93c2c7242bd executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID aecb01b1-ff57-4ff7-998c-a93c2c7242bd
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 16 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 32 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 108 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 17 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleListWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 15 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 26 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 14 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
D/ProfileInstaller: Installing profile for me.ash.reader
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 38 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget me_ash_reader_ui_widget_ArticleCardWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
```
