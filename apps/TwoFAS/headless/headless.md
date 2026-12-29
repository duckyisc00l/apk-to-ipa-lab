SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- bindService com.google.android.play.core.install.BIND_UPDATE_SERVICE com.android.vending
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'You are awesome!' -> nothing changed
- tap 'Your phone has just become a p' -> nothing changed
- tap 'trusted by over 10 million use' -> nothing changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 8.5 ms, worst 10.2 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.twofasapp density 3.0 screen 1170x2289
D/FirebaseSessions: Dependency to CRASHLYTICS added.
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
D/FirebaseSessions: Initializing Firebase Sessions 3.0.8.
I/FirebaseCrashlytics: Initializing Firebase Crashlytics 20.1.1 for com.twofasapp
W/GooglePlayServicesUtil: com.twofasapp requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for fb7 is not available: c21{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null}
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
D/FirebaseSessions: Subscriber CRASHLYTICS registered.
D/FirebaseSessions: Notified CRASHLYTICS of new session 9d48819177374457881d9d9af914a096
I/FirebaseInitProvider: FirebaseApp initialization successful
I/FirebaseCrashlytics: Saved version control info
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 08f4aea5-a0db-430c-ad6d-0d282f430e05Job ID 0
D/WM-GreedyScheduler: Starting work for 08f4aea5-a0db-430c-ad6d-0d282f430e05
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=08f4aea5-a0db-430c-ad6d-0d282f430e05, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 88e3d31a-2141-48ab-86b7-67e70b345178Job ID 1
D/WM-GreedyScheduler: Starting tracking for 88e3d31a-2141-48ab-86b7-67e70b345178
D/WM-SystemJobScheduler: Scheduling work ID 72ed9c6a-4317-4bed-98d7-4d4070e1e978Job ID 2
D/WM-GreedyScheduler: Starting work for 72ed9c6a-4317-4bed-98d7-4d4070e1e978
D/WM-GreedyScheduler: Starting tracking for 88e3d31a-2141-48ab-86b7-67e70b345178
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/FirebaseSessions: App foregrounded on com.twofasapp
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=72ed9c6a-4317-4bed-98d7-4d4070e1e978, generation=0)
D/FirebaseSessions: Session 9d48819177374457881d9d9af914a096 has not backgrounded yet
D/FirebaseSessions: No process data for com.twofasapp
D/FirebaseSessions: Session 6cd4df6a5ef540858113a1126301b0c3 has not backgrounded yet
D/FirebaseSessions: No process data map
D/FirebaseSessions: No process data for com.twofasapp
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=08f4aea5-a0db-430c-ad6d-0d282f430e05, generation=0)
D/FirebaseSessions: Notified CRASHLYTICS of new session b0702ef2d65645e295777890bc3c00a7
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=88e3d31a-2141-48ab-86b7-67e70b345178, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=72ed9c6a-4317-4bed-98d7-4d4070e1e978, generation=0)
D/WM-WorkerWrapper: Starting work for com.twofasapp.workmanager.OnAppUpdatedWork
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/FirebaseSessions: App backgrounded on com.twofasapp
D/WM-Processor: Work WorkGenerationalId(workSpecId=08f4aea5-a0db-430c-ad6d-0d282f430e05, generation=0) is already enqueued for processing
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=88e3d31a-2141-48ab-86b7-67e70b345178, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=72ed9c6a-4317-4bed-98d7-4d4070e1e978, generation=0) is already enqueued for processing
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/PlayCore: UID: [10042]  PID: [4242] AppUpdateService : requestUpdateInfo(com.twofasapp)
I/PlayCore: UID: [10042]  PID: [4242] AppUpdateService : Initiate binding to the service.
droid-gms: bind com.google.android.play.core.install.BIND_UPDATE_SERVICE (com.android.vending): not available
droid-missing: bindService com.google.android.play.core.install.BIND_UPDATE_SERVICE com.android.vending
I/PlayCore: UID: [10042]  PID: [4242] AppUpdateService : Failed to bind to the service.
D/FirebaseSessions: App foregrounded on com.twofasapp
I/SQLiteConnection: Database keying operation returned:0
D/WM-WorkerWrapper: Starting work for com.twofasapp.workmanager.OnAppStartWork
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=88e3d31a-2141-48ab-86b7-67e70b345178, generation=0)
D/WM-WorkerWrapper: Starting work for com.twofasapp.workmanager.SyncTimeWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=88e3d31a-2141-48ab-86b7-67e70b345178, generation=0) is already enqueued for processing
D/FirebaseSessions: Fetching settings from server.
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=72ed9c6a-4317-4bed-98d7-4d4070e1e978, tags={ com.twofasapp.workmanager.OnAppStartWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=88e3d31a-2141-48ab-86b7-67e70b345178, tags={ com.twofasapp.workmanager.SyncTimeWork } ]
droid-gms: Firebase Cloud Messaging -> APNs: the app's push token is the iPhone's APNs device token; the developer's server sends through APNs (needs the aps-environment entitlement and an APNs key)
headless: push: asked for notifications (allowed), APNs token issued
D/WM-Processor: bu4 72ed9c6a-4317-4bed-98d7-4d4070e1e978 executed; reschedule = false
D/WM-SystemJobService: 72ed9c6a-4317-4bed-98d7-4d4070e1e978 executed on JobScheduler
D/WM-Processor: bu4 88e3d31a-2141-48ab-86b7-67e70b345178 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=88e3d31a-2141-48ab-86b7-67e70b345178, generation=0)
D/WM-SystemJobService: 88e3d31a-2141-48ab-86b7-67e70b345178 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=08f4aea5-a0db-430c-ad6d-0d282f430e05, tags={ com.twofasapp.workmanager.OnAppUpdatedWork } ]
D/WM-GreedyScheduler: Cancelling work ID 72ed9c6a-4317-4bed-98d7-4d4070e1e978
D/WM-Processor: bu4 08f4aea5-a0db-430c-ad6d-0d282f430e05 executed; reschedule = false
D/WM-SystemJobService: 08f4aea5-a0db-430c-ad6d-0d282f430e05 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 88e3d31a-2141-48ab-86b7-67e70b345178
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID 08f4aea5-a0db-430c-ad6d-0d282f430e05
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver disabled
D/FirebaseSessions: Fetched settings: {"app":{"report_upload_variant":2,"native_report_upload_variant":2,"update_required":false,"status":"activated"},"features":{"collect_anrs":true,"collect_reports":true,"collect_metric_kit":false,"collect_build_ids":true,"collect_logged_exceptions":true},"fabric":{"org_id":"5d8be3dabc0faaaaed000004","bundle_id":"com.twofasapp"},"on_demand_backoff_step_duration_seconds":60,"on_demand_upload_rate_per_minute":10,"cache_duration":174583,"settings_version":3,"app_quality":{"sampling_rate":1,"sessions_enabled":true,"session_timeout_seconds":1800},"on_demand_thread_recording_suspension_enabled":true,"on_demand_backoff_base":1.2}
D/FirebaseSessions: Remote settings cache not expired. Using cached values.
D/FirebaseSessions: Session Event Type: SESSION_START
D/FirebaseSessions: Successfully logged Session Start event.
droid: 1 widget provider(s) drawing their iPhone widgets
D/WM-SystemJobScheduler: Scheduling work ID e8106250-3f47-4e18-933c-2ed4b4365c1dJob ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e8106250-3f47-4e18-933c-2ed4b4365c1d, generation=0)
D/WM-GreedyScheduler: Starting work for e8106250-3f47-4e18-933c-2ed4b4365c1d
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=e8106250-3f47-4e18-933c-2ed4b4365c1d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e8106250-3f47-4e18-933c-2ed4b4365c1d, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.twofasapp.feature.widget.sync.WidgetsUpdateWork
D/WM-SystemJobScheduler: Scheduling work ID 1eca29c2-18cb-46ce-a376-c739a9ef3e74Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1eca29c2-18cb-46ce-a376-c739a9ef3e74, generation=0)
D/WM-GreedyScheduler: Starting work for 1eca29c2-18cb-46ce-a376-c739a9ef3e74
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=1eca29c2-18cb-46ce-a376-c739a9ef3e74, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=1eca29c2-18cb-46ce-a376-c739a9ef3e74, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID 5b9fb776-0837-4ba3-b332-a80dee2649b1Job ID 5
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 39d058c2-5db3-472b-9675-26721a21db9eJob ID 6
D/WM-GreedyScheduler: Starting work for 39d058c2-5db3-472b-9675-26721a21db9e
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=39d058c2-5db3-472b-9675-26721a21db9e, generation=0)
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=39d058c2-5db3-472b-9675-26721a21db9e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=39d058c2-5db3-472b-9675-26721a21db9e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
D/WM-SystemJobScheduler: Scheduling work ID 0492c998-0b28-48de-8c78-f6693dfe49bcJob ID 7
D/WM-GreedyScheduler: Starting work for 0492c998-0b28-48de-8c78-f6693dfe49bc
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0492c998-0b28-48de-8c78-f6693dfe49bc, generation=0)
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=0492c998-0b28-48de-8c78-f6693dfe49bc, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=0492c998-0b28-48de-8c78-f6693dfe49bc, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for androidx.glance.session.SessionWorker
droid-missing: android.os.PowerManager.isLowPowerStandbyEnabled()
droid-missing: android.os.PowerManager.isDeviceLightIdleMode()
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e8106250-3f47-4e18-933c-2ed4b4365c1d, tags={ com.twofasapp.feature.widget.sync.WidgetsUpdateWork } ]
I/WM-WorkerWrapper: Setting status to enqueued for 990891f7-49dc-4b08-92d5-7b9caa68109d
D/WM-Processor: bu4 e8106250-3f47-4e18-933c-2ed4b4365c1d executed; reschedule = false
D/WM-SystemJobService: e8106250-3f47-4e18-933c-2ed4b4365c1d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e8106250-3f47-4e18-933c-2ed4b4365c1d
D/WM-SystemJobScheduler: Scheduling work ID 990891f7-49dc-4b08-92d5-7b9caa68109dJob ID 8
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=990891f7-49dc-4b08-92d5-7b9caa68109d, generation=0)
D/WM-GreedyScheduler: Starting work for 990891f7-49dc-4b08-92d5-7b9caa68109d
D/WM-Processor: bu4: processing WorkGenerationalId(workSpecId=990891f7-49dc-4b08-92d5-7b9caa68109d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=990891f7-49dc-4b08-92d5-7b9caa68109d, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.twofasapp.feature.widget.sync.WidgetsUpdateWork
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=990891f7-49dc-4b08-92d5-7b9caa68109d, tags={ com.twofasapp.feature.widget.sync.WidgetsUpdateWork } ]
D/WM-Processor: bu4 990891f7-49dc-4b08-92d5-7b9caa68109d executed; reschedule = false
D/WM-SystemJobService: 990891f7-49dc-4b08-92d5-7b9caa68109d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 990891f7-49dc-4b08-92d5-7b9caa68109d
droid-missing: android.widget.RemoteViews.setViewOutlinePreferredRadius()
droid: widget com_twofasapp_widgets_WidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 35 ms
droid: widget com_twofasapp_widgets_WidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 27 ms
droid: widget com_twofasapp_widgets_WidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
D/ProfileInstaller: Installing profile for com.twofasapp
```
