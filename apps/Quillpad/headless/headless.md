SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'New Color Scheme' -> nothing changed
- tap 'Options' -> nothing changed
- tap '🟢' -> nothing changed
- tap 'More color options for notes (' -> nothing changed
- tap 'Purple, Brown, Gray)' -> nothing changed
- tap 'Two new themes for the app (Re' -> nothing changed
- tap 'Improved performance and bug f' -> nothing changed
- tap 'Continue' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 13.8 ms, worst 180.9 ms over 8 taps
- frame rate after taps: 59.3 fps (9 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.quillpad density 3.0 screen 1170x2289
D/App: attachBaseContext: Initializing ACRA
I/m: ACRA is enabled for io.github.quillpad, initializing...
I/m: ACRA is disabled for io.github.quillpad
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/[Koin]: [init] declare Android Context
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: Started 50 definitions in 0.34 ms
D/WM-SystemJobScheduler: Scheduling work ID 116d3952-54ff-41eb-9a97-bcfde94e161fJob ID 0
D/WM-GreedyScheduler: Starting work for 116d3952-54ff-41eb-9a97-bcfde94e161f
D/WM-SystemJobScheduler: Scheduling work ID 77decde5-e12b-414b-9a4a-6116db235aadJob ID 1
D/WM-GreedyScheduler: Starting tracking for 77decde5-e12b-414b-9a4a-6116db235aad
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=116d3952-54ff-41eb-9a97-bcfde94e161f, generation=0)
D/WM-ConstraintTracker: up2: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=116d3952-54ff-41eb-9a97-bcfde94e161f, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.BinCleaningWorker
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@4af46df3
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.SyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=116d3952-54ff-41eb-9a97-bcfde94e161f, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0) is already enqueued for processing
D/ct2: syncNotes: Starting synchronization
I/ct2: syncNotes: Sync not available or disabled
D/ct2: deleteNotes: Permanently deleting 0 notes
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=77decde5-e12b-414b-9a4a-6116db235aad, tags={ org.qosp.notes.components.workers.SyncWorker } ]
D/WM-Processor: b83 77decde5-e12b-414b-9a4a-6116db235aad executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 77decde5-e12b-414b-9a4a-6116db235aad
D/WM-SystemJobService: 77decde5-e12b-414b-9a4a-6116db235aad executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 77decde5-e12b-414b-9a4a-6116db235aadJob ID 1
D/WM-NetworkStateTracker: Unregistering network callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=116d3952-54ff-41eb-9a97-bcfde94e161f, tags={ org.qosp.notes.components.workers.BinCleaningWorker } ]
D/WM-Processor: b83 116d3952-54ff-41eb-9a97-bcfde94e161f executed; reschedule = false
D/WM-SystemJobService: 116d3952-54ff-41eb-9a97-bcfde94e161f executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 116d3952-54ff-41eb-9a97-bcfde94e161f
D/WM-SystemJobScheduler: Scheduling work ID 116d3952-54ff-41eb-9a97-bcfde94e161fJob ID 0
droid: 1 widget provider(s) drawing their iPhone widgets
D/NotesWidgetFactory: Loaded 0 notes
droid: widget org_qosp_notes_ui_widget_NotesWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 32 ms
D/NotesWidgetFactory: Loaded 0 notes
droid: widget org_qosp_notes_ui_widget_NotesWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
D/NotesWidgetFactory: Loaded 0 notes
droid: widget org_qosp_notes_ui_widget_NotesWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
D/ProfileInstaller: Installing profile for io.github.quillpad
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ct2: discardEmptyNotes: Found 0 empty notes to discard
D/ct2: deleteNotes: Permanently deleting 0 notes
```
