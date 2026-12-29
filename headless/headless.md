SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.telecom.ConnectionService.<init>
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount.builder()
- android.security.KeyChain.choosePrivateKeyAlias()

## Exploring (taps on the app's screens)
- tap 'Select authentication certificate' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 77 views measured
- one-view relayout: 0.24 ms, 75 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 1.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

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
I/org.webrtc.Logging: PeerConnectionFactory: PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted.
I/dav4jvm: Registering DAV property factories
droid: Conscrypt replaced by the platform TLS
droid-missing: android.telecom.ConnectionService.<init>
D/NextcloudTalkApplication: installExceptionHandler: defaultHandler=lab.droid.Droid$4@773f7880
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

I/SQLiteConnection: Database keying operation returned:0
D/NetworkMonitorImpl: Network status: onAvailable
D/NetworkMonitorImpl: Network status changed: true
D/WM-SystemJobScheduler: Scheduling work ID 7c078a3a-e771-46b7-8fef-aef255a04e8c (com.nextcloud.talk.jobs.AccountRemovalWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 7c078a3a-e771-46b7-8fef-aef255a04e8c
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID e7e0fba3-8833-48c9-8b9b-f7723ee431a2 (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for e7e0fba3-8833-48c9-8b9b-f7723ee431a2
D/WM-SystemJobScheduler: Scheduling work ID c3d890a3-3fe9-4221-8890-5dae7d0d7dc3 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-GreedyScheduler: Starting tracking for c3d890a3-3fe9-4221-8890-5dae7d0d7dc3
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=7c078a3a-e771-46b7-8fef-aef255a04e8c, generation=0)
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=e7e0fba3-8833-48c9-8b9b-f7723ee431a2, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
I/ConversationsListActivity: onCreate
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
E/BaseActivity: No user found for id 0
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7c078a3a-e771-46b7-8fef-aef255a04e8c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e7e0fba3-8833-48c9-8b9b-f7723ee431a2, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.AccountRemovalWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=7c078a3a-e771-46b7-8fef-aef255a04e8c, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.CapabilitiesSyncWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Work WorkGenerationalId(workSpecId=e7e0fba3-8833-48c9-8b9b-f7723ee431a2, generation=0) is already enqueued for processing
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, generation=0) is already enqueued for processing
I/ServerSelectionActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ServerSelectionActivity: onResume
D/BaseActivity: onResume: pendingLockCheck=true activity=ServerSelectionActivity
D/BaseActivity: lockScreenIfConditionsApply: isKeyguardSecure=true isScreenLocked=false
droid: focus com.google.android.material.textfield.TextInputEditText{6d467c87 id 7f0a036d}
D/ConversationsListActivity: onDestroy
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.ConversationsSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e7e0fba3-8833-48c9-8b9b-f7723ee431a2, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7c078a3a-e771-46b7-8fef-aef255a04e8c, class=com.nextcloud.talk.jobs.AccountRemovalWorker, tags={ com.nextcloud.talk.jobs.AccountRemovalWorker } ]
D/WM-Processor: s36 e7e0fba3-8833-48c9-8b9b-f7723ee431a2 executed; reschedule = false
D/ConversationsSyncWorker: App is in the foreground, skipping the background conversation sync
D/WM-SystemJobService: e7e0fba3-8833-48c9-8b9b-f7723ee431a2 executed on JobScheduler
I/WM-WorkerWrapper: Setting status to enqueued for 915e8285-7cb6-46cc-8d2f-43c812368dbf
D/WM-GreedyScheduler: Cancelling work ID e7e0fba3-8833-48c9-8b9b-f7723ee431a2
D/WM-Processor: s36 7c078a3a-e771-46b7-8fef-aef255a04e8c executed; reschedule = false
D/WM-SystemJobService: 7c078a3a-e771-46b7-8fef-aef255a04e8c executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID e7e0fba3-8833-48c9-8b9b-f7723ee431a2 (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 915e8285-7cb6-46cc-8d2f-43c812368dbf (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=915e8285-7cb6-46cc-8d2f-43c812368dbf, generation=0)
D/WM-GreedyScheduler: Starting work for 915e8285-7cb6-46cc-8d2f-43c812368dbf
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, class=com.nextcloud.talk.jobs.ConversationsSyncWorker, tags={ com.nextcloud.talk.jobs.ConversationsSyncWorker } ]
D/WM-GreedyScheduler: Cancelling work ID 7c078a3a-e771-46b7-8fef-aef255a04e8c
D/WM-Processor: s36 c3d890a3-3fe9-4221-8890-5dae7d0d7dc3 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=c3d890a3-3fe9-4221-8890-5dae7d0d7dc3, generation=0)
D/WM-SystemJobService: c3d890a3-3fe9-4221-8890-5dae7d0d7dc3 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID c3d890a3-3fe9-4221-8890-5dae7d0d7dc3 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=915e8285-7cb6-46cc-8d2f-43c812368dbf, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=915e8285-7cb6-46cc-8d2f-43c812368dbf, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.CapabilitiesSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=915e8285-7cb6-46cc-8d2f-43c812368dbf, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ]
I/WM-WorkerWrapper: Setting status to enqueued for 417fe6f4-52aa-4f97-b657-ec56e85792f3
D/WM-Processor: s36 915e8285-7cb6-46cc-8d2f-43c812368dbf executed; reschedule = false
D/WM-SystemJobService: 915e8285-7cb6-46cc-8d2f-43c812368dbf executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 915e8285-7cb6-46cc-8d2f-43c812368dbf
D/WM-SystemJobScheduler: Scheduling work ID 417fe6f4-52aa-4f97-b657-ec56e85792f3 (com.nextcloud.talk.jobs.SignalingSettingsWorker), Job ID 4
D/WM-GreedyScheduler: Starting work for 417fe6f4-52aa-4f97-b657-ec56e85792f3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=417fe6f4-52aa-4f97-b657-ec56e85792f3, generation=0)
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=417fe6f4-52aa-4f97-b657-ec56e85792f3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=417fe6f4-52aa-4f97-b657-ec56e85792f3, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.SignalingSettingsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=417fe6f4-52aa-4f97-b657-ec56e85792f3, class=com.nextcloud.talk.jobs.SignalingSettingsWorker, tags={ com.nextcloud.talk.jobs.SignalingSettingsWorker } ]
I/WM-WorkerWrapper: Setting status to enqueued for f124d16a-838f-4453-8ba4-1aa642dbf587
D/WM-Processor: s36 417fe6f4-52aa-4f97-b657-ec56e85792f3 executed; reschedule = false
D/WM-SystemJobService: 417fe6f4-52aa-4f97-b657-ec56e85792f3 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 417fe6f4-52aa-4f97-b657-ec56e85792f3
D/WM-SystemJobScheduler: Scheduling work ID f124d16a-838f-4453-8ba4-1aa642dbf587 (com.nextcloud.talk.jobs.WebsocketConnectionsWorker), Job ID 5
D/WM-GreedyScheduler: Starting work for f124d16a-838f-4453-8ba4-1aa642dbf587
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=f124d16a-838f-4453-8ba4-1aa642dbf587, generation=0)
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=f124d16a-838f-4453-8ba4-1aa642dbf587, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=f124d16a-838f-4453-8ba4-1aa642dbf587, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.WebsocketConnectionsWorker
D/WebsocketConnectionsWorker: WebsocketConnectionsWorker started 
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f124d16a-838f-4453-8ba4-1aa642dbf587, class=com.nextcloud.talk.jobs.WebsocketConnectionsWorker, tags={ com.nextcloud.talk.jobs.WebsocketConnectionsWorker } ]
D/WM-Processor: s36 f124d16a-838f-4453-8ba4-1aa642dbf587 executed; reschedule = false
D/WM-SystemJobService: f124d16a-838f-4453-8ba4-1aa642dbf587 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID f124d16a-838f-4453-8ba4-1aa642dbf587
D/ProfileInstaller: Installing profile for com.nextcloud.talk2
droid-missing: android.security.KeyChain.choosePrivateKeyAlias()
```
