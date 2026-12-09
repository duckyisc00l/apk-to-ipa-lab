SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.security.NetworkSecurityPolicy.getInstance()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vitorpamplona.amethyst density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/UiSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
E/TorSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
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
E/TorManager: Tor service error: no arti_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/RelayGroupDeletionPrefs: Error reading deleted channels: lateinit property instance has not been initialized
E/DrawerSectionCollapsePrefs: Error reading collapsed drawer sections: lateinit property instance has not been initialized
E/RelayGroupAdminCache: Error reading cached group admins: lateinit property instance has not been initialized
E/PaneWidthPrefs: Error reading pane widths: lateinit property instance has not been initialized
E/NotifPanelCollapsePrefs: Error reading notification panel collapse: lateinit property instance has not been initialized
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.security.NetworkSecurityPolicy.getInstance()
W/MediaHttp: 127.0.0.1 total=9ms ttfb=-1ms conn=reused error=IOException:Request to 127.0.0.1 failed: java.lang.NullPointerException: Cannot invoke "android.security.NetworkSecurityPolicy.isCleartextTrafficPermitted(String)" because the return value of "android.security.NetworkSecurityPolicy.getInstance()" is null
droid: Conscrypt replaced by the platform TLS
D/WM-SystemJobScheduler: Scheduling work ID 0ac78286-e42c-44e0-b316-55e32a628d2d (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 0ac78286-e42c-44e0-b316-55e32a628d2d
D/WM-GreedyScheduler: Starting tracking for 0ac78286-e42c-44e0-b316-55e32a628d2d
D/WM-GreedyScheduler: Starting tracking for 0ac78286-e42c-44e0-b316-55e32a628d2d
E/WM-BatteryNotLowTracker: getInitialState - null intent received
D/WM-ConstraintTracker: c22: initial state = false
D/WM-BrdcstRcvrCnstrntTrc: c22: registering receiver
droid: Conscrypt replaced by the platform TLS
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid: Conscrypt replaced by the platform TLS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting tracking for 0ac78286-e42c-44e0-b316-55e32a628d2d
D/WM-GreedyScheduler: Starting tracking for 0ac78286-e42c-44e0-b316-55e32a628d2d
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0ac78286-e42c-44e0-b316-55e32a628d2d, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: xah: processing WorkGenerationalId(workSpecId=0ac78286-e42c-44e0-b316-55e32a628d2d, generation=0)
D/WM-GreedyScheduler: Constraints not met: Cancelling work ID WorkGenerationalId(workSpecId=0ac78286-e42c-44e0-b316-55e32a628d2d, generation=0)
D/WM-WorkerWrapper: Starting work for com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0ac78286-e42c-44e0-b316-55e32a628d2d, class=com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker, tags={ com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker } ]
D/WM-Processor: xah 0ac78286-e42c-44e0-b316-55e32a628d2d executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0ac78286-e42c-44e0-b316-55e32a628d2d, generation=0)
D/WM-SystemJobService: 0ac78286-e42c-44e0-b316-55e32a628d2d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 0ac78286-e42c-44e0-b316-55e32a628d2d
D/WM-SystemJobScheduler: Scheduling work ID 0ac78286-e42c-44e0-b316-55e32a628d2d (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-BrdcstRcvrCnstrntTrc: c22: unregistering receiver
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: Conscrypt replaced by the platform TLS
D/ProfileInstaller: Installing profile for com.vitorpamplona.amethyst
```
