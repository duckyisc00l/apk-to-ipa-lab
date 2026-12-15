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
- idle main thread: longest task 5 ms, 0 over 16 ms
- full relayout: 1.2 ms, 49 views measured
- one-view relayout: 0.21 ms, 26 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 0997911a-e6a2-424c-bdd3-996427f25b91Job ID 0
D/WM-GreedyScheduler: Starting work for 0997911a-e6a2-424c-bdd3-996427f25b91
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID c67db92f-5cca-4101-a2b0-97fa87a9175cJob ID 1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0)
D/WM-GreedyScheduler: Starting work for c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.CleanUpWorker
I/CleanUpWorker: doWork: Started Cleanup
D/WM-SystemJobScheduler: Scheduling work ID 1f50fa25-7b0b-46aa-a9af-0a612e56348dJob ID 2
D/WM-GreedyScheduler: Starting work for 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-Processor: Work WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c67db92f-5cca-4101-a2b0-97fa87a9175c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c67db92f-5cca-4101-a2b0-97fa87a9175c, generation=0)
D/WM-Processor: Processor cancelling c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-Processor: WorkerWrapper interrupted for c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-GreedyScheduler: Cancelling work ID c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1f50fa25-7b0b-46aa-a9af-0a612e56348d, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 24a5bb42-200a-4555-bb49-9dba83218b14Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=24a5bb42-200a-4555-bb49-9dba83218b14, generation=0)
D/WM-GreedyScheduler: Starting work for 24a5bb42-200a-4555-bb49-9dba83218b14
D/WM-Processor: Processor cancelling 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-Processor: WorkerWrapper could not be found for 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-GreedyScheduler: Cancelling work ID 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-SystemJobScheduler: Scheduling work ID b91f18e3-f923-48f6-9b43-b4ce853600aeJob ID 4
D/WM-GreedyScheduler: Starting work for b91f18e3-f923-48f6-9b43-b4ce853600ae
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=1f50fa25-7b0b-46aa-a9af-0a612e56348d, generation=0)
D/WM-WorkerWrapper: Status for c67db92f-5cca-4101-a2b0-97fa87a9175c is null ; not doing any work
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=c67db92f-5cca-4101-a2b0-97fa87a9175c, generation=0)
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=1f50fa25-7b0b-46aa-a9af-0a612e56348d, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for c67db92f-5cca-4101-a2b0-97fa87a9175c; Processor.stopWork = false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0997911a-e6a2-424c-bdd3-996427f25b91, tags={ com.looker.droidify.work.CleanUpWorker } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=24a5bb42-200a-4555-bb49-9dba83218b14, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=24a5bb42-200a-4555-bb49-9dba83218b14, generation=0) is already enqueued for processing
D/WM-StopWorkRunnable: StopWorkRunnable for 1f50fa25-7b0b-46aa-a9af-0a612e56348d; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b91f18e3-f923-48f6-9b43-b4ce853600ae, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b91f18e3-f923-48f6-9b43-b4ce853600ae, generation=0)
D/WM-SystemJobService: 1f50fa25-7b0b-46aa-a9af-0a612e56348d executed on JobScheduler
D/WM-Processor: Processor c67db92f-5cca-4101-a2b0-97fa87a9175c executed; reschedule = false
D/WM-SystemJobService: c67db92f-5cca-4101-a2b0-97fa87a9175c executed on JobScheduler
D/WM-SystemJobService: c67db92f-5cca-4101-a2b0-97fa87a9175c executed on JobScheduler
D/WM-SystemJobService: 1f50fa25-7b0b-46aa-a9af-0a612e56348d executed on JobScheduler
D/WM-Processor: Processor 0997911a-e6a2-424c-bdd3-996427f25b91 executed; reschedule = false
D/WM-SystemJobService: 0997911a-e6a2-424c-bdd3-996427f25b91 executed on JobScheduler
D/WM-Processor: Work WorkGenerationalId(workSpecId=b91f18e3-f923-48f6-9b43-b4ce853600ae, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-SystemJobScheduler: Scheduling work ID 0997911a-e6a2-424c-bdd3-996427f25b91Job ID 0
D/WM-GreedyScheduler: Cancelling work ID c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-GreedyScheduler: Cancelling work ID c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-GreedyScheduler: Cancelling work ID 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.RBLogWorker
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.DownloadStatsWorker
D/WM-GreedyScheduler: Cancelling work ID 0997911a-e6a2-424c-bdd3-996427f25b91
I/WM-Processor: Moving WorkSpec (b91f18e3-f923-48f6-9b43-b4ce853600ae) to the foreground
D/DownloadStatsWorker: Fetching 25 monthly files
I/DownloadStatsWorker: Downloading 2024-12.json
I/DownloadStatsWorker: Downloading 2025-01.json
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: b91f18e3-f923-48f6-9b43-b4ce853600ae, notificationType :1)
D/WM-SystemFgDispatcher: Notifying with (id:6, workSpecId: b91f18e3-f923-48f6-9b43-b4ce853600ae, notificationType :1)
I/DownloadStatsWorker: Downloaded 2025-01.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c17")
I/DownloadStatsWorker: Processing 2025-01.json
I/DownloadStatsWorker: Downloaded 2024-12.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9777")
I/DownloadStatsWorker: Processing 2024-12.json
D/DownloadStatsWorker: Processed updated file: 2025-01.json
I/DownloadStatsWorker: Downloading 2025-02.json
D/DownloadStatsWorker: Processed updated file: 2024-12.json
I/DownloadStatsWorker: Downloading 2025-03.json
I/DownloadStatsWorker: Downloaded 2025-02.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-9c71")
I/DownloadStatsWorker: Processing 2025-02.json
I/DownloadStatsWorker: Downloaded 2025-03.json with Success(statusCode=200, lastModified=Wed Sep 17 04:06:21 UTC 2025, etag="68ca33bd-a266")
I/DownloadStatsWorker: Processing 2025-03.json
D/DownloadStatsWorker: Processed updated file: 2025-02.json
I/DownloadStatsWorker: Downloading 2025-04.json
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
D/DownloadStatsWorker: Processed updated file: 2025-08.json
I/DownloadStatsWorker: Downloading 2025-10.json
I/DownloadStatsWorker: Downloaded 2025-09.json with Success(statusCode=200, lastModified=Wed Oct 29 23:00:13 UTC 2025, etag="69029c7d-a574")
I/DownloadStatsWorker: Processing 2025-09.json
D/DownloadStatsWorker: Processed updated file: 2025-09.json
I/DownloadStatsWorker: Downloading 2025-11.json
I/DownloadStatsWorker: Downloaded 2025-10.json with Success(statusCode=200, lastModified=Thu Dec 04 23:00:10 UTC 2025, etag="6932127a-a5f1")
I/DownloadStatsWorker: Processing 2025-10.json
I/DownloadStatsWorker: Downloaded 2025-11.json with Success(statusCode=200, lastModified=Mon Dec 08 23:00:16 UTC 2025, etag="69375880-a462")
I/DownloadStatsWorker: Processing 2025-11.json
D/DownloadStatsWorker: Processed updated file: 2025-10.json
I/DownloadStatsWorker: Downloading 2025-12.json
D/DownloadStatsWorker: Processed updated file: 2025-11.json
I/DownloadStatsWorker: Downloading 2026-01.json
I/DownloadStatsWorker: Downloaded 2025-12.json with Success(statusCode=200, lastModified=Mon Jan 05 23:00:11 UTC 2026, etag="695c427b-a1e9")
I/DownloadStatsWorker: Processing 2025-12.json
D/DownloadStatsWorker: Processed updated file: 2025-12.json
I/DownloadStatsWorker: Downloading 2026-02.json
I/DownloadStatsWorker: Downloaded 2026-01.json with Success(statusCode=200, lastModified=Wed Feb 04 23:01:06 UTC 2026, etag="6983cfb2-a324")
I/DownloadStatsWorker: Processing 2026-01.json
D/DownloadStatsWorker: Processed updated file: 2026-01.json
I/DownloadStatsWorker: Downloading 2026-03.json
I/WM-Processor: Moving WorkSpec (24a5bb42-200a-4555-bb49-9dba83218b14) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=com.looker.droidify/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: 24a5bb42-200a-4555-bb49-9dba83218b14, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
D/WM-SystemFgDispatcher: Notifying with (id:5, workSpecId: 24a5bb42-200a-4555-bb49-9dba83218b14, notificationType :1)
headless: notification Downloading / Downloading reproducibility logs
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
I/DownloadStatsWorker: Downloaded 2026-07.json with Success(statusCode=200, lastModified=Mon Aug 03 22:00:44 UTC 2026, etag="6a710f8c-b02a")
I/DownloadStatsWorker: Processing 2026-07.json
I/RBLogWorker: Fetched, parsed and saved RB Logs from https://apt.izzysoft.de/fdroid/rbtlogs/izzy.json
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=24a5bb42-200a-4555-bb49-9dba83218b14, tags={ com.looker.droidify.work.RBLogWorker } ]
D/WM-Processor: Processor 24a5bb42-200a-4555-bb49-9dba83218b14 executed; reschedule = false
D/WM-SystemJobService: 24a5bb42-200a-4555-bb49-9dba83218b14 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 24a5bb42-200a-4555-bb49-9dba83218b14
D/WM-SystemFgDispatcher: Removing Notification (id: 5, workSpecId: WorkGenerationalId(workSpecId=24a5bb42-200a-4555-bb49-9dba83218b14, generation=0), notificationType: 1
D/DownloadStatsWorker: Processed updated file: 2026-06.json
I/DownloadStatsWorker: Downloading 2026-08.json
D/DownloadStatsWorker: Processed updated file: 2026-07.json
I/DownloadStatsWorker: Downloading 2026-09.json
I/DownloadStatsWorker: Downloaded 2026-08.json with Success(statusCode=200, lastModified=Mon Sep 07 22:00:51 UTC 2026, etag="6a9f3413-afa6")
I/DownloadStatsWorker: Processing 2026-08.json
I/DownloadStatsWorker: Downloaded 2026-09.json with Success(statusCode=200, lastModified=Mon Oct 05 22:01:24 UTC 2026, etag="6ac41e34-aff4")
I/DownloadStatsWorker: Processing 2026-09.json
D/DownloadStatsWorker: Processed updated file: 2026-08.json
I/DownloadStatsWorker: Downloading 2026-10.json
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{66eb985d id 7f0801f5}
D/DownloadStatsWorker: Processed updated file: 2026-09.json
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{66eb985d id 7f0801f5}
I/DownloadStatsWorker: Downloading 2026-11.json
I/DownloadStatsWorker: Downloaded 2026-10.json with Success(statusCode=200, lastModified=Fri Nov 06 23:01:20 UTC 2026, etag="6aee5c40-b09b")
I/DownloadStatsWorker: Processing 2026-10.json
D/DownloadStatsWorker: Processed updated file: 2026-10.json
I/DownloadStatsWorker: Downloading 2026-12.json
I/DownloadStatsWorker: Downloaded 2026-11.json with Success(statusCode=200, lastModified=Mon Dec 07 23:00:39 UTC 2026, etag="6b173a97-b21b")
I/DownloadStatsWorker: Processing 2026-11.json
D/DownloadStatsWorker: Processed updated file: 2026-11.json
I/DownloadStatsWorker: Downloaded 2026-12.json with Success(statusCode=200, lastModified=Mon Dec 14 23:01:03 UTC 2026, etag="6b20752f-aeb7")
I/DownloadStatsWorker: Processing 2026-12.json
D/DownloadStatsWorker: Processed updated file: 2026-12.json
I/DownloadStatsWorker: Successfully processed download stats monthly files
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b91f18e3-f923-48f6-9b43-b4ce853600ae, tags={ com.looker.droidify.work.DownloadStatsWorker } ]
I/WM-SystemFgDispatcher: Stopping foreground service
D/WM-SystemFgService: Shutting down.
D/WM-Processor: Processor b91f18e3-f923-48f6-9b43-b4ce853600ae executed; reschedule = false
D/WM-SystemJobService: b91f18e3-f923-48f6-9b43-b4ce853600ae executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b91f18e3-f923-48f6-9b43-b4ce853600ae
headless: notification Couldn't sync F-Droid / Index couldn't be validated: index.jar must be signed by a single code signer
headless: notification Couldn't sync IzzyOnDroid F-Droid repository / Index couldn't be validated: index.jar must be signed by a single code signer
```
