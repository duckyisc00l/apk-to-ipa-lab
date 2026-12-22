SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Droid-ify' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'Explore' -> nothing changed
- tap 'All apps' -> the screen changed
- tap 'No available apps' -> nothing changed
- tap 'F-Droid' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 10 ms, 0 over 16 ms
- full relayout: 1.6 ms, 49 views measured
- one-view relayout: 0.19 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 6.8 ms, worst 11.7 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)
- notify Downloading: Downloading reproducibility logs
- notify Downloading: Downloading reproducibility logs

## Log (last 200 lines)
```
droid: start com.looker.droidify density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/CleanUpWorker: Periodic work enqueued with duration: 12h
D/WM-SystemJobScheduler: Scheduling work ID e66d8289-9884-47c6-9d57-af067935f53cJob ID 0
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting work for e66d8289-9884-47c6-9d57-af067935f53c
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e66d8289-9884-47c6-9d57-af067935f53c, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e66d8289-9884-47c6-9d57-af067935f53c, generation=0)
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.CleanUpWorker
I/CleanUpWorker: doWork: Started Cleanup
D/WM-SystemJobScheduler: Scheduling work ID 76ab516a-c605-43e2-935e-ddc1cc4c7634Job ID 1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=76ab516a-c605-43e2-935e-ddc1cc4c7634, generation=0)
D/WM-GreedyScheduler: Starting work for 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-SystemJobScheduler: Scheduling work ID d8aa6181-2b38-461c-b407-82a17879436aJob ID 2
D/WM-GreedyScheduler: Starting work for d8aa6181-2b38-461c-b407-82a17879436a
D/WM-Processor: Work WorkGenerationalId(workSpecId=e66d8289-9884-47c6-9d57-af067935f53c, generation=0) is already enqueued for processing
D/WM-Processor: Processor cancelling 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-Processor: WorkerWrapper could not be found for 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-GreedyScheduler: Cancelling work ID 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d8aa6181-2b38-461c-b407-82a17879436a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81Job ID 3
D/WM-GreedyScheduler: Starting work for dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81
D/WM-Processor: Processor cancelling d8aa6181-2b38-461c-b407-82a17879436a
D/WM-Processor: WorkerWrapper could not be found for d8aa6181-2b38-461c-b407-82a17879436a
D/WM-GreedyScheduler: Cancelling work ID d8aa6181-2b38-461c-b407-82a17879436a
D/WM-SystemJobScheduler: Scheduling work ID 801c3c65-91e9-4c2f-9d39-bb108434b667Job ID 4
D/WM-GreedyScheduler: Starting work for 801c3c65-91e9-4c2f-9d39-bb108434b667
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e66d8289-9884-47c6-9d57-af067935f53c, tags={ com.looker.droidify.work.CleanUpWorker } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=801c3c65-91e9-4c2f-9d39-bb108434b667, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=76ab516a-c605-43e2-935e-ddc1cc4c7634, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=76ab516a-c605-43e2-935e-ddc1cc4c7634, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=d8aa6181-2b38-461c-b407-82a17879436a, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 76ab516a-c605-43e2-935e-ddc1cc4c7634; Processor.stopWork = false
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=d8aa6181-2b38-461c-b407-82a17879436a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for d8aa6181-2b38-461c-b407-82a17879436a; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=801c3c65-91e9-4c2f-9d39-bb108434b667, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=801c3c65-91e9-4c2f-9d39-bb108434b667, generation=0) is already enqueued for processing
D/WM-Processor: Processor e66d8289-9884-47c6-9d57-af067935f53c executed; reschedule = false
D/WM-SystemJobService: e66d8289-9884-47c6-9d57-af067935f53c executed on JobScheduler
D/WM-SystemJobService: 76ab516a-c605-43e2-935e-ddc1cc4c7634 executed on JobScheduler
D/WM-SystemJobService: 76ab516a-c605-43e2-935e-ddc1cc4c7634 executed on JobScheduler
D/WM-SystemJobService: d8aa6181-2b38-461c-b407-82a17879436a executed on JobScheduler
D/WM-SystemJobService: d8aa6181-2b38-461c-b407-82a17879436a executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.RBLogWorker
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.DownloadStatsWorker
D/WM-GreedyScheduler: Cancelling work ID e66d8289-9884-47c6-9d57-af067935f53c
D/DownloadStatsWorker: Fetching 25 monthly files
I/DownloadStatsWorker: Downloading 2024-12.json
I/DownloadStatsWorker: Downloading 2025-01.json
D/WM-SystemJobScheduler: Scheduling work ID e66d8289-9884-47c6-9d57-af067935f53cJob ID 0
D/WM-GreedyScheduler: Cancelling work ID 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-GreedyScheduler: Cancelling work ID 76ab516a-c605-43e2-935e-ddc1cc4c7634
D/WM-GreedyScheduler: Cancelling work ID d8aa6181-2b38-461c-b407-82a17879436a
D/WM-GreedyScheduler: Cancelling work ID d8aa6181-2b38-461c-b407-82a17879436a
I/WM-Processor: Moving WorkSpec (801c3c65-91e9-4c2f-9d39-bb108434b667) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 801c3c65-91e9-4c2f-9d39-bb108434b667, notificationType :1)
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 801c3c65-91e9-4c2f-9d39-bb108434b667, notificationType :1)
I/DownloadStatsWorker: Downloaded 2024-12.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9777")
I/DownloadStatsWorker: Processing 2024-12.json
D/DownloadStatsWorker: Processed updated file: 2024-12.json
I/DownloadStatsWorker: Downloading 2025-02.json
I/DownloadStatsWorker: Downloaded 2025-01.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c17")
I/DownloadStatsWorker: Processing 2025-01.json
D/DownloadStatsWorker: Processed updated file: 2025-01.json
I/DownloadStatsWorker: Downloading 2025-03.json
I/DownloadStatsWorker: Downloaded 2025-02.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c71")
I/DownloadStatsWorker: Processing 2025-02.json
D/DownloadStatsWorker: Processed updated file: 2025-02.json
I/DownloadStatsWorker: Downloading 2025-04.json
I/DownloadStatsWorker: Downloaded 2025-03.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-a266")
I/DownloadStatsWorker: Processing 2025-03.json
D/DownloadStatsWorker: Processed updated file: 2025-03.json
I/DownloadStatsWorker: Downloading 2025-05.json
I/DownloadStatsWorker: Downloaded 2025-04.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a36b")
I/DownloadStatsWorker: Processing 2025-04.json
I/DownloadStatsWorker: Downloaded 2025-05.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a5d5")
I/DownloadStatsWorker: Processing 2025-05.json
D/DownloadStatsWorker: Processed updated file: 2025-04.json
I/DownloadStatsWorker: Downloading 2025-06.json
D/DownloadStatsWorker: Processed updated file: 2025-05.json
I/DownloadStatsWorker: Downloading 2025-07.json
I/WM-Processor: Moving WorkSpec (dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
I/DownloadStatsWorker: Downloaded 2025-06.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a59c")
I/DownloadStatsWorker: Processing 2025-06.json
I/DownloadStatsWorker: Downloaded 2025-07.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a739")
I/DownloadStatsWorker: Processing 2025-07.json
D/DownloadStatsWorker: Processed updated file: 2025-06.json
I/DownloadStatsWorker: Downloading 2025-08.json
D/DownloadStatsWorker: Processed updated file: 2025-07.json
I/DownloadStatsWorker: Downloading 2025-09.json
I/DownloadStatsWorker: Downloaded 2025-08.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a767")
I/DownloadStatsWorker: Processing 2025-08.json
I/DownloadStatsWorker: Downloaded 2025-09.json with Success(statusCode=200, lastModified=Wed Oct 29 23:00:13 UTC 2025, etag="69029c7d-a574")
I/DownloadStatsWorker: Processing 2025-09.json
I/RBLogWorker: Fetched, parsed and saved RB Logs from https://apt.izzysoft.de/fdroid/rbtlogs/izzy.json
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, tags={ com.looker.droidify.work.RBLogWorker } ]
D/WM-Processor: Processor dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81
D/WM-SystemJobService: dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81 executed on JobScheduler
D/WM-SystemFgDispatcher: Removing Notification (id: 5, workSpecId: WorkGenerationalId(workSpecId=dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81, generation=0), notificationType: 1
D/WM-StopWorkRunnable: StopWorkRunnable for dd9a0b6b-7c3b-4a43-8c97-1844ca31ea81; Processor.stopWork = false
D/DownloadStatsWorker: Processed updated file: 2025-08.json
I/DownloadStatsWorker: Downloading 2025-10.json
D/DownloadStatsWorker: Processed updated file: 2025-09.json
I/DownloadStatsWorker: Downloading 2025-11.json
I/DownloadStatsWorker: Downloaded 2025-10.json with Success(statusCode=200, lastModified=Thu Dec 04 23:00:10 UTC 2025, etag="6932127a-a5f1")
I/DownloadStatsWorker: Processing 2025-10.json
I/DownloadStatsWorker: Downloaded 2025-11.json with Success(statusCode=200, lastModified=Mon Dec 08 23:00:16 UTC 2025, etag="69375880-a462")
I/DownloadStatsWorker: Processing 2025-11.json
D/DownloadStatsWorker: Processed updated file: 2025-10.json
I/DownloadStatsWorker: Downloading 2025-12.json
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{64d43929 id 7f0801f5}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{64d43929 id 7f0801f5}
D/DownloadStatsWorker: Processed updated file: 2025-11.json
I/DownloadStatsWorker: Downloading 2026-01.json
I/DownloadStatsWorker: Downloaded 2025-12.json with Success(statusCode=200, lastModified=Mon Jan 05 23:00:11 UTC 2026, etag="695c427b-a1e9")
I/DownloadStatsWorker: Processing 2025-12.json
I/DownloadStatsWorker: Downloaded 2026-01.json with Success(statusCode=200, lastModified=Wed Feb 04 23:01:06 UTC 2026, etag="6983cfb2-a324")
I/DownloadStatsWorker: Processing 2026-01.json
D/DownloadStatsWorker: Processed updated file: 2025-12.json
I/DownloadStatsWorker: Downloading 2026-02.json
D/DownloadStatsWorker: Processed updated file: 2026-01.json
I/DownloadStatsWorker: Downloading 2026-03.json
I/DownloadStatsWorker: Downloaded 2026-02.json with Success(statusCode=200, lastModified=Tue Mar 03 23:00:21 UTC 2026, etag="69a76805-a746")
I/DownloadStatsWorker: Processing 2026-02.json
I/DownloadStatsWorker: Downloaded 2026-03.json with Success(statusCode=200, lastModified=Fri Apr 10 22:01:20 UTC 2026, etag="69d97330-aa65")
I/DownloadStatsWorker: Processing 2026-03.json
D/DownloadStatsWorker: Processed updated file: 2026-02.json
I/DownloadStatsWorker: Downloading 2026-04.json
D/DownloadStatsWorker: Processed updated file: 2026-03.json
I/DownloadStatsWorker: Downloading 2026-05.json
I/DownloadStatsWorker: Downloaded 2026-04.json with Success(statusCode=200, lastModified=Mon May 04 22:02:56 UTC 2026, etag="69f91790-ac07")
I/DownloadStatsWorker: Processing 2026-04.json
I/DownloadStatsWorker: Downloaded 2026-05.json with Success(statusCode=200, lastModified=Mon Jun 08 22:00:29 UTC 2026, etag="6a273b7d-abe1")
I/DownloadStatsWorker: Processing 2026-05.json
D/DownloadStatsWorker: Processed updated file: 2026-04.json
I/DownloadStatsWorker: Downloading 2026-06.json
D/DownloadStatsWorker: Processed updated file: 2026-05.json
I/DownloadStatsWorker: Downloading 2026-07.json
I/DownloadStatsWorker: Downloaded 2026-06.json with Success(statusCode=200, lastModified=Mon Jul 06 22:01:20 UTC 2026, etag="6a4c25b0-af47")
I/DownloadStatsWorker: Processing 2026-06.json
D/DownloadStatsWorker: Processed updated file: 2026-06.json
I/DownloadStatsWorker: Downloading 2026-08.json
I/DownloadStatsWorker: Downloaded 2026-07.json with Success(statusCode=200, lastModified=Mon Aug 03 22:00:44 UTC 2026, etag="6a710f8c-b02a")
I/DownloadStatsWorker: Processing 2026-07.json
I/DownloadStatsWorker: Downloaded 2026-08.json with Success(statusCode=200, lastModified=Mon Sep 07 22:00:51 UTC 2026, etag="6a9f3413-afa6")
I/DownloadStatsWorker: Processing 2026-08.json
D/DownloadStatsWorker: Processed updated file: 2026-07.json
I/DownloadStatsWorker: Downloading 2026-09.json
D/DownloadStatsWorker: Processed updated file: 2026-08.json
I/DownloadStatsWorker: Downloading 2026-10.json
I/DownloadStatsWorker: Downloaded 2026-09.json with Success(statusCode=200, lastModified=Mon Oct 05 22:01:24 UTC 2026, etag="6ac41e34-aff4")
I/DownloadStatsWorker: Processing 2026-09.json
I/DownloadStatsWorker: Downloaded 2026-10.json with Success(statusCode=200, lastModified=Fri Nov 06 23:01:20 UTC 2026, etag="6aee5c40-b09b")
I/DownloadStatsWorker: Processing 2026-10.json
D/DownloadStatsWorker: Processed updated file: 2026-09.json
I/DownloadStatsWorker: Downloading 2026-11.json
D/DownloadStatsWorker: Processed updated file: 2026-10.json
I/DownloadStatsWorker: Downloading 2026-12.json
I/DownloadStatsWorker: Downloaded 2026-11.json with Success(statusCode=200, lastModified=Mon Dec 07 23:00:39 UTC 2026, etag="6b173a97-b21b")
I/DownloadStatsWorker: Processing 2026-11.json
D/DownloadStatsWorker: Processed updated file: 2026-11.json
I/DownloadStatsWorker: Downloaded 2026-12.json with Success(statusCode=200, lastModified=Mon Dec 21 23:00:29 UTC 2026, etag="6b29af8d-af8b")
I/DownloadStatsWorker: Processing 2026-12.json
D/DownloadStatsWorker: Processed updated file: 2026-12.json
I/DownloadStatsWorker: Successfully processed download stats monthly files
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=801c3c65-91e9-4c2f-9d39-bb108434b667, tags={ com.looker.droidify.work.DownloadStatsWorker } ]
I/WM-SystemFgDispatcher: Stopping foreground service
D/WM-SystemFgService: Shutting down.
D/WM-Processor: Processor 801c3c65-91e9-4c2f-9d39-bb108434b667 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 801c3c65-91e9-4c2f-9d39-bb108434b667
D/WM-SystemJobService: 801c3c65-91e9-4c2f-9d39-bb108434b667 executed on JobScheduler
```
