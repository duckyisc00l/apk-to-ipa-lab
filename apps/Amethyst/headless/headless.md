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
- tap 'nsec, npub or bunker://' -> nothing changed; keyboard came up, typed text didn't show
- tap 'Tor Settings' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 53.0 ms, worst 75.9 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vitorpamplona.amethyst density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/PrivacyLockSettings: Could not read the privacy lock settings
bj5: lateinit property instance has not been initialized
	at p3h.x(Unknown Source)
	at qxd.f(Unknown Source)
	at eb.w(Unknown Source)
	at eb.c(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at ff6.a(Unknown Source)
	at mt1.w(Unknown Source)
	at mt1.n(Unknown Source)
	at o67.a(Unknown Source)
	at oc5.D(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at p67.w(Unknown Source)
	at p67.c(Unknown Source)
	at o4o.b(Unknown Source)
	at k62.w(Unknown Source)
	at k62.c(Unknown Source)
	at oz2.i0(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at aha.z(Unknown Source)
	at aha.k0(Unknown Source)
	at x67.w(Unknown Source)
	at x67.c(Unknown Source)
	at oz2.i0(Unknown Source)
	at i77.i(Unknown Source)
	at bm.G(Unknown Source)
	at bm.w(Unknown Source)
	at bm.n(Unknown Source)
	at k4.a(Unknown Source)
	at r76.V(Unknown Source)
	at ec5.P(Unknown Source)
	at eb1.w(Unknown Source)
	at o92.f(Unknown Source)
	at bv7.run(Unknown Source)
	at qla.run(Unknown Source)
	at xkp.run(Unknown Source)
	at xt6.run(Unknown Source)

E/UiSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
E/TorSettingsStore: Error reading DataStore preferences: lateinit property instance has not been initialized
E/TorSettingsStore: Error reading lastBypassApprovalMs: lateinit property instance has not been initialized
E/RelayGroupAdminCache: Error reading cached group admins: lateinit property instance has not been initialized
E/DrawerSectionCollapsePrefs: Error reading collapsed drawer sections: lateinit property instance has not been initialized
E/RelayGroupDeletionPrefs: Error reading deleted channels: lateinit property instance has not been initialized
E/PaneWidthPrefs: Error reading pane widths: lateinit property instance has not been initialized
E/DockLayoutPrefs: Error reading the dock layout
bj5: lateinit property instance has not been initialized
	at p3h.x(Unknown Source)
	at qxd.f(Unknown Source)
	at eb.w(Unknown Source)
	at eb.c(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at tkq.w(Unknown Source)
	at tkq.n(Unknown Source)
	at ff6.a(Unknown Source)
	at mt1.w(Unknown Source)
	at mt1.n(Unknown Source)
	at o67.a(Unknown Source)
	at oc5.D(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at p67.w(Unknown Source)
	at p67.c(Unknown Source)
	at o4o.b(Unknown Source)
	at k62.w(Unknown Source)
	at k62.c(Unknown Source)
	at oz2.i0(Unknown Source)
	at v46.w(Unknown Source)
	at v46.n(Unknown Source)
	at itb.T(Unknown Source)
	at fob.b1(Unknown Source)
	at aha.z(Unknown Source)
	at aha.k0(Unknown Source)
	at x67.w(Unknown Source)
	at x67.c(Unknown Source)
	at oz2.i0(Unknown Source)
	at i77.i(Unknown Source)
	at bm.G(Unknown Source)
	at bm.w(Unknown Source)
	at bm.n(Unknown Source)
	at k4.a(Unknown Source)
	at r76.V(Unknown Source)
	at c08.c(Unknown Source)
	at f7.w(Unknown Source)
	at o92.f(Unknown Source)
	at bv7.run(Unknown Source)
	at qla.run(Unknown Source)
	at xkp.run(Unknown Source)
	at xt6.run(Unknown Source)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/MediaHttp: 127.0.0.1 total=5ms ttfb=-1ms conn=reused error=UnknownServiceException:CLEARTEXT communication to 127.0.0.1 not permitted by network security policy
droid: Conscrypt replaced by the platform TLS
droid: Conscrypt replaced by the platform TLS
D/WM-SystemJobScheduler: Scheduling work ID 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66 (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
D/WM-GreedyScheduler: Starting tracking for 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
D/WM-GreedyScheduler: Starting tracking for 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
droid: Conscrypt replaced by the platform TLS
D/WM-ConstraintTracker: wc2: initial state = true
D/WM-BrdcstRcvrCnstrntTrc: wc2: registering receiver
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid: Conscrypt replaced by the platform TLS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting tracking for 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
D/WM-GreedyScheduler: Starting tracking for 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
E/TorManager: Tor service error: Could not initialize class com.vitorpamplona.amethyst.ui.tor.ArtiNative
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: s5k: processing WorkGenerationalId(workSpecId=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, class=com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker, tags={ com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker } ]
D/WM-Processor: s5k 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=8b8f01ce-c5e8-496b-b789-8fb72e6c6b66, generation=0)
D/WM-SystemJobService: 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66
D/WM-SystemJobScheduler: Scheduling work ID 8b8f01ce-c5e8-496b-b789-8fb72e6c6b66 (com.vitorpamplona.amethyst.service.wot.TrustNetworkSyncWorker), Job ID 0
D/WM-BrdcstRcvrCnstrntTrc: wc2: unregistering receiver
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: Conscrypt replaced by the platform TLS
D/ProfileInstaller: Installing profile for com.vitorpamplona.amethyst
bench: keyboard up for tt0 (input type 0x81, action 2)
bench: keyboard up for tt0 (input type 0x81, action 2)
```
