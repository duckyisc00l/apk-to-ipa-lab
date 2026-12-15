SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Amethyst' -> nothing changed
- tap 'or' -> nothing changed
- tap 'nsec, npub or bunker://' -> nothing changed; keyboard came up, typed text showed
- tap 'Tor Settings' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vitorpamplona.amethyst density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/TorSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
E/UiSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
W/PrivacyLockSettings: Could not read the privacy lock settings
n05: lateinit property instance has not been initialized
	at w50.Z(Unknown Source)
	at i6c.f(Unknown Source)
	at v9.w(Unknown Source)
	at v9.c(Unknown Source)
	at f0l.w(Unknown Source)
	at f0l.n(Unknown Source)
	at sca.q0(Unknown Source)
	at snl.q0(Unknown Source)
	at f0l.w(Unknown Source)
	at f0l.n(Unknown Source)
	at ts5.a(Unknown Source)
	at oi1.w(Unknown Source)
	at oi1.n(Unknown Source)
	at sf6.a(Unknown Source)
	at g53.G(Unknown Source)
	at a16.w(Unknown Source)
	at a16.n(Unknown Source)
	at tf6.w(Unknown Source)
	at tf6.c(Unknown Source)
	at xpk.b(Unknown Source)
	at sv1.w(Unknown Source)
	at sv1.c(Unknown Source)
	at iog.S(Unknown Source)
	at a16.w(Unknown Source)
	at a16.n(Unknown Source)
	at sca.q0(Unknown Source)
	at snl.q0(Unknown Source)
	at yi0.E(Unknown Source)
	at yi0.B0(Unknown Source)
	at gnj.w(Unknown Source)
	at ry1.f(Unknown Source)
	at e17.run(Unknown Source)
	at ad9.run(Unknown Source)
	at uyl.run(Unknown Source)
	at s46.run(Unknown Source)

E/TorSettingsStore: Error reading lastBypassApprovalMs: lateinit property instance has not been initialized
E/RelayGroupDeletionPrefs: Error reading deleted channels: lateinit property instance has not been initialized
E/RelayGroupAdminCache: Error reading cached group admins: lateinit property instance has not been initialized
E/DrawerSectionCollapsePrefs: Error reading collapsed drawer sections: lateinit property instance has not been initialized
E/PaneWidthPrefs: Error reading pane widths: lateinit property instance has not been initialized
E/NotifPanelCollapsePrefs: Error reading notification panel collapse: lateinit property instance has not been initialized
E/TorManager: Tor service error: no arti_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/MediaHttp: 127.0.0.1 total=21ms ttfb=-1ms conn=reused error=UnknownServiceException:CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
D/WM-SystemJobScheduler: Scheduling work ID 74afda11-10b2-45a9-aa7e-f1fc4bea48b9 (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
droid: Conscrypt replaced by the platform TLS
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-ConstraintTracker: c22: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: c22: registering receiver
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid: Conscrypt replaced by the platform TLS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: Conscrypt replaced by the platform TLS
droid: Conscrypt replaced by the platform TLS
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-GreedyScheduler: Starting tracking for 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: xah: processing WorkGenerationalId(workSpecId=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, generation=0) is already enqueued for processing
droid: Conscrypt replaced by the platform TLS
D/WM-WorkerWrapper: Starting work for com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, class=com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker, tags={ com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker } ]
D/WM-Processor: xah 74afda11-10b2-45a9-aa7e-f1fc4bea48b9 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=74afda11-10b2-45a9-aa7e-f1fc4bea48b9, generation=0)
D/WM-SystemJobService: 74afda11-10b2-45a9-aa7e-f1fc4bea48b9 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 74afda11-10b2-45a9-aa7e-f1fc4bea48b9
D/WM-SystemJobScheduler: Scheduling work ID 74afda11-10b2-45a9-aa7e-f1fc4bea48b9 (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-BrdcstRcvrCnstrntTrc: c22: unregistering receiver
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for com.vitorpamplona.amethyst
bench: keyboard up for bl0 (input type 0x81, action 2)
bench: keyboard up for bl0 (input type 0x81, action 2)
```
