SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 19 views measured
- one-view relayout: 0.10 ms, 19 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.owncloud.notes density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/BrandingUtil: --- Read: shared_preference_theme_main
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/NotesRepository: Network connection established.
I/CapabilitiesWorker: Deregistering all workers with tag "capabilities"
I/CapabilitiesWorker: Registering capabilities worker running each 24 hours.
D/WM-SystemJobScheduler: Scheduling work ID 669575dd-1945-4d53-b44c-834b09b13bb5Job ID 0
D/WM-GreedyScheduler: Starting tracking for 669575dd-1945-4d53-b44c-834b09b13bb5
I/FloatingActionButton: Setting a custom background is not supported.
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EcosystemManager: receive account started
D/EcosystemManager: received intent action is not matching
W/MainActivity: handleEcosystemIntent: Cannot complete action: received unexpected data
V/BrandingUtil: --- Read: shared_preference_theme_main
V/BrandingUtil: --- Read: shared_preference_theme_main
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
V/NotesDatabase: NotesDatabase created.
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
W/RecyclerView: No adapter attached; skipping layout
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=669575dd-1945-4d53-b44c-834b09b13bb5, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/NotesRepository: Network connection established with WiFi
D/NotesRepository: Network connection established.
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=669575dd-1945-4d53-b44c-834b09b13bb5, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=669575dd-1945-4d53-b44c-834b09b13bb5, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=669575dd-1945-4d53-b44c-834b09b13bb5, generation=0) is already enqueued for processing
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-WorkerWrapper: Starting work for it.niedermann.owncloud.notes.persistence.CapabilitiesWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=669575dd-1945-4d53-b44c-834b09b13bb5, tags={ it.niedermann.owncloud.notes.persistence.CapabilitiesWorker } ]
D/WM-Processor: Processor 669575dd-1945-4d53-b44c-834b09b13bb5 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=669575dd-1945-4d53-b44c-834b09b13bb5, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 669575dd-1945-4d53-b44c-834b09b13bb5
D/WM-SystemJobService: 669575dd-1945-4d53-b44c-834b09b13bb5 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 669575dd-1945-4d53-b44c-834b09b13bb5Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for it.niedermann.owncloud.notes
```
