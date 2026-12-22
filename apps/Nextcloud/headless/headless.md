SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- framework drawable @android:drawable/stat_notify_sync

## Exploring (taps on the app's screens)
- tap 'What's new image' -> nothing changed
- tap 'Host your own server' -> nothing changed
- tap 'Keep your data secure and' -> nothing changed
- tap 'under your control' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 38 views measured
- one-view relayout: 0.43 ms, 33 views measured

## Speed on the bench (taps)
- tap response: median 13.2 ms, worst 13.3 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)
- open https://nextcloud.com/install

## Log (last 200 lines)
```
droid: start com.nextcloud.client density 3.0 screen 1170x2289
D/ConnectivityServiceImpl: network capability changed - notifying listeners
D/ConnectivityServiceImpl: network structurally capability changed - clearing walled cache as well
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
droid: Conscrypt replaced by the platform TLS
I/MainApp: Using Conscrypt/2.5.2 for TLS
I/MainApp: Enabled protocols: [TLSv1.3, TLSv1.2] }
I/MainApp: Enabled ciphers: [TLS_AES_256_GCM_SHA384, TLS_AES_128_GCM_SHA256, TLS_CHACHA20_POLY1305_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_RSA_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_DHE_DSS_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_DSS_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_RSA_WITH_AES_256_CBC_SHA256, TLS_DHE_DSS_WITH_AES_256_CBC_SHA256, TLS_DHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_DSS_WITH_AES_128_CBC_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_RSA_WITH_AES_256_CBC_SHA, TLS_DHE_DSS_WITH_AES_256_CBC_SHA, TLS_DHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_DSS_WITH_AES_128_CBC_SHA, TLS_EMPTY_RENEGOTIATION_INFO_SCSV] }
I/MainApp: Started 4 migrations
I/Migrations: Migrate user id: success = true
D/ThumbnailsCacheManager: thumbnail cache dir: /tmp/wide/Nextcloud/out/headless/data/cache/thumbnailCache
D/Debug: start logging
D/Debug: Failed to disable uri exposure
D/MainApp: scheduleContentObserverJob, called
I/Migrations: Migration 1: Migrate content observer job: enabled
I/Migrations: Migration 2: Restart contacts backup job: skipped deprecated migration
I/Migrations: Migration 3: Restart contacts backup job: no users to migrate
I/MainApp: Migrate synced_folders records for image/video split
D/FileSyncHelper: restartUploadsIfNeeded, called
D/WM-SystemJobScheduler: Scheduling work ID e0a9ba30-f788-4b7f-8686-d6d23ab30de4 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: e0a9ba30-f788-4b7f-8686-d6d23ab30de4}. Requires ContentUri triggers.
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ConnectivityServiceImpl: resolving network capabilities to compare
D/WM-Processor: Processor cancelling e0a9ba30-f788-4b7f-8686-d6d23ab30de4
D/WM-Processor: WorkerWrapper could not be found for e0a9ba30-f788-4b7f-8686-d6d23ab30de4
D/WM-SystemJobScheduler: Cancelling work ID e0a9ba30-f788-4b7f-8686-d6d23ab30de4, Job ID 0
D/WM-GreedyScheduler: Cancelling work ID e0a9ba30-f788-4b7f-8686-d6d23ab30de4
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
D/WM-SystemJobScheduler: Scheduling work ID 64509baa-af31-4d2d-a64a-0cbaa3e8a375 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 0385808c-6bb0-4669-86f5-c22fd73f74cd (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-SystemJobScheduler: Scheduling work ID 2e2f1ded-44aa-4061-b435-1d5cf7098d7a (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 2e2f1ded-44aa-4061-b435-1d5cf7098d7a
D/WM-GreedyScheduler: Starting tracking for 0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-SystemJobScheduler: Scheduling work ID c3848ace-d352-42fb-a62a-a15291d9d359 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 4
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for c3848ace-d352-42fb-a62a-a15291d9d359
D/WM-GreedyScheduler: Starting tracking for 0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-SystemJobScheduler: Scheduling work ID d6963782-030b-4493-b197-7117667366cb (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for d6963782-030b-4493-b197-7117667366cb,0385808c-6bb0-4669-86f5-c22fd73f74cd
D/LauncherActivity: onCreate(Bundle) starting
D/WM-SystemJobScheduler: Scheduling work ID 33246e34-e955-45d9-a783-ad3439012e45 (com.nextcloud.client.jobs.HealthStatusWork), Job ID 6
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for d6963782-030b-4493-b197-7117667366cb,0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-SystemJobScheduler: Scheduling work ID 91d8fd63-f1bd-4ba8-8204-ec0c20361d23 (com.nextcloud.client.jobs.InternalTwoWaySyncWork), Job ID 7
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for d6963782-030b-4493-b197-7117667366cb,0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-SystemJobScheduler: Scheduling work ID a5925290-cd41-47d6-b9b6-faf6dfd320cc (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for a5925290-cd41-47d6-b9b6-faf6dfd320cc
D/WM-GreedyScheduler: Starting tracking for d6963782-030b-4493-b197-7117667366cb,0385808c-6bb0-4669-86f5-c22fd73f74cd
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2e2f1ded-44aa-4061-b435-1d5cf7098d7a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c3848ace-d352-42fb-a62a-a15291d9d359, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a5925290-cd41-47d6-b9b6-faf6dfd320cc, generation=0)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0385808c-6bb0-4669-86f5-c22fd73f74cd, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2e2f1ded-44aa-4061-b435-1d5cf7098d7a, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c3848ace-d352-42fb-a62a-a15291d9d359, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d6963782-030b-4493-b197-7117667366cb, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a5925290-cd41-47d6-b9b6-faf6dfd320cc, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0385808c-6bb0-4669-86f5-c22fd73f74cd, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=2e2f1ded-44aa-4061-b435-1d5cf7098d7a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=c3848ace-d352-42fb-a62a-a15291d9d359, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d6963782-030b-4493-b197-7117667366cb, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Work WorkGenerationalId(workSpecId=a5925290-cd41-47d6-b9b6-faf6dfd320cc, generation=0) is already enqueued for processing
D/OfflineOperationsWorker: [periodic_offline_operations] OfflineOperationsWorker started for user: anonymous@nohost
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ConnectivityServiceImpl: isNetworkAndServerAvailable: true
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0385808c-6bb0-4669-86f5-c22fd73f74cd, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=d6963782-030b-4493-b197-7117667366cb, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=0385808c-6bb0-4669-86f5-c22fd73f74cd, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=d6963782-030b-4493-b197-7117667366cb, generation=0) is already enqueued for processing
D/AuthenticatorActivity: onCreate(Bundle) starting
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: framework drawable @android:drawable/stat_notify_sync
D/AuthenticatorActivity: Started, action=create account, recreated=false, webViewLogin=false
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/AuthenticatorActivity: onStart() starting
D/MainApp: APP IN FOREGROUND
D/FileSyncHelper: start auto upload worker for each enabled folder
D/AuthenticatorActivity: onResume() starting
D/MainApp: Proxy configuration cannot be set. Client is not branded plus.
D/MainApp: APP ON RESUME
D/LauncherActivity: onDestroy() ending
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.OfflineSyncWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker
D/AuthenticatorActivity: onPause() ending
D/OfflineOperationsWorker: Skipping, no offline operation found
D/FileSyncHelper: start auto upload for 0 not already active folder(s)
D/🔄📤AutoUploadRescan: requested auto upload for 0 folder(s)
D/AuthenticatorActivity: onStop() ending
D/FirstRunActivity: onCreate(Bundle) starting
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/FirstRunActivity: onStart() starting
D/FirstRunActivity: onResume() starting
D/OperationsService: Creating service
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c3848ace-d352-42fb-a62a-a15291d9d359, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:immediate_media_folder_detection,timestamp:1797947161988,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2e2f1ded-44aa-4061-b435-1d5cf7098d7a, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:periodic_media_folder_detection,timestamp:1797947161988,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0385808c-6bb0-4669-86f5-c22fd73f74cd, class=com.nextcloud.client.jobs.OfflineSyncWork, tags={ com.nextcloud.client.jobs.OfflineSyncWork,*,name:periodic_offline_sync,timestamp:1797947161981,class:OfflineSyncWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=a5925290-cd41-47d6-b9b6-faf6dfd320cc, class=com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker, tags={ com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker,*,name:periodic_offline_operations,timestamp:1797947161993,class:OfflineOperationsWorker } ]
D/WM-Processor: Processor c3848ace-d352-42fb-a62a-a15291d9d359 executed; reschedule = false
D/WM-SystemJobService: c3848ace-d352-42fb-a62a-a15291d9d359 executed on JobScheduler
D/WM-Processor: Processor 2e2f1ded-44aa-4061-b435-1d5cf7098d7a executed; reschedule = false
D/WM-SystemJobService: 2e2f1ded-44aa-4061-b435-1d5cf7098d7a executed on JobScheduler
D/WM-Processor: Processor 0385808c-6bb0-4669-86f5-c22fd73f74cd executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0385808c-6bb0-4669-86f5-c22fd73f74cd, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d6963782-030b-4493-b197-7117667366cb, class=com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker, tags={ com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker,*,name:periodic_files_sync,timestamp:1797947161988,class:AutoUploadRescanWorker } ]
D/WM-SystemJobService: 0385808c-6bb0-4669-86f5-c22fd73f74cd executed on JobScheduler
D/WM-Processor: Processor a5925290-cd41-47d6-b9b6-faf6dfd320cc executed; reschedule = false
D/WM-SystemJobService: a5925290-cd41-47d6-b9b6-faf6dfd320cc executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c3848ace-d352-42fb-a62a-a15291d9d359
D/WM-SystemJobScheduler: Scheduling work ID 2e2f1ded-44aa-4061-b435-1d5cf7098d7a (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-SystemJobScheduler: Scheduling work ID 0385808c-6bb0-4669-86f5-c22fd73f74cd (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID a5925290-cd41-47d6-b9b6-faf6dfd320cc (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-Processor: Processor d6963782-030b-4493-b197-7117667366cb executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=d6963782-030b-4493-b197-7117667366cb, generation=0)
D/WM-SystemJobService: d6963782-030b-4493-b197-7117667366cb executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID d6963782-030b-4493-b197-7117667366cb (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 64509baa-af31-4d2d-a64a-0cbaa3e8a375}. Requires ContentUri triggers.
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: 1 widget provider(s) drawing their iPhone widgets
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 77 ms
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 73 ms
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 18 ms
D/ProfileInstaller: Installing profile for com.nextcloud.client
headless: open https://nextcloud.com/install
```
