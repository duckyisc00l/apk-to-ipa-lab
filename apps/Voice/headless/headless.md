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
- android.content.Context.registerDeviceIdChangeListener()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap 'Made for Your' -> nothing changed
- tap 'Audiobooks' -> nothing changed
- tap 'Voice plays the audiobooks on' -> nothing changed
- tap 'remembers your place in each o' -> nothing changed
- tap 'Let's go' -> the screen changed
- tap 'Your Library, Your' -> nothing changed
- tap 'Way' -> nothing changed
- tap 'Pick the folder with your audi' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 2.1 ms, worst 15.4 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.ph1b.audiobook density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 5ef5c734 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 6aecbb8d [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 107ed6fc [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 14151bc5 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/WM-SystemJobScheduler: Scheduling work ID 117cb807-7c9e-434e-8235-9f5378edef4e (androidx.glance.session.SessionWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 117cb807-7c9e-434e-8235-9f5378edef4e
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=117cb807-7c9e-434e-8235-9f5378edef4e, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID b28f5029-97e3-4f6b-a175-474352e660cd (androidx.glance.session.SessionWorker), Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 88a44dc4-7dac-4332-ac0a-ec7c155976a0 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 88a44dc4-7dac-4332-ac0a-ec7c155976a0
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=88a44dc4-7dac-4332-ac0a-ec7c155976a0, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID bfe4ca4f-689a-46e4-9390-08ed81474426 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for bfe4ca4f-689a-46e4-9390-08ed81474426
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=bfe4ca4f-689a-46e4-9390-08ed81474426, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 544eca49-dc8f-4b6f-b70e-d970b4e3df37 (androidx.glance.session.SessionWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for 544eca49-dc8f-4b6f-b70e-d970b4e3df37
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=544eca49-dc8f-4b6f-b70e-d970b4e3df37, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID f232ad77-56d9-4c08-bf3c-b5a1b068f108 (androidx.glance.session.SessionWorker), Job ID 5
D/WM-GreedyScheduler: Starting work for f232ad77-56d9-4c08-bf3c-b5a1b068f108
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=f232ad77-56d9-4c08-bf3c-b5a1b068f108, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 30f1c72c-8985-49c1-aa80-909dc85e5499 (androidx.glance.session.SessionWorker), Job ID 6
D/WM-GreedyScheduler: Starting work for 30f1c72c-8985-49c1-aa80-909dc85e5499
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=30f1c72c-8985-49c1-aa80-909dc85e5499, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 0f8d33f6-0c63-49bc-afb0-1d88daf75d55 (androidx.glance.session.SessionWorker), Job ID 7
D/WM-GreedyScheduler: Starting work for 0f8d33f6-0c63-49bc-afb0-1d88daf75d55
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=0f8d33f6-0c63-49bc-afb0-1d88daf75d55, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 4d9bda60-2a46-4acf-843d-0abf14cece60 (androidx.glance.session.SessionWorker), Job ID 8
D/WM-GreedyScheduler: Starting work for 4d9bda60-2a46-4acf-843d-0abf14cece60
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=4d9bda60-2a46-4acf-843d-0abf14cece60, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 53b2a12c-825f-4fb6-9a67-cccc11713c99 (androidx.glance.session.SessionWorker), Job ID 9
D/WM-GreedyScheduler: Starting work for 53b2a12c-825f-4fb6-9a67-cccc11713c99
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=53b2a12c-825f-4fb6-9a67-cccc11713c99, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 7457cd77-860d-42b9-8c94-9bc30fe4595b (androidx.glance.session.SessionWorker), Job ID 10
D/WM-GreedyScheduler: Starting work for 7457cd77-860d-42b9-8c94-9bc30fe4595b
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=7457cd77-860d-42b9-8c94-9bc30fe4595b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=117cb807-7c9e-434e-8235-9f5378edef4e, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 3b7a2987-58e5-4845-8c15-eb10cd83cb94 (androidx.glance.session.SessionWorker), Job ID 11
D/WM-GreedyScheduler: Starting work for 3b7a2987-58e5-4845-8c15-eb10cd83cb94
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=88a44dc4-7dac-4332-ac0a-ec7c155976a0, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=117cb807-7c9e-434e-8235-9f5378edef4e, generation=0) is already enqueued for processing
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=3b7a2987-58e5-4845-8c15-eb10cd83cb94, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=88a44dc4-7dac-4332-ac0a-ec7c155976a0, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bfe4ca4f-689a-46e4-9390-08ed81474426, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=544eca49-dc8f-4b6f-b70e-d970b4e3df37, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f232ad77-56d9-4c08-bf3c-b5a1b068f108, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=30f1c72c-8985-49c1-aa80-909dc85e5499, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0f8d33f6-0c63-49bc-afb0-1d88daf75d55, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4d9bda60-2a46-4acf-843d-0abf14cece60, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=53b2a12c-825f-4fb6-9a67-cccc11713c99, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7457cd77-860d-42b9-8c94-9bc30fe4595b, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID b5edfd1e-5676-436c-bb64-e1e67b3bb4cf (androidx.glance.session.SessionWorker), Job ID 12
D/WM-GreedyScheduler: Starting work for b5edfd1e-5676-436c-bb64-e1e67b3bb4cf
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3b7a2987-58e5-4845-8c15-eb10cd83cb94, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=bfe4ca4f-689a-46e4-9390-08ed81474426, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=544eca49-dc8f-4b6f-b70e-d970b4e3df37, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b5edfd1e-5676-436c-bb64-e1e67b3bb4cf, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f232ad77-56d9-4c08-bf3c-b5a1b068f108, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=30f1c72c-8985-49c1-aa80-909dc85e5499, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=0f8d33f6-0c63-49bc-afb0-1d88daf75d55, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=4d9bda60-2a46-4acf-843d-0abf14cece60, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=53b2a12c-825f-4fb6-9a67-cccc11713c99, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=7457cd77-860d-42b9-8c94-9bc30fe4595b, generation=0) is already enqueued for processing
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=b5edfd1e-5676-436c-bb64-e1e67b3bb4cf, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3b7a2987-58e5-4845-8c15-eb10cd83cb94, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=b5edfd1e-5676-436c-bb64-e1e67b3bb4cf, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 70 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget voice_app_features_widget_BaseWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 23 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 26 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 47 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 40 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 18 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 39 ms
D/ProfileInstaller: Installing profile for de.ph1b.audiobook
```
