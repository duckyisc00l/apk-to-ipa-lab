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
- full relayout: 0.4 ms, 38 views measured
- one-view relayout: 0.30 ms, 33 views measured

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
D/Debug: start logging
D/ThumbnailsCacheManager: thumbnail cache dir: /tmp/wide/Nextcloud/out/headless/data/cache/thumbnailCache
D/Debug: Failed to disable uri exposure
D/MainApp: scheduleContentObserverJob, called
I/MainApp: Migrate synced_folders records for image/video split
I/Migrations: Migration 1: Migrate content observer job: enabled
I/Migrations: Migration 2: Restart contacts backup job: skipped deprecated migration
I/Migrations: Migration 3: Restart contacts backup job: no users to migrate
D/FileSyncHelper: restartUploadsIfNeeded, called
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
D/ConnectivityServiceImpl: resolving network capabilities to compare
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 06311d27-aa77-479b-a1e9-e3116afa220a (com.nextcloud.client.jobs.ContentObserverWork), Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: 06311d27-aa77-479b-a1e9-e3116afa220a}. Requires ContentUri triggers.
D/WM-Processor: Processor cancelling 06311d27-aa77-479b-a1e9-e3116afa220a
D/WM-Processor: WorkerWrapper could not be found for 06311d27-aa77-479b-a1e9-e3116afa220a
D/WM-SystemJobScheduler: Cancelling work ID 06311d27-aa77-479b-a1e9-e3116afa220a, Job ID 0
D/WM-GreedyScheduler: Cancelling work ID 06311d27-aa77-479b-a1e9-e3116afa220a
D/WM-SystemJobScheduler: Scheduling work ID 9add613c-4220-4229-a65f-2d89785e57d0 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/LauncherActivity: onCreate(Bundle) starting
D/WM-SystemJobScheduler: Scheduling work ID 088e1e3c-e1f9-4b0f-af78-7a685f7dec66 (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66
D/WM-SystemJobScheduler: Scheduling work ID 05dbdd97-634d-4b17-8610-c433fd5ea808 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 05dbdd97-634d-4b17-8610-c433fd5ea808
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66
D/WM-SystemJobScheduler: Scheduling work ID 6e0a0181-c2ba-4d3e-87c3-a4923efc4761 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 4
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 6e0a0181-c2ba-4d3e-87c3-a4923efc4761
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66
D/WM-SystemJobScheduler: Scheduling work ID d82f6cb8-0a8d-4917-8560-bb480142da0f (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66,d82f6cb8-0a8d-4917-8560-bb480142da0f
D/WM-SystemJobScheduler: Scheduling work ID f8943d50-cf80-40be-9c91-d1c85d64a89e (com.nextcloud.client.jobs.HealthStatusWork), Job ID 6
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66,d82f6cb8-0a8d-4917-8560-bb480142da0f
D/WM-SystemJobScheduler: Scheduling work ID 5806dd91-1250-4108-9041-5fa3b078362c (com.nextcloud.client.jobs.InternalTwoWaySyncWork), Job ID 7
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66,d82f6cb8-0a8d-4917-8560-bb480142da0f
D/WM-SystemJobScheduler: Scheduling work ID 6858b6a7-5dc7-4589-a682-e865f626e2c5 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 6858b6a7-5dc7-4589-a682-e865f626e2c5
D/WM-GreedyScheduler: Starting tracking for 088e1e3c-e1f9-4b0f-af78-7a685f7dec66,d82f6cb8-0a8d-4917-8560-bb480142da0f
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=05dbdd97-634d-4b17-8610-c433fd5ea808, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6e0a0181-c2ba-4d3e-87c3-a4923efc4761, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=05dbdd97-634d-4b17-8610-c433fd5ea808, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6e0a0181-c2ba-4d3e-87c3-a4923efc4761, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d82f6cb8-0a8d-4917-8560-bb480142da0f, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=6858b6a7-5dc7-4589-a682-e865f626e2c5, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6858b6a7-5dc7-4589-a682-e865f626e2c5, generation=0)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/AuthenticatorActivity: onCreate(Bundle) starting
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=05dbdd97-634d-4b17-8610-c433fd5ea808, generation=0) is already enqueued for processing
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/WM-Processor: Work WorkGenerationalId(workSpecId=6e0a0181-c2ba-4d3e-87c3-a4923efc4761, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d82f6cb8-0a8d-4917-8560-bb480142da0f, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=6858b6a7-5dc7-4589-a682-e865f626e2c5, generation=0) is already enqueued for processing
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
droid-missing: framework drawable @android:drawable/stat_notify_sync
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/AuthenticatorActivity: Started, action=create account, recreated=false, webViewLogin=false
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/AuthenticatorActivity: onStart() starting
D/MainApp: APP IN FOREGROUND
D/FileSyncHelper: start auto upload worker for each enabled folder
D/AuthenticatorActivity: onResume() starting
D/MainApp: Proxy configuration cannot be set. Client is not branded plus.
D/MainApp: APP ON RESUME
D/LauncherActivity: onDestroy() ending
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/AuthenticatorActivity: onPause() ending
D/AuthenticatorActivity: onStop() ending
D/FirstRunActivity: onCreate(Bundle) starting
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/FirstRunActivity: onStart() starting
D/FirstRunActivity: onResume() starting
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.OfflineSyncWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, generation=0)
D/OfflineOperationsWorker: [periodic_offline_operations] OfflineOperationsWorker started for user: anonymous@nohost
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=d82f6cb8-0a8d-4917-8560-bb480142da0f, generation=0)
D/OperationsService: Creating service
D/WM-Processor: Work WorkGenerationalId(workSpecId=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=d82f6cb8-0a8d-4917-8560-bb480142da0f, generation=0) is already enqueued for processing
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/FileSyncHelper: start auto upload for 0 not already active folder(s)
D/🔄📤AutoUploadRescan: requested auto upload for 0 folder(s)
D/ConnectivityServiceImpl: isNetworkAndServerAvailable: true
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=05dbdd97-634d-4b17-8610-c433fd5ea808, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:periodic_media_folder_detection,timestamp:1797349305168,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, class=com.nextcloud.client.jobs.OfflineSyncWork, tags={ com.nextcloud.client.jobs.OfflineSyncWork,*,name:periodic_offline_sync,timestamp:1797349305162,class:OfflineSyncWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d82f6cb8-0a8d-4917-8560-bb480142da0f, class=com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker, tags={ com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker,*,name:periodic_files_sync,timestamp:1797349305168,class:AutoUploadRescanWorker } ]
D/WM-Processor: Processor 05dbdd97-634d-4b17-8610-c433fd5ea808 executed; reschedule = false
D/WM-SystemJobService: 05dbdd97-634d-4b17-8610-c433fd5ea808 executed on JobScheduler
D/WM-Processor: Processor 088e1e3c-e1f9-4b0f-af78-7a685f7dec66 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=088e1e3c-e1f9-4b0f-af78-7a685f7dec66, generation=0)
D/OfflineOperationsWorker: Skipping, no offline operation found
D/WM-SystemJobService: 088e1e3c-e1f9-4b0f-af78-7a685f7dec66 executed on JobScheduler
D/WM-Processor: Processor d82f6cb8-0a8d-4917-8560-bb480142da0f executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=d82f6cb8-0a8d-4917-8560-bb480142da0f, generation=0)
D/WM-SystemJobService: d82f6cb8-0a8d-4917-8560-bb480142da0f executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 05dbdd97-634d-4b17-8610-c433fd5ea808
D/WM-SystemJobScheduler: Scheduling work ID 05dbdd97-634d-4b17-8610-c433fd5ea808 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-SystemJobScheduler: Scheduling work ID 088e1e3c-e1f9-4b0f-af78-7a685f7dec66 (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID d82f6cb8-0a8d-4917-8560-bb480142da0f (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6e0a0181-c2ba-4d3e-87c3-a4923efc4761, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:immediate_media_folder_detection,timestamp:1797349305168,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6858b6a7-5dc7-4589-a682-e865f626e2c5, class=com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker, tags={ com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker,*,name:periodic_offline_operations,timestamp:1797349305171,class:OfflineOperationsWorker } ]
D/WM-Processor: Processor 6e0a0181-c2ba-4d3e-87c3-a4923efc4761 executed; reschedule = false
D/WM-SystemJobService: 6e0a0181-c2ba-4d3e-87c3-a4923efc4761 executed on JobScheduler
D/WM-Processor: Processor 6858b6a7-5dc7-4589-a682-e865f626e2c5 executed; reschedule = false
D/WM-SystemJobService: 6858b6a7-5dc7-4589-a682-e865f626e2c5 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 6e0a0181-c2ba-4d3e-87c3-a4923efc4761
D/WM-SystemJobScheduler: Scheduling work ID 6858b6a7-5dc7-4589-a682-e865f626e2c5 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 9add613c-4220-4229-a65f-2d89785e57d0}. Requires ContentUri triggers.
D/ProfileInstaller: Installing profile for com.nextcloud.client
headless: open https://nextcloud.com/install
```
