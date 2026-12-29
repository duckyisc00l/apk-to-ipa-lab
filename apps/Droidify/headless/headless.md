SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 49 views measured
- one-view relayout: 0.08 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 2.3 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)
- notify Downloading: Downloading reproducibility logs
- notify Downloading: Downloading reproducibility logs
- notify Couldn't sync F-Droid: Index couldn't be validated: index.jar must be signed by a single code signer
- notify Couldn't sync IzzyOnDroid F-Droid repository: Index couldn't be validated: index.jar must be signed by a single code signer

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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0176a679-92ae-4351-9e65-4a37afc26462Job ID 0
D/WM-GreedyScheduler: Starting work for 0176a679-92ae-4351-9e65-4a37afc26462
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0176a679-92ae-4351-9e65-4a37afc26462, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0176a679-92ae-4351-9e65-4a37afc26462, generation=0)
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.CleanUpWorker
I/CleanUpWorker: doWork: Started Cleanup
D/WM-SystemJobScheduler: Scheduling work ID a2dcb7f4-7e99-4b4c-8911-7c29b1d7089fJob ID 1
D/WM-GreedyScheduler: Starting work for a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-SystemJobScheduler: Scheduling work ID 2db1c3b0-cbd2-4c24-9a0c-731460bca385Job ID 2
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f, generation=0)
D/WM-GreedyScheduler: Starting work for 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-Processor: Work WorkGenerationalId(workSpecId=0176a679-92ae-4351-9e65-4a37afc26462, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2db1c3b0-cbd2-4c24-9a0c-731460bca385, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f, generation=0)
D/WM-Processor: Processor cancelling a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-Processor: WorkerWrapper interrupted for a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-GreedyScheduler: Cancelling work ID a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-SystemJobScheduler: Scheduling work ID 211d8969-e543-46fc-a0ae-34b7e5f4a657Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=211d8969-e543-46fc-a0ae-34b7e5f4a657, generation=0)
D/WM-GreedyScheduler: Starting work for 211d8969-e543-46fc-a0ae-34b7e5f4a657
D/WM-Processor: Processor cancelling 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-Processor: WorkerWrapper could not be found for 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-GreedyScheduler: Cancelling work ID 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-SystemJobScheduler: Scheduling work ID 2eeeda84-89f9-4978-931c-92dc11242718Job ID 4
D/WM-GreedyScheduler: Starting work for 2eeeda84-89f9-4978-931c-92dc11242718
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2eeeda84-89f9-4978-931c-92dc11242718, generation=0)
D/WM-SystemJobService: a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0176a679-92ae-4351-9e65-4a37afc26462, tags={ com.looker.droidify.work.CleanUpWorker } ]
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=2db1c3b0-cbd2-4c24-9a0c-731460bca385, generation=0)
D/WM-Processor: Processor 0176a679-92ae-4351-9e65-4a37afc26462 executed; reschedule = false
D/WM-SystemJobService: 0176a679-92ae-4351-9e65-4a37afc26462 executed on JobScheduler
D/WM-WorkerWrapper: Status for a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f is null ; not doing any work
D/WM-SystemJobService: 2db1c3b0-cbd2-4c24-9a0c-731460bca385 executed on JobScheduler
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=2db1c3b0-cbd2-4c24-9a0c-731460bca385, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=211d8969-e543-46fc-a0ae-34b7e5f4a657, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=211d8969-e543-46fc-a0ae-34b7e5f4a657, generation=0) is already enqueued for processing
D/WM-StopWorkRunnable: StopWorkRunnable for 2db1c3b0-cbd2-4c24-9a0c-731460bca385; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2eeeda84-89f9-4978-931c-92dc11242718, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=2eeeda84-89f9-4978-931c-92dc11242718, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-Processor: Processor a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f executed; reschedule = false
D/WM-SystemJobService: a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f executed on JobScheduler
D/WM-SystemJobService: 2db1c3b0-cbd2-4c24-9a0c-731460bca385 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 0176a679-92ae-4351-9e65-4a37afc26462Job ID 0
D/WM-GreedyScheduler: Cancelling work ID 0176a679-92ae-4351-9e65-4a37afc26462
D/WM-GreedyScheduler: Cancelling work ID 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.RBLogWorker
D/WM-GreedyScheduler: Cancelling work ID a2dcb7f4-7e99-4b4c-8911-7c29b1d7089f
D/WM-GreedyScheduler: Cancelling work ID 2db1c3b0-cbd2-4c24-9a0c-731460bca385
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.DownloadStatsWorker
I/WM-Processor: Moving WorkSpec (2eeeda84-89f9-4978-931c-92dc11242718) to the foreground
D/DownloadStatsWorker: Fetching 25 monthly files
I/DownloadStatsWorker: Downloading 2024-12.json
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 2eeeda84-89f9-4978-931c-92dc11242718, notificationType :1)
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: 2eeeda84-89f9-4978-931c-92dc11242718, notificationType :1)
I/DownloadStatsWorker: Downloading 2025-01.json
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
D/DownloadStatsWorker: Processed updated file: 2025-04.json
I/DownloadStatsWorker: Downloading 2025-06.json
I/DownloadStatsWorker: Downloaded 2025-05.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a5d5")
I/DownloadStatsWorker: Processing 2025-05.json
D/DownloadStatsWorker: Processed updated file: 2025-05.json
I/DownloadStatsWorker: Downloading 2025-07.json
I/DownloadStatsWorker: Downloaded 2025-06.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a59c")
I/DownloadStatsWorker: Processing 2025-06.json
D/DownloadStatsWorker: Processed updated file: 2025-06.json
I/DownloadStatsWorker: Downloading 2025-08.json
I/DownloadStatsWorker: Downloaded 2025-07.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a739")
I/DownloadStatsWorker: Processing 2025-07.json
D/DownloadStatsWorker: Processed updated file: 2025-07.json
I/DownloadStatsWorker: Downloading 2025-09.json
I/DownloadStatsWorker: Downloaded 2025-08.json with Success(statusCode=200, lastModified=Fri Oct 10 22:00:17 UTC 2025, etag="68e981f1-a767")
I/DownloadStatsWorker: Processing 2025-08.json
D/DownloadStatsWorker: Processed updated file: 2025-08.json
I/DownloadStatsWorker: Downloading 2025-10.json
I/DownloadStatsWorker: Downloaded 2025-09.json with Success(statusCode=200, lastModified=Wed Oct 29 23:00:13 UTC 2025, etag="69029c7d-a574")
I/DownloadStatsWorker: Processing 2025-09.json
D/DownloadStatsWorker: Processed updated file: 2025-09.json
I/DownloadStatsWorker: Downloading 2025-11.json
I/DownloadStatsWorker: Downloaded 2025-10.json with Success(statusCode=200, lastModified=Thu Dec 04 23:00:10 UTC 2025, etag="6932127a-a5f1")
I/DownloadStatsWorker: Processing 2025-10.json
D/DownloadStatsWorker: Processed updated file: 2025-10.json
I/DownloadStatsWorker: Downloading 2025-12.json
I/DownloadStatsWorker: Downloaded 2025-11.json with Success(statusCode=200, lastModified=Mon Dec 08 23:00:16 UTC 2025, etag="69375880-a462")
I/DownloadStatsWorker: Processing 2025-11.json
I/WM-Processor: Moving WorkSpec (211d8969-e543-46fc-a0ae-34b7e5f4a657) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: 211d8969-e543-46fc-a0ae-34b7e5f4a657, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: 211d8969-e543-46fc-a0ae-34b7e5f4a657, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
D/DownloadStatsWorker: Processed updated file: 2025-11.json
I/DownloadStatsWorker: Downloading 2026-01.json
I/DownloadStatsWorker: Downloaded 2025-12.json with Success(statusCode=200, lastModified=Mon Jan 05 23:00:11 UTC 2026, etag="695c427b-a1e9")
I/DownloadStatsWorker: Processing 2025-12.json
D/DownloadStatsWorker: Processed updated file: 2025-12.json
I/DownloadStatsWorker: Downloading 2026-02.json
I/DownloadStatsWorker: Downloaded 2026-01.json with Success(statusCode=200, lastModified=Wed Feb 04 23:01:06 UTC 2026, etag="6983cfb2-a324")
I/DownloadStatsWorker: Processing 2026-01.json
I/DownloadStatsWorker: Downloaded 2026-02.json with Success(statusCode=200, lastModified=Tue Mar 03 23:00:21 UTC 2026, etag="69a76805-a746")
I/DownloadStatsWorker: Processing 2026-02.json
I/RBLogWorker: Fetched, parsed and saved RB Logs from https://apt.izzysoft.de/fdroid/rbtlogs/izzy.json
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=211d8969-e543-46fc-a0ae-34b7e5f4a657, tags={ com.looker.droidify.work.RBLogWorker } ]
D/WM-Processor: Processor 211d8969-e543-46fc-a0ae-34b7e5f4a657 executed; reschedule = false
D/WM-SystemJobService: 211d8969-e543-46fc-a0ae-34b7e5f4a657 executed on JobScheduler
D/WM-SystemFgDispatcher: Removing Notification (id: 5, workSpecId: WorkGenerationalId(workSpecId=211d8969-e543-46fc-a0ae-34b7e5f4a657, generation=0), notificationType: 1
D/WM-GreedyScheduler: Cancelling work ID 211d8969-e543-46fc-a0ae-34b7e5f4a657
D/DownloadStatsWorker: Processed updated file: 2026-01.json
I/DownloadStatsWorker: Downloading 2026-03.json
D/DownloadStatsWorker: Processed updated file: 2026-02.json
I/DownloadStatsWorker: Downloading 2026-04.json
I/DownloadStatsWorker: Downloaded 2026-03.json with Success(statusCode=200, lastModified=Fri Apr 10 22:01:20 UTC 2026, etag="69d97330-aa65")
I/DownloadStatsWorker: Processing 2026-03.json
I/DownloadStatsWorker: Downloaded 2026-04.json with Success(statusCode=200, lastModified=Mon May 04 22:02:56 UTC 2026, etag="69f91790-ac07")
I/DownloadStatsWorker: Processing 2026-04.json
D/DownloadStatsWorker: Processed updated file: 2026-03.json
I/DownloadStatsWorker: Downloading 2026-05.json
D/DownloadStatsWorker: Processed updated file: 2026-04.json
I/DownloadStatsWorker: Downloading 2026-06.json
I/DownloadStatsWorker: Downloaded 2026-05.json with Success(statusCode=200, lastModified=Mon Jun 08 22:00:29 UTC 2026, etag="6a273b7d-abe1")
I/DownloadStatsWorker: Processing 2026-05.json
I/DownloadStatsWorker: Downloaded 2026-06.json with Success(statusCode=200, lastModified=Mon Jul 06 22:01:20 UTC 2026, etag="6a4c25b0-af47")
I/DownloadStatsWorker: Processing 2026-06.json
D/DownloadStatsWorker: Processed updated file: 2026-05.json
I/DownloadStatsWorker: Downloading 2026-07.json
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
D/DownloadStatsWorker: Processed updated file: 2026-09.json
I/DownloadStatsWorker: Downloading 2026-11.json
I/DownloadStatsWorker: Downloaded 2026-10.json with Success(statusCode=200, lastModified=Fri Nov 06 23:01:20 UTC 2026, etag="6aee5c40-b09b")
I/DownloadStatsWorker: Processing 2026-10.json
D/DownloadStatsWorker: Processed updated file: 2026-10.json
I/DownloadStatsWorker: Downloading 2026-12.json
I/DownloadStatsWorker: Downloaded 2026-11.json with Success(statusCode=200, lastModified=Mon Dec 07 23:00:39 UTC 2026, etag="6b173a97-b21b")
I/DownloadStatsWorker: Processing 2026-11.json
D/DownloadStatsWorker: Processed updated file: 2026-11.json
I/DownloadStatsWorker: Downloaded 2026-12.json with Success(statusCode=200, lastModified=Mon Dec 21 23:00:29 UTC 2026, etag="6b29af8d-af8b")
I/DownloadStatsWorker: Processing 2026-12.json
D/DownloadStatsWorker: Processed updated file: 2026-12.json
I/DownloadStatsWorker: Successfully processed download stats monthly files
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2eeeda84-89f9-4978-931c-92dc11242718, tags={ com.looker.droidify.work.DownloadStatsWorker } ]
I/WM-SystemFgDispatcher: Stopping foreground service
D/WM-SystemFgService: Shutting down.
D/WM-Processor: Processor 2eeeda84-89f9-4978-931c-92dc11242718 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 2eeeda84-89f9-4978-931c-92dc11242718
D/WM-SystemJobService: 2eeeda84-89f9-4978-931c-92dc11242718 executed on JobScheduler
D/WM-StopWorkRunnable: StopWorkRunnable for 2eeeda84-89f9-4978-931c-92dc11242718; Processor.stopWork = false
headless: notification Couldn't sync F-Droid / Index couldn't be validated: index.jar must be signed by a single code signer
headless: notification Couldn't sync IzzyOnDroid F-Droid repository / Index couldn't be validated: index.jar must be signed by a single code signer
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6293e39e id 7f0801f5}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{6293e39e id 7f0801f5}
```
