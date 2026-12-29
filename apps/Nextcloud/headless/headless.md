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
- full relayout: 0.2 ms, 38 views measured
- one-view relayout: 0.16 ms, 33 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 1.3 ms over 4 taps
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
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ConnectivityServiceImpl: resolving network capabilities to compare
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
D/WM-SystemJobScheduler: Scheduling work ID d98b84f5-6c03-477b-bdea-8dcc6550da56 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: d98b84f5-6c03-477b-bdea-8dcc6550da56}. Requires ContentUri triggers.
D/WM-Processor: Processor cancelling d98b84f5-6c03-477b-bdea-8dcc6550da56
D/WM-Processor: WorkerWrapper could not be found for d98b84f5-6c03-477b-bdea-8dcc6550da56
D/WM-SystemJobScheduler: Cancelling work ID d98b84f5-6c03-477b-bdea-8dcc6550da56, Job ID 0
D/WM-GreedyScheduler: Cancelling work ID d98b84f5-6c03-477b-bdea-8dcc6550da56
D/WM-SystemJobScheduler: Scheduling work ID 59bb781d-d983-446f-8f04-d783792ec961 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 4b5820ce-2406-48bb-8970-cc84d3612f1b (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-SystemJobScheduler: Scheduling work ID 6e7a4c86-85b6-4cab-a81e-1491fdf6832d (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 6e7a4c86-85b6-4cab-a81e-1491fdf6832d
D/WM-GreedyScheduler: Starting tracking for 4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-SystemJobScheduler: Scheduling work ID 51a8c46c-8759-4f0e-a4fc-9cc5c265c4df (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 4
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 51a8c46c-8759-4f0e-a4fc-9cc5c265c4df
D/WM-GreedyScheduler: Starting tracking for 4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-SystemJobScheduler: Scheduling work ID 83ffdb86-c434-41e2-a1eb-bc790c11928b (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 83ffdb86-c434-41e2-a1eb-bc790c11928b,4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-SystemJobScheduler: Scheduling work ID 3f7a3b60-ac10-49d9-bda6-29239ed666a1 (com.nextcloud.client.jobs.HealthStatusWork), Job ID 6
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 83ffdb86-c434-41e2-a1eb-bc790c11928b,4b5820ce-2406-48bb-8970-cc84d3612f1b
D/LauncherActivity: onCreate(Bundle) starting
D/WM-SystemJobScheduler: Scheduling work ID e1682c42-5027-42db-962f-6684c084e506 (com.nextcloud.client.jobs.InternalTwoWaySyncWork), Job ID 7
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 83ffdb86-c434-41e2-a1eb-bc790c11928b,4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-SystemJobScheduler: Scheduling work ID 934ac02a-b0ab-4970-a73d-e1daa661e427 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 934ac02a-b0ab-4970-a73d-e1daa661e427
D/WM-GreedyScheduler: Starting tracking for 83ffdb86-c434-41e2-a1eb-bc790c11928b,4b5820ce-2406-48bb-8970-cc84d3612f1b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6e7a4c86-85b6-4cab-a81e-1491fdf6832d, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=51a8c46c-8759-4f0e-a4fc-9cc5c265c4df, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=934ac02a-b0ab-4970-a73d-e1daa661e427, generation=0)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4b5820ce-2406-48bb-8970-cc84d3612f1b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6e7a4c86-85b6-4cab-a81e-1491fdf6832d, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=51a8c46c-8759-4f0e-a4fc-9cc5c265c4df, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=83ffdb86-c434-41e2-a1eb-bc790c11928b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=934ac02a-b0ab-4970-a73d-e1daa661e427, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4b5820ce-2406-48bb-8970-cc84d3612f1b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6e7a4c86-85b6-4cab-a81e-1491fdf6832d, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=51a8c46c-8759-4f0e-a4fc-9cc5c265c4df, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=83ffdb86-c434-41e2-a1eb-bc790c11928b, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=934ac02a-b0ab-4970-a73d-e1daa661e427, generation=0) is already enqueued for processing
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
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/OfflineOperationsWorker: [periodic_offline_operations] OfflineOperationsWorker started for user: anonymous@nohost
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.OfflineSyncWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ConnectivityServiceImpl: isNetworkAndServerAvailable: true
D/AuthenticatorActivity: onPause() ending
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=4b5820ce-2406-48bb-8970-cc84d3612f1b, generation=0)
D/AuthenticatorActivity: onStop() ending
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=83ffdb86-c434-41e2-a1eb-bc790c11928b, generation=0)
D/FileSyncHelper: start auto upload for 0 not already active folder(s)
D/🔄📤AutoUploadRescan: requested auto upload for 0 folder(s)
D/WM-Processor: Work WorkGenerationalId(workSpecId=4b5820ce-2406-48bb-8970-cc84d3612f1b, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=83ffdb86-c434-41e2-a1eb-bc790c11928b, generation=0) is already enqueued for processing
D/FirstRunActivity: onCreate(Bundle) starting
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/FirstRunActivity: onStart() starting
D/FirstRunActivity: onResume() starting
D/OperationsService: Creating service
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=51a8c46c-8759-4f0e-a4fc-9cc5c265c4df, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:immediate_media_folder_detection,timestamp:1798542074435,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6e7a4c86-85b6-4cab-a81e-1491fdf6832d, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:periodic_media_folder_detection,timestamp:1798542074435,class:MediaFoldersDetectionWork } ]
D/WM-Processor: Processor 51a8c46c-8759-4f0e-a4fc-9cc5c265c4df executed; reschedule = false
D/WM-SystemJobService: 51a8c46c-8759-4f0e-a4fc-9cc5c265c4df executed on JobScheduler
D/OfflineOperationsWorker: Skipping, no offline operation found
D/WM-Processor: Processor 6e7a4c86-85b6-4cab-a81e-1491fdf6832d executed; reschedule = false
D/WM-SystemJobService: 6e7a4c86-85b6-4cab-a81e-1491fdf6832d executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4b5820ce-2406-48bb-8970-cc84d3612f1b, class=com.nextcloud.client.jobs.OfflineSyncWork, tags={ com.nextcloud.client.jobs.OfflineSyncWork,*,name:periodic_offline_sync,timestamp:1798542074430,class:OfflineSyncWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=83ffdb86-c434-41e2-a1eb-bc790c11928b, class=com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker, tags={ com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker,*,name:periodic_files_sync,timestamp:1798542074435,class:AutoUploadRescanWorker } ]
D/WM-Processor: Processor 4b5820ce-2406-48bb-8970-cc84d3612f1b executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=4b5820ce-2406-48bb-8970-cc84d3612f1b, generation=0)
D/WM-SystemJobService: 4b5820ce-2406-48bb-8970-cc84d3612f1b executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 51a8c46c-8759-4f0e-a4fc-9cc5c265c4df
D/WM-Processor: Processor 83ffdb86-c434-41e2-a1eb-bc790c11928b executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=83ffdb86-c434-41e2-a1eb-bc790c11928b, generation=0)
D/WM-SystemJobService: 83ffdb86-c434-41e2-a1eb-bc790c11928b executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 6e7a4c86-85b6-4cab-a81e-1491fdf6832d (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-SystemJobScheduler: Scheduling work ID 4b5820ce-2406-48bb-8970-cc84d3612f1b (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 83ffdb86-c434-41e2-a1eb-bc790c11928b (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=934ac02a-b0ab-4970-a73d-e1daa661e427, class=com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker, tags={ com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker,*,name:periodic_offline_operations,timestamp:1798542074438,class:OfflineOperationsWorker } ]
D/WM-Processor: Processor 934ac02a-b0ab-4970-a73d-e1daa661e427 executed; reschedule = false
D/WM-SystemJobService: 934ac02a-b0ab-4970-a73d-e1daa661e427 executed on JobScheduler
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID 934ac02a-b0ab-4970-a73d-e1daa661e427
D/WM-SystemJobScheduler: Scheduling work ID 934ac02a-b0ab-4970-a73d-e1daa661e427 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 59bb781d-d983-446f-8f04-d783792ec961}. Requires ContentUri triggers.
droid: 1 widget provider(s) drawing their iPhone widgets
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 64 ms
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 18 ms
D/DashboardWidgetService: onCreate
E/StackRemoteViewsFactory: No user found!
D/DashboardWidgetService: onDataSetChanged
W/DashboardWidgetService: User not present for widget update
D/DashboardWidgetService: onDestroy
droid: widget com_nextcloud_client_widget_DashboardWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for com.nextcloud.client
headless: open https://nextcloud.com/install
```
