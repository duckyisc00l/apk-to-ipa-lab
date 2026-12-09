SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsProvider.<init>
- system service restrictions
- ContentResolver.query content://media
- android.view.KeyCharacterMap.load()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 13 views measured
- one-view relayout: 0.19 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nextcloud.client density 3.0 screen 1170x2289
D/ConnectivityServiceImpl: network capability changed - notifying listeners
D/ConnectivityServiceImpl: network structurally capability changed - clearing walled cache as well
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.provider.DocumentsProvider.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
droid: Conscrypt replaced by the platform TLS
I/MainApp: Using Conscrypt/2.5.2 for TLS
I/MainApp: Enabled protocols: [TLSv1.3, TLSv1.2] }
I/MainApp: Enabled ciphers: [TLS_AES_256_GCM_SHA384, TLS_AES_128_GCM_SHA256, TLS_CHACHA20_POLY1305_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_RSA_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256, TLS_DHE_DSS_WITH_AES_256_GCM_SHA384, TLS_DHE_RSA_WITH_AES_128_GCM_SHA256, TLS_DHE_DSS_WITH_AES_128_GCM_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_RSA_WITH_AES_256_CBC_SHA256, TLS_DHE_DSS_WITH_AES_256_CBC_SHA256, TLS_DHE_RSA_WITH_AES_128_CBC_SHA256, TLS_DHE_DSS_WITH_AES_128_CBC_SHA256, TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_RSA_WITH_AES_256_CBC_SHA, TLS_DHE_DSS_WITH_AES_256_CBC_SHA, TLS_DHE_RSA_WITH_AES_128_CBC_SHA, TLS_DHE_DSS_WITH_AES_128_CBC_SHA, TLS_EMPTY_RENEGOTIATION_INFO_SCSV] }
I/MainApp: Started 4 migrations
I/Migrations: Migrate user id: success = true
I/Migrations: Migration 1: Migrate content observer job: enabled
I/Migrations: Migration 2: Restart contacts backup job: skipped deprecated migration
I/Migrations: Migration 3: Restart contacts backup job: no users to migrate
D/ThumbnailsCacheManager: thumbnail cache dir: /tmp/wide/Nextcloud/out/headless/data/cache/thumbnailCache
droid-missing: system service restrictions
D/Debug: start logging
D/Debug: Failed to disable uri exposure
D/MainApp: scheduleContentObserverJob, called
I/MainApp: Migrate synced_folders records for image/video split
droid-missing: ContentResolver.query content://media
D/FileSyncHelper: restartUploadsIfNeeded, called
W/WM-WorkSpec: Interval duration lesser than minimum allowed value; Changed to 900000
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/UserAccountManagerExtensions: account is not registered, cannot create client for: Anonymous
droid-crash: uncaught on main: kotlin.UninitializedPropertyAccessException: lateinit property accountManager has not been initialized
	at com.nmc.android.ui.LauncherActivity.getAccountManager(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.openNextScreen(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.access$openNextScreen(Unknown Source)
	at com.nmc.android.ui.LauncherActivity$scheduleSplashScreen$1.invokeSuspend(Unknown Source)
	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(Unknown Source)
	at kotlinx.coroutines.internal.DispatchedContinuationKt.resumeCancellableWithInternal(Unknown Source)
	at kotlinx.coroutines.intrinsics.CancellableKt.startCoroutineCancellable(Unknown Source)
	at kotlinx.coroutines.CoroutineStart.invoke(Unknown Source)
	at kotlinx.coroutines.AbstractCoroutine.start(Unknown Source)
	at kotlinx.coroutines.BuildersKt__Builders_commonKt.launch(Unknown Source)
	at kotlinx.coroutines.BuildersKt.launch(Unknown Source)
	at kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(Unknown Source)
	at kotlinx.coroutines.BuildersKt.launch$default(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.scheduleSplashScreen(Unknown Source)
	at com.nmc.android.ui.LauncherActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)
	Suppressed: kotlinx.coroutines.internal.DiagnosticCoroutineContextException: [StandaloneCoroutine{Cancelling}@14a54ef6, Dispatchers.Main.immediate]

D/LauncherActivity: onCreate(Bundle) starting
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/LauncherActivity: onStart() starting
D/MainApp: APP IN FOREGROUND
D/FileSyncHelper: start auto upload worker for each enabled folder
D/LauncherActivity: onResume() starting
D/MainApp: Proxy configuration cannot be set. Client is not branded plus.
D/MainApp: APP ON RESUME
D/ConnectivityServiceImpl: resolving network capabilities to compare
droid-missing: android.view.KeyCharacterMap.load()
droid-crash: posted: java.lang.NullPointerException: Cannot invoke "android.view.KeyCharacterMap.getKeyboardType()" because the return value of "android.view.KeyCharacterMap.load(int)" is null
	at androidx.appcompat.app.AppCompatDelegateImpl.preparePanel(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl.doInvalidatePanelMenu(Unknown Source)
	at androidx.appcompat.app.AppCompatDelegateImpl$1.run(Unknown Source)
	at lab.droid.Droid.guard(Droid.java:270)
	at android.view.View$13.run(View.java:680)
	at lab.droid.Frames.frame(Frames.java:52)
	at lab.droid.Frames$1.run(Frames.java:41)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:122)
	at lab.droid.headless.Main.main(Main.java:24)

D/WM-SystemJobScheduler: Scheduling work ID ef95df93-0129-46c9-a615-f336c0f28725 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: ef95df93-0129-46c9-a615-f336c0f28725}. Requires ContentUri triggers.
D/WM-Processor: Processor cancelling ef95df93-0129-46c9-a615-f336c0f28725
D/WM-Processor: WorkerWrapper could not be found for ef95df93-0129-46c9-a615-f336c0f28725
D/WM-SystemJobScheduler: Cancelling work ID ef95df93-0129-46c9-a615-f336c0f28725, Job ID 0
D/WM-GreedyScheduler: Cancelling work ID ef95df93-0129-46c9-a615-f336c0f28725
D/WM-SystemJobScheduler: Scheduling work ID 1960e0fb-4eba-4659-a129-3ec5f89fbb32 (com.nextcloud.client.jobs.ContentObserverWork), Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-SystemJobScheduler: Scheduling work ID ec317d49-32fb-42b6-8888-3854ae126717 (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ec317d49-32fb-42b6-8888-3854ae126717, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 2c314e5d-80b0-4ba0-8733-0f6067503837 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 2c314e5d-80b0-4ba0-8733-0f6067503837
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2c314e5d-80b0-4ba0-8733-0f6067503837, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID b62e0775-69c2-4cc0-9ff1-1b5af880f30c (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 4
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for b62e0775-69c2-4cc0-9ff1-1b5af880f30c
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b62e0775-69c2-4cc0-9ff1-1b5af880f30c, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 623e283e-3dee-48ff-aa97-a57b677fc7ba (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717,623e283e-3dee-48ff-aa97-a57b677fc7ba
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=623e283e-3dee-48ff-aa97-a57b677fc7ba, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID f19c057e-62d8-44bd-9401-76ed0151e2e2 (com.nextcloud.client.jobs.HealthStatusWork), Job ID 6
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717,623e283e-3dee-48ff-aa97-a57b677fc7ba
D/WM-SystemJobScheduler: Scheduling work ID 625f4f23-8a2c-4fbe-80df-a83521f5c154 (com.nextcloud.client.jobs.InternalTwoWaySyncWork), Job ID 7
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717,623e283e-3dee-48ff-aa97-a57b677fc7ba
D/WM-SystemJobScheduler: Scheduling work ID 88e40552-427a-4769-b34e-4bcff4137007 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/WM-GreedyScheduler: Starting work for 88e40552-427a-4769-b34e-4bcff4137007
D/WM-GreedyScheduler: Starting tracking for ec317d49-32fb-42b6-8888-3854ae126717,623e283e-3dee-48ff-aa97-a57b677fc7ba
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=88e40552-427a-4769-b34e-4bcff4137007, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ec317d49-32fb-42b6-8888-3854ae126717, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2c314e5d-80b0-4ba0-8733-0f6067503837, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=2c314e5d-80b0-4ba0-8733-0f6067503837, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b62e0775-69c2-4cc0-9ff1-1b5af880f30c, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=b62e0775-69c2-4cc0-9ff1-1b5af880f30c, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=623e283e-3dee-48ff-aa97-a57b677fc7ba, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=88e40552-427a-4769-b34e-4bcff4137007, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=88e40552-427a-4769-b34e-4bcff4137007, generation=0) is already enqueued for processing
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.OfflineSyncWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/MaterialSchemesProviderImpl: User is anonymous, using default schemes
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.MediaFoldersDetectionWork
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkerWrapper: Starting work for com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/OfflineOperationsWorker: [periodic_offline_operations] OfflineOperationsWorker started for user: anonymous@nohost
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ec317d49-32fb-42b6-8888-3854ae126717, class=com.nextcloud.client.jobs.OfflineSyncWork, tags={ com.nextcloud.client.jobs.OfflineSyncWork,*,name:periodic_offline_sync,timestamp:1796842306405,class:OfflineSyncWork } ]
E/ConnectivityServiceImpl: no base server address, relying on current connectivity
D/ConnectivityServiceImpl: isNetworkAndServerAvailable: true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController send initial capabilities
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FileSyncHelper: start auto upload for 0 not already active folder(s)
D/🔄📤AutoUploadRescan: requested auto upload for 0 folder(s)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2c314e5d-80b0-4ba0-8733-0f6067503837, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:periodic_media_folder_detection,timestamp:1796842306408,class:MediaFoldersDetectionWork } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b62e0775-69c2-4cc0-9ff1-1b5af880f30c, class=com.nextcloud.client.jobs.MediaFoldersDetectionWork, tags={ com.nextcloud.client.jobs.MediaFoldersDetectionWork,*,name:immediate_media_folder_detection,timestamp:1796842306408,class:MediaFoldersDetectionWork } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=ec317d49-32fb-42b6-8888-3854ae126717, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=623e283e-3dee-48ff-aa97-a57b677fc7ba, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ec317d49-32fb-42b6-8888-3854ae126717, generation=0) is already enqueued for processing
D/WM-Processor: Processor ec317d49-32fb-42b6-8888-3854ae126717 executed; reschedule = false
D/OfflineOperationsWorker: Skipping, no offline operation found
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=ec317d49-32fb-42b6-8888-3854ae126717, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=623e283e-3dee-48ff-aa97-a57b677fc7ba, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID ec317d49-32fb-42b6-8888-3854ae126717
D/WM-SystemJobService: ec317d49-32fb-42b6-8888-3854ae126717 executed on JobScheduler
D/WM-Processor: Processor 2c314e5d-80b0-4ba0-8733-0f6067503837 executed; reschedule = false
D/WM-SystemJobService: 2c314e5d-80b0-4ba0-8733-0f6067503837 executed on JobScheduler
D/WM-Processor: Processor b62e0775-69c2-4cc0-9ff1-1b5af880f30c executed; reschedule = false
D/WM-SystemJobService: b62e0775-69c2-4cc0-9ff1-1b5af880f30c executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID ec317d49-32fb-42b6-8888-3854ae126717 (com.nextcloud.client.jobs.OfflineSyncWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 2c314e5d-80b0-4ba0-8733-0f6067503837 (com.nextcloud.client.jobs.MediaFoldersDetectionWork), Job ID 3
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=623e283e-3dee-48ff-aa97-a57b677fc7ba, class=com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker, tags={ com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker,*,name:periodic_files_sync,timestamp:1796842306409,class:AutoUploadRescanWorker } ]
D/WM-Processor: Processor 623e283e-3dee-48ff-aa97-a57b677fc7ba executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=623e283e-3dee-48ff-aa97-a57b677fc7ba, generation=0)
D/WM-GreedyScheduler: Cancelling work ID b62e0775-69c2-4cc0-9ff1-1b5af880f30c
D/WM-SystemJobService: 623e283e-3dee-48ff-aa97-a57b677fc7ba executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 623e283e-3dee-48ff-aa97-a57b677fc7ba (com.nextcloud.client.jobs.autoUpload.AutoUploadRescanWorker), Job ID 5
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=88e40552-427a-4769-b34e-4bcff4137007, class=com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker, tags={ com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker,*,name:periodic_offline_operations,timestamp:1796842306411,class:OfflineOperationsWorker } ]
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-Processor: Processor 88e40552-427a-4769-b34e-4bcff4137007 executed; reschedule = false
D/WM-SystemJobService: 88e40552-427a-4769-b34e-4bcff4137007 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 88e40552-427a-4769-b34e-4bcff4137007
D/WM-SystemJobScheduler: Scheduling work ID 88e40552-427a-4769-b34e-4bcff4137007 (com.nextcloud.client.jobs.offlineOperations.OfflineOperationsWorker), Job ID 8
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1960e0fb-4eba-4659-a129-3ec5f89fbb32}. Requires ContentUri triggers.
D/ProfileInstaller: Installing profile for com.nextcloud.client
```
