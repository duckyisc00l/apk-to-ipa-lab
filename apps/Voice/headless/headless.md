SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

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
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 15.3 ms, worst 58.6 ms over 8 taps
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
I/MediaController: Init 727eb8cb [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init b70da4c [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 72445aba [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 52a36910 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/WM-SystemJobScheduler: Scheduling work ID 0673970b-64a9-414d-acba-5075de273c8c (androidx.glance.session.SessionWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 0673970b-64a9-414d-acba-5075de273c8c
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=0673970b-64a9-414d-acba-5075de273c8c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 6556faaa-e8b1-4819-b7e8-27169e5b2cee (androidx.glance.session.SessionWorker), Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID bed714d6-b204-4d59-ba6c-b00ea6f50e19 (androidx.glance.session.SessionWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for bed714d6-b204-4d59-ba6c-b00ea6f50e19
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=bed714d6-b204-4d59-ba6c-b00ea6f50e19, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 0be06d1b-4316-4a7f-91b5-fde2d4985b14 (androidx.glance.session.SessionWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 0be06d1b-4316-4a7f-91b5-fde2d4985b14
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=0be06d1b-4316-4a7f-91b5-fde2d4985b14, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 685d988b-08a8-4866-a444-fb9b691a4d2e (androidx.glance.session.SessionWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for 685d988b-08a8-4866-a444-fb9b691a4d2e
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=685d988b-08a8-4866-a444-fb9b691a4d2e, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 729d6050-4c4c-46ea-aed0-9daa0d892869 (androidx.glance.session.SessionWorker), Job ID 5
D/WM-GreedyScheduler: Starting work for 729d6050-4c4c-46ea-aed0-9daa0d892869
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=729d6050-4c4c-46ea-aed0-9daa0d892869, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 32e9fd1b-6a59-4805-aa77-50ae5841932b (androidx.glance.session.SessionWorker), Job ID 6
D/WM-GreedyScheduler: Starting work for 32e9fd1b-6a59-4805-aa77-50ae5841932b
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=32e9fd1b-6a59-4805-aa77-50ae5841932b, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID dafdc6e6-71d1-49ff-8d23-40db9e6b4b8c (androidx.glance.session.SessionWorker), Job ID 7
D/WM-GreedyScheduler: Starting work for dafdc6e6-71d1-49ff-8d23-40db9e6b4b8c
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=dafdc6e6-71d1-49ff-8d23-40db9e6b4b8c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 2859ca16-7bb7-4979-b0dc-aad92197af30 (androidx.glance.session.SessionWorker), Job ID 8
D/WM-GreedyScheduler: Starting work for 2859ca16-7bb7-4979-b0dc-aad92197af30
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0673970b-64a9-414d-acba-5075de273c8c, generation=0)
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=2859ca16-7bb7-4979-b0dc-aad92197af30, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=0673970b-64a9-414d-acba-5075de273c8c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bed714d6-b204-4d59-ba6c-b00ea6f50e19, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0be06d1b-4316-4a7f-91b5-fde2d4985b14, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=685d988b-08a8-4866-a444-fb9b691a4d2e, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=729d6050-4c4c-46ea-aed0-9daa0d892869, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=32e9fd1b-6a59-4805-aa77-50ae5841932b, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID a02dd714-fdca-4cca-89ec-204126c88ccb (androidx.glance.session.SessionWorker), Job ID 9
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=dafdc6e6-71d1-49ff-8d23-40db9e6b4b8c, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2859ca16-7bb7-4979-b0dc-aad92197af30, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a02dd714-fdca-4cca-89ec-204126c88ccb, generation=0)
D/WM-GreedyScheduler: Starting work for a02dd714-fdca-4cca-89ec-204126c88ccb
D/WM-Processor: Work WorkGenerationalId(workSpecId=bed714d6-b204-4d59-ba6c-b00ea6f50e19, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=0be06d1b-4316-4a7f-91b5-fde2d4985b14, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=685d988b-08a8-4866-a444-fb9b691a4d2e, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=729d6050-4c4c-46ea-aed0-9daa0d892869, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=32e9fd1b-6a59-4805-aa77-50ae5841932b, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=dafdc6e6-71d1-49ff-8d23-40db9e6b4b8c, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=2859ca16-7bb7-4979-b0dc-aad92197af30, generation=0) is already enqueued for processing
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=a02dd714-fdca-4cca-89ec-204126c88ccb, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=a02dd714-fdca-4cca-89ec-204126c88ccb, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID aecd9b31-9418-45b6-8f46-dbbe3b6eae80 (androidx.glance.session.SessionWorker), Job ID 10
D/WM-GreedyScheduler: Starting work for aecd9b31-9418-45b6-8f46-dbbe3b6eae80
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=aecd9b31-9418-45b6-8f46-dbbe3b6eae80, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=aecd9b31-9418-45b6-8f46-dbbe3b6eae80, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=aecd9b31-9418-45b6-8f46-dbbe3b6eae80, generation=0) is already enqueued for processing
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 06fd5ad0-548b-48ca-a182-187d31c4ae34 (androidx.glance.session.SessionWorker), Job ID 11
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=06fd5ad0-548b-48ca-a182-187d31c4ae34, generation=0)
D/WM-GreedyScheduler: Starting work for 06fd5ad0-548b-48ca-a182-187d31c4ae34
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=06fd5ad0-548b-48ca-a182-187d31c4ae34, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=06fd5ad0-548b-48ca-a182-187d31c4ae34, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 2e622b65-a33d-4ba9-9b1d-d78160c9fa73 (androidx.glance.session.SessionWorker), Job ID 12
D/WM-GreedyScheduler: Starting work for 2e622b65-a33d-4ba9-9b1d-d78160c9fa73
D/WM-Processor: aq5: processing WorkGenerationalId(workSpecId=2e622b65-a33d-4ba9-9b1d-d78160c9fa73, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2e622b65-a33d-4ba9-9b1d-d78160c9fa73, generation=0)
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=2e622b65-a33d-4ba9-9b1d-d78160c9fa73, generation=0) is already enqueued for processing
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
droid: widget voice_features_widget_ShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 27 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 49 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 32 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 11 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 12 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 24 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 24 ms
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget voice_app_features_widget_BaseWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 5 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 11 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget voice_app_features_widget_BaseWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 27 ms
droid: widget voice_features_widget_ShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 24 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 6 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-small drawn 510x510 px, 0 place(s) to tap, in 5 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 11 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-medium drawn 1092x510 px, 0 place(s) to tap, in 11 ms
droid: widget voice_features_widget_SmallNowPlayingWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 26 ms
droid: widget voice_features_widget_SmallShelfWidgetReceiver-large drawn 1092x1146 px, 0 place(s) to tap, in 26 ms
D/ProfileInstaller: Installing profile for de.ph1b.audiobook
```
