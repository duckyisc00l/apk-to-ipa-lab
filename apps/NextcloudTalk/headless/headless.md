SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()
- android.os.PowerManager.isWakeLockLevelSupported()

## App errors (first line of each)
- droid-crash: start com.nextcloud.talk.conversationlist.ConversationsListActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.nextcloud.talk2 density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NextcloudTalkApplication: onCreate
D/NextcloudTalkApplication: onCreate: processName=com.nextcloud.talk2
I/org.webrtc.Logging: NativeLibrary: Loading native library: jingle_peerconnection_so
I/org.webrtc.Logging: NativeLibrary: Loading library: jingle_peerconnection_so
W/NextcloudTalkApplication: 
java.lang.UnsatisfiedLinkError: no jingle_peerconnection_so in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.webrtc.NativeLibrary$DefaultLoader.load(Unknown Source)
	at org.webrtc.NativeLibrary.initialize(Unknown Source)
	at org.webrtc.PeerConnectionFactory.initialize(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

I/dav4jvm: Registering DAV property factories
droid: Conscrypt replaced by the platform TLS
droid-missing: android.telecom.ConnectionService.<init>
D/NextcloudTalkApplication: installExceptionHandler: defaultHandler=lab.droid.Droid$4@fc258b1
I/vh8: hasInvalidBuildVersion: versionSdkInt=[34]
I/vh8: hasInvalidBuildVersion: versionSdkInt=[34]
I/vh8: hasPlatformV2Apis: versionSdkInt=[34]
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount.builder()
I/vh8: hasPlatformV2Apis: versionSdkInt=[34]
D/NextcloudTalkApplication: ExceptionHandler installed successfully
E/TelecomManager: Failed to register app with Core-Telecom
java.lang.NullPointerException: Cannot invoke "android.telecom.PhoneAccount$Builder.setCapabilities(int)" because "<local3>" is null
	at jh0.d(Unknown Source)
	at com.nextcloud.talk.call.TelecomManager$registerAppWithTelecom$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)

E/ExceptionHandler: uncaughtException called on thread=DefaultDispatcher-worker-3
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.repairMultipleActiveUsers(Unknown Source)
	at com.nextcloud.talk.users.UserManager.repairMultipleActiveUsers(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication$initWorkers$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)
	Suppressed: wx1: [le7{Cancelling}@4821983a, Dispatchers.IO]

E/NextcloudTalkApplication: Uncaught exception in thread "DefaultDispatcher-worker-3"
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.repairMultipleActiveUsers(Unknown Source)
	at com.nextcloud.talk.users.UserManager.repairMultipleActiveUsers(Unknown Source)
	at com.nextcloud.talk.application.NextcloudTalkApplication$initWorkers$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)
	Suppressed: wx1: [le7{Cancelling}@4821983a, Dispatchers.IO]

W/FileLogHandler: Log file parent directory missing, creating it and retrying
D/NetworkMonitorImpl: Network status: onAvailable
D/NetworkMonitorImpl: Network status changed: true
D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
D/UnifiedPush: DBStore version 1
D/UnifiedPush: Creating unifiedpush-connector
D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
droid-missing: android.os.PowerManager.isWakeLockLevelSupported()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID f39beff0-0594-441e-bdb2-cfd8bbd2a976 (com.nextcloud.talk.jobs.AccountRemovalWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for f39beff0-0594-441e-bdb2-cfd8bbd2a976
droid-crash: start com.nextcloud.talk.conversationlist.ConversationsListActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getActiveUser(Unknown Source)
	at com.nextcloud.talk.users.UserManager.getDefaultUser(Unknown Source)
	at com.nextcloud.talk.users.DefaultAccountProvider.getDefaultUser(Unknown Source)
	at com.nextcloud.talk.users.DefaultAccountProvider$getDefaultUserBlocking$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at xe2.K(Unknown Source)
	at hu8.Z(Unknown Source)
	at com.nextcloud.talk.users.DefaultAccountProvider.getDefaultUserBlocking(Unknown Source)
	at com.nextcloud.talk.ui.theme.MaterialSchemesProviderImpl.getMaterialSchemesForDefaultUser(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.materialSchemes(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.viewThemeUtils(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.inject(Unknown Source)
	at com.nextcloud.talk.activities.BaseActivity.onCreate(Unknown Source)
	at com.nextcloud.talk.conversationlist.ConversationsListActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

D/WM-SystemJobScheduler: Scheduling work ID 851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
E/ExceptionHandler: uncaughtException called on thread=DefaultDispatcher-worker-3
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.access$getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$1.invokeSuspend(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$1.invoke(Unknown Source)
	at hj1.collect(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$$inlined$map$1.collect(Unknown Source)
	at com.nextcloud.talk.users.UserManager$activeUserStateFlow$2$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)
	Suppressed: wx1: [le7{Cancelling}@2838363f, Dispatchers.IO]

E/NextcloudTalkApplication: Uncaught exception in thread "DefaultDispatcher-worker-3"
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.access$getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$1.invokeSuspend(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$1.invoke(Unknown Source)
	at hj1.collect(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl$getActiveUserFlow$$inlined$map$1.collect(Unknown Source)
	at com.nextcloud.talk.users.UserManager$activeUserStateFlow$2$1.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)
	Suppressed: wx1: [le7{Cancelling}@2838363f, Dispatchers.IO]

D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
D/WM-GreedyScheduler: Starting work for 851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d
D/UnifiedPush: Found distributor with package name com.nextcloud.talk2
D/WM-SystemJobScheduler: Scheduling work ID 0c2526d6-9b47-431c-9751-c847f3617606 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-GreedyScheduler: Starting tracking for 0c2526d6-9b47-431c-9751-c847f3617606
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=f39beff0-0594-441e-bdb2-cfd8bbd2a976, generation=0)
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f39beff0-0594-441e-bdb2-cfd8bbd2a976, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0c2526d6-9b47-431c-9751-c847f3617606, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f39beff0-0594-441e-bdb2-cfd8bbd2a976, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d, generation=0) is already enqueued for processing
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=0c2526d6-9b47-431c-9751-c847f3617606, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.AccountRemovalWorker
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.CapabilitiesSyncWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.ConversationsSyncWorker
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0c2526d6-9b47-431c-9751-c847f3617606, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=0c2526d6-9b47-431c-9751-c847f3617606, generation=0) is already enqueued for processing
E/WM-WorkerWrapper: Work [ id=f39beff0-0594-441e-bdb2-cfd8bbd2a976, class=com.nextcloud.talk.jobs.AccountRemovalWorker, tags={ com.nextcloud.talk.jobs.AccountRemovalWorker } ] failed because it threw an exception/error
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.arbitraryStorageManager(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.inject(Unknown Source)
	at com.nextcloud.talk.jobs.AccountRemovalWorker.doWork(Unknown Source)
	at cu7.invoke(Unknown Source)
	at k64.run(Unknown Source)
	at zy2.run(Unknown Source)
	at cs7.run(Unknown Source)
	at se1.run(Unknown Source)

I/WM-WorkerWrapper: Worker result FAILURE for Work [ id=f39beff0-0594-441e-bdb2-cfd8bbd2a976, class=com.nextcloud.talk.jobs.AccountRemovalWorker, tags={ com.nextcloud.talk.jobs.AccountRemovalWorker } ]
E/WM-WorkerWrapper: Work [ id=0c2526d6-9b47-431c-9751-c847f3617606, class=com.nextcloud.talk.jobs.ConversationsSyncWorker, tags={ com.nextcloud.talk.jobs.ConversationsSyncWorker } ] failed because it threw an exception/error
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DaosModule_ProvidesConversationsDaoFactory.get(Unknown Source)
	at com.nextcloud.talk.dagger.modules.RepositoryModule_ProvideOfflineFirstConversationsRepositoryFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at com.nextcloud.talk.application.DaggerNextcloudTalkApplicationComponent$NextcloudTalkApplicationComponentImpl.inject(Unknown Source)
	at com.nextcloud.talk.jobs.ConversationsSyncWorker.doWork(Unknown Source)
	at af1.invokeSuspend(Unknown Source)
	at af1.invoke(Unknown Source)
	at y.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at se1.run(Unknown Source)

I/WM-WorkerWrapper: Worker result FAILURE for Work [ id=0c2526d6-9b47-431c-9751-c847f3617606, class=com.nextcloud.talk.jobs.ConversationsSyncWorker, tags={ com.nextcloud.talk.jobs.ConversationsSyncWorker } ]
E/WM-WorkerWrapper: Work [ id=851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ] failed because it threw an exception/error
java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.nextcloud.talk.data.source.local.TalkDatabase$Companion.build$default(Unknown Source)
	at com.nextcloud.talk.dagger.modules.DatabaseModule_ProvideTalkDatabaseFactory.get(Unknown Source)
	at d12.get(Unknown Source)
	at z94.invoke(Unknown Source)
	at oo7.getValue(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsersDao(Unknown Source)
	at com.nextcloud.talk.data.user.UsersRepositoryImpl.getUsers(Unknown Source)
	at com.nextcloud.talk.users.UserManager.getUsers(Unknown Source)
	at com.nextcloud.talk.jobs.CapabilitiesSyncWorker.doWork(Unknown Source)
	at af1.invokeSuspend(Unknown Source)
	at af1.invoke(Unknown Source)
	at y.invokeSuspend(Unknown Source)
	at sy.resumeWith(Unknown Source)
	at qz1.run(Unknown Source)
	at se1.run(Unknown Source)

I/WM-WorkerWrapper: Worker result FAILURE for Work [ id=851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ]
D/WM-Processor: s36 f39beff0-0594-441e-bdb2-cfd8bbd2a976 executed; reschedule = false
D/WM-SystemJobService: f39beff0-0594-441e-bdb2-cfd8bbd2a976 executed on JobScheduler
D/WM-Processor: s36 0c2526d6-9b47-431c-9751-c847f3617606 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0c2526d6-9b47-431c-9751-c847f3617606, generation=0)
D/WM-GreedyScheduler: Cancelling work ID f39beff0-0594-441e-bdb2-cfd8bbd2a976
D/WM-SystemJobService: 0c2526d6-9b47-431c-9751-c847f3617606 executed on JobScheduler
D/WM-Processor: s36 851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d executed; reschedule = false
D/WM-SystemJobService: 851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 0c2526d6-9b47-431c-9751-c847f3617606 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 851a2e39-6e3a-4e6e-94cc-fb8c600ccd4d (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for com.nextcloud.talk2
```
