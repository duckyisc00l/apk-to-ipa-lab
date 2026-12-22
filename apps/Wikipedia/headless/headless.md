SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
- WebView web page (shown as its address)
- WebView JavaScript

## Exploring (taps on the app's screens)
- tap 'All the world's knowledge' -> nothing changed
- tap 'Wikipedia is a free online enc' -> nothing changed
- tap 'million articles collaborative' -> nothing changed
- tap 'maintained in more than 300 la' -> nothing changed
- tap 'community of volunteers.' -> nothing changed
- tap 'Learn more about Wikipedia' -> opened PageActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.10 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.0 ms, worst 192.0 ms over 6 taps
- frame rate after taps: 59.0 fps (9 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.wikipedia density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> MainActivity.HOME.show
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, talkOfflineCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, categoriesTableCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, generateRecommendedReadingListTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: Successfully deleted Category data older than 2 years
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
droid: 3 widget provider(s) drawing their iPhone widgets
D/org.wikipedia: updating widget...
D/WM-SystemJobScheduler: Scheduling work ID acc0b8fa-cb6e-4230-acb5-e385e85b8c91 (org.wikipedia.widgets.readingchallenge.ReadingChallengeWidgetWorker), Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 585c0c23-9197-468a-98f9-6357cb27c39c (org.wikipedia.widgets.WidgetFeaturedPageWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 585c0c23-9197-468a-98f9-6357cb27c39c
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=585c0c23-9197-468a-98f9-6357cb27c39c, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=585c0c23-9197-468a-98f9-6357cb27c39c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=585c0c23-9197-468a-98f9-6357cb27c39c, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID f9289573-d3af-4bbc-8c96-5aac331f6677 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for f9289573-d3af-4bbc-8c96-5aac331f6677
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f9289573-d3af-4bbc-8c96-5aac331f6677, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID f1ce366e-bf1f-46be-b8e8-cbbf096d71c5 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID f6d13e77-e097-4e94-ba28-5fd694914223 (androidx.glance.session.SessionWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for f6d13e77-e097-4e94-ba28-5fd694914223
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f6d13e77-e097-4e94-ba28-5fd694914223, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID cf10106a-74d3-4a23-9f6f-c9929c38185d (androidx.glance.session.SessionWorker), Job ID 5
D/WM-GreedyScheduler: Starting work for cf10106a-74d3-4a23-9f6f-c9929c38185d
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cf10106a-74d3-4a23-9f6f-c9929c38185d, generation=0)
droid: widget org_wikipedia_widgets_WidgetProviderSearch-small drawn 510x510 px, 1 place(s) to tap, in 238 ms
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f9289573-d3af-4bbc-8c96-5aac331f6677, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f9289573-d3af-4bbc-8c96-5aac331f6677, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.wikipedia.widgets.WidgetFeaturedPageWorker
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f6d13e77-e097-4e94-ba28-5fd694914223, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cf10106a-74d3-4a23-9f6f-c9929c38185d, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-Processor: Work WorkGenerationalId(workSpecId=f6d13e77-e097-4e94-ba28-5fd694914223, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=cf10106a-74d3-4a23-9f6f-c9929c38185d, generation=0) is already enqueued for processing
droid: widget org_wikipedia_widgets_WidgetProviderSearch-medium drawn 1092x510 px, 1 place(s) to tap, in 88 ms
D/org.wikipedia: 2 events sent successfully (202)
droid: widget org_wikipedia_widgets_WidgetProviderSearch-large drawn 1092x1146 px, 1 place(s) to tap, in 93 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=585c0c23-9197-468a-98f9-6357cb27c39c, class=org.wikipedia.widgets.WidgetFeaturedPageWorker, tags={ org.wikipedia.widgets.WidgetFeaturedPageWorker,WidgetFeaturedPageWorker } ]
D/WM-Processor: Processor 585c0c23-9197-468a-98f9-6357cb27c39c executed; reschedule = false
D/WM-SystemJobService: 585c0c23-9197-468a-98f9-6357cb27c39c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 585c0c23-9197-468a-98f9-6357cb27c39c
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 51 ms
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
D/ProfileInstaller: Installing profile for org.wikipedia
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: 1 events sent successfully (202)
W/Chip: Do not set the background; Chip manages its own background drawable.
D/org.wikipedia: >>> PageActivity.show
D/org.wikipedia: Skipping recurring task, remote-config-refresher. Last execution was Tue Dec 22 13:31:06 UTC 2026.
D/org.wikipedia: Skipping recurring task, dailyEventTask. Last execution was Tue Dec 22 13:31:06 UTC 2026.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 22 13:31:05 UTC 2026.
D/org.wikipedia: Loaded page Wikipedia:About from backstack
droid-missing: WebView web page (shown as its address)
droid-missing: WebView JavaScript
D/org.wikipedia: >>> PageActivity.page_toolbar_button_show_overflow_menu.tooltip
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: 2 events sent successfully (202)
```
