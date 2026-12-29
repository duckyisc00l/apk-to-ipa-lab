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
- full relayout: 0.1 ms, 77 views measured
- one-view relayout: 0.13 ms, 75 views measured

## Speed on the bench (taps)
- tap response: median 0.5 ms, worst 0.5 ms over 1 taps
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
D/NextcloudTalkApplication: installExceptionHandler: defaultHandler=lab.droid.Droid$4@b968a76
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

D/NetworkMonitorImpl: Network status: onAvailable
D/NetworkMonitorImpl: Network status changed: true
I/SQLiteConnection: Database keying operation returned:0
D/WM-SystemJobScheduler: Scheduling work ID 4018565d-7f0b-403c-b73c-8a5aebe674d1 (com.nextcloud.talk.jobs.AccountRemovalWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 4018565d-7f0b-403c-b73c-8a5aebe674d1
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37 (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37
I/SQLiteConnection: Database keying operation returned:0
D/WM-SystemJobScheduler: Scheduling work ID ecdaaea1-0c67-485f-b104-ddae445c8d92 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-GreedyScheduler: Starting tracking for ecdaaea1-0c67-485f-b104-ddae445c8d92
I/ConversationsListActivity: onCreate
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=4018565d-7f0b-403c-b73c-8a5aebe674d1, generation=0)
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
E/BaseActivity: No user found for id 0
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=4018565d-7f0b-403c-b73c-8a5aebe674d1, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ecdaaea1-0c67-485f-b104-ddae445c8d92, generation=0)
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.AccountRemovalWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=4018565d-7f0b-403c-b73c-8a5aebe674d1, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.CapabilitiesSyncWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Work WorkGenerationalId(workSpecId=2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37, generation=0) is already enqueued for processing
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=ecdaaea1-0c67-485f-b104-ddae445c8d92, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=ecdaaea1-0c67-485f-b104-ddae445c8d92, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=ecdaaea1-0c67-485f-b104-ddae445c8d92, generation=0) is already enqueued for processing
I/ServerSelectionActivity: onCreate
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ServerSelectionActivity: onResume
D/BaseActivity: onResume: pendingLockCheck=true activity=ServerSelectionActivity
D/BaseActivity: lockScreenIfConditionsApply: isKeyguardSecure=true isScreenLocked=false
droid: focus com.google.android.material.textfield.TextInputEditText{3fbfa96 id 7f0a036d}
D/ConversationsListActivity: onDestroy
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.ConversationsSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ]
D/ConversationsSyncWorker: App is in the foreground, skipping the background conversation sync
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=4018565d-7f0b-403c-b73c-8a5aebe674d1, class=com.nextcloud.talk.jobs.AccountRemovalWorker, tags={ com.nextcloud.talk.jobs.AccountRemovalWorker } ]
I/WM-WorkerWrapper: Setting status to enqueued for 51c68d39-66cc-498f-b0ee-4bacf561c687
D/WM-Processor: s36 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37 executed; reschedule = false
D/WM-SystemJobService: 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ecdaaea1-0c67-485f-b104-ddae445c8d92, class=com.nextcloud.talk.jobs.ConversationsSyncWorker, tags={ com.nextcloud.talk.jobs.ConversationsSyncWorker } ]
D/WM-Processor: s36 4018565d-7f0b-403c-b73c-8a5aebe674d1 executed; reschedule = false
D/WM-SystemJobService: 4018565d-7f0b-403c-b73c-8a5aebe674d1 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37
D/WM-Processor: s36 ecdaaea1-0c67-485f-b104-ddae445c8d92 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=ecdaaea1-0c67-485f-b104-ddae445c8d92, generation=0)
D/WM-SystemJobService: ecdaaea1-0c67-485f-b104-ddae445c8d92 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 2b2d3cc6-557b-4dfc-b2d1-af8e8a37fe37 (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 51c68d39-66cc-498f-b0ee-4bacf561c687 (com.nextcloud.talk.jobs.CapabilitiesSyncWorker), Job ID 3
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=51c68d39-66cc-498f-b0ee-4bacf561c687, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ecdaaea1-0c67-485f-b104-ddae445c8d92 (com.nextcloud.talk.jobs.ConversationsSyncWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 51c68d39-66cc-498f-b0ee-4bacf561c687
D/WM-GreedyScheduler: Cancelling work ID 4018565d-7f0b-403c-b73c-8a5aebe674d1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=51c68d39-66cc-498f-b0ee-4bacf561c687, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=51c68d39-66cc-498f-b0ee-4bacf561c687, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.CapabilitiesSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=51c68d39-66cc-498f-b0ee-4bacf561c687, class=com.nextcloud.talk.jobs.CapabilitiesSyncWorker, tags={ com.nextcloud.talk.jobs.CapabilitiesSyncWorker } ]
I/WM-WorkerWrapper: Setting status to enqueued for 02b30af2-17ee-4e75-80f9-d6c7d6eda97e
D/WM-Processor: s36 51c68d39-66cc-498f-b0ee-4bacf561c687 executed; reschedule = false
D/WM-SystemJobService: 51c68d39-66cc-498f-b0ee-4bacf561c687 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 51c68d39-66cc-498f-b0ee-4bacf561c687
D/WM-SystemJobScheduler: Scheduling work ID 02b30af2-17ee-4e75-80f9-d6c7d6eda97e (com.nextcloud.talk.jobs.SignalingSettingsWorker), Job ID 4
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=02b30af2-17ee-4e75-80f9-d6c7d6eda97e, generation=0)
D/WM-GreedyScheduler: Starting work for 02b30af2-17ee-4e75-80f9-d6c7d6eda97e
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=02b30af2-17ee-4e75-80f9-d6c7d6eda97e, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=02b30af2-17ee-4e75-80f9-d6c7d6eda97e, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.SignalingSettingsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=02b30af2-17ee-4e75-80f9-d6c7d6eda97e, class=com.nextcloud.talk.jobs.SignalingSettingsWorker, tags={ com.nextcloud.talk.jobs.SignalingSettingsWorker } ]
I/WM-WorkerWrapper: Setting status to enqueued for b3e560d2-e9fc-42ed-9826-7a539f666505
D/WM-Processor: s36 02b30af2-17ee-4e75-80f9-d6c7d6eda97e executed; reschedule = false
D/WM-SystemJobService: 02b30af2-17ee-4e75-80f9-d6c7d6eda97e executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 02b30af2-17ee-4e75-80f9-d6c7d6eda97e
D/WM-SystemJobScheduler: Scheduling work ID b3e560d2-e9fc-42ed-9826-7a539f666505 (com.nextcloud.talk.jobs.WebsocketConnectionsWorker), Job ID 5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b3e560d2-e9fc-42ed-9826-7a539f666505, generation=0)
D/WM-GreedyScheduler: Starting work for b3e560d2-e9fc-42ed-9826-7a539f666505
D/WM-Processor: s36: processing WorkGenerationalId(workSpecId=b3e560d2-e9fc-42ed-9826-7a539f666505, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=b3e560d2-e9fc-42ed-9826-7a539f666505, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.nextcloud.talk.jobs.WebsocketConnectionsWorker
D/WebsocketConnectionsWorker: WebsocketConnectionsWorker started 
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b3e560d2-e9fc-42ed-9826-7a539f666505, class=com.nextcloud.talk.jobs.WebsocketConnectionsWorker, tags={ com.nextcloud.talk.jobs.WebsocketConnectionsWorker } ]
D/WM-Processor: s36 b3e560d2-e9fc-42ed-9826-7a539f666505 executed; reschedule = false
D/WM-SystemJobService: b3e560d2-e9fc-42ed-9826-7a539f666505 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b3e560d2-e9fc-42ed-9826-7a539f666505
D/ProfileInstaller: Installing profile for com.nextcloud.talk2
droid-missing: android.security.KeyChain.choosePrivateKeyAlias()
```
