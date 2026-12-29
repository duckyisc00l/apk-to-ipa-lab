SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 160.7 ms over 6 taps
- frame rate after taps: 59.1 fps (8 of 540 frames dropped)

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
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: 2 events sent successfully (202)
droid: 3 widget provider(s) drawing their iPhone widgets
D/org.wikipedia: updating widget...
D/WM-SystemJobScheduler: Scheduling work ID 01c1bb73-50fa-40dc-965d-441e1c5c4c08 (org.wikipedia.widgets.readingchallenge.ReadingChallengeWidgetWorker), Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 3dbfd566-fb94-4062-9465-433dadd5cbb6 (org.wikipedia.widgets.WidgetFeaturedPageWorker), Job ID 1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3dbfd566-fb94-4062-9465-433dadd5cbb6, generation=0)
D/WM-GreedyScheduler: Starting work for 3dbfd566-fb94-4062-9465-433dadd5cbb6
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3dbfd566-fb94-4062-9465-433dadd5cbb6, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3dbfd566-fb94-4062-9465-433dadd5cbb6, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 52ae7193-11e7-4dcc-98f0-889cb09e81a1 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 52ae7193-11e7-4dcc-98f0-889cb09e81a1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=52ae7193-11e7-4dcc-98f0-889cb09e81a1, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=52ae7193-11e7-4dcc-98f0-889cb09e81a1, generation=0)
D/WM-WorkerWrapper: Starting work for org.wikipedia.widgets.WidgetFeaturedPageWorker
D/WM-SystemJobScheduler: Scheduling work ID 1c98619d-94a9-40ed-9c4f-78e1f60addb9 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-Processor: Work WorkGenerationalId(workSpecId=52ae7193-11e7-4dcc-98f0-889cb09e81a1, generation=0) is already enqueued for processing
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID f77ac111-8457-4c12-b203-3f49821df481 (androidx.glance.session.SessionWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for f77ac111-8457-4c12-b203-3f49821df481
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=f77ac111-8457-4c12-b203-3f49821df481, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f77ac111-8457-4c12-b203-3f49821df481, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=f77ac111-8457-4c12-b203-3f49821df481, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 23ed1dc8-bc62-4318-83f2-baad3b97aaf2 (androidx.glance.session.SessionWorker), Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=23ed1dc8-bc62-4318-83f2-baad3b97aaf2, generation=0)
D/WM-GreedyScheduler: Starting work for 23ed1dc8-bc62-4318-83f2-baad3b97aaf2
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=23ed1dc8-bc62-4318-83f2-baad3b97aaf2, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=23ed1dc8-bc62-4318-83f2-baad3b97aaf2, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3dbfd566-fb94-4062-9465-433dadd5cbb6, class=org.wikipedia.widgets.WidgetFeaturedPageWorker, tags={ org.wikipedia.widgets.WidgetFeaturedPageWorker,WidgetFeaturedPageWorker } ]
D/WM-Processor: Processor 3dbfd566-fb94-4062-9465-433dadd5cbb6 executed; reschedule = false
D/WM-SystemJobService: 3dbfd566-fb94-4062-9465-433dadd5cbb6 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 3dbfd566-fb94-4062-9465-433dadd5cbb6
droid: widget org_wikipedia_widgets_WidgetProviderSearch-small drawn 510x510 px, 1 place(s) to tap, in 64 ms
droid: widget org_wikipedia_widgets_WidgetProviderSearch-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget org_wikipedia_widgets_WidgetProviderSearch-large drawn 1092x1146 px, 1 place(s) to tap, in 52 ms
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget org_wikipedia_widgets_readingchallenge_ReadingChallengeWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
D/ProfileInstaller: Installing profile for org.wikipedia
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: 1 events sent successfully (202)
W/Chip: Do not set the background; Chip manages its own background drawable.
D/org.wikipedia: >>> PageActivity.show
D/org.wikipedia: Skipping recurring task, remote-config-refresher. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, dailyEventTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 29 11:01:04 UTC 2026.
D/org.wikipedia: Loaded page Wikipedia:About from backstack
droid-missing: WebView web page (shown as its address)
droid-missing: WebView JavaScript
D/org.wikipedia: >>> PageActivity.page_toolbar_button_show_overflow_menu.tooltip
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: 2 events sent successfully (202)
```
