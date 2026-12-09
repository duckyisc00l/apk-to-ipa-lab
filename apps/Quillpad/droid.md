# Android-lite: Quillpad

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 5981 classes
ctorfix: 109 interface-method calls fixed in 56 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 1074 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 369 with too small a max stack
ctorfix: 1078 constructors put back in 1022 classes
app classes: 6127 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 35 missing methods rewritten, 11 without helper, 8 classes absent from the rt
java resources: 133 files from the APK added to app.jar
coverage: 98.4% (44021 of 44750 framework uses), 71 missing classes, 250 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.media.MediaDrm (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.provider.DocumentsContract (16)
- android.transition.TransitionSet (16)
- android.view.accessibility.CaptioningManager$CaptionStyle (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.graphics.SurfaceTexture (10)
- android.media.MediaRecorder (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.TextureView (8)
- android.hardware.display.DisplayManager (7)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.KeyCharacterMap (6)
- android.view.accessibility.CaptioningManager (6)
- android.app.AppOpsManager (5)
- android.system.Os (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 106 classes generated (107 overrides inherited from the runtime), 246 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.os.Vibrator.areAllPrimitivesSupported()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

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
I/[Koin]: Started 50 definitions in 0.403 ms
D/WM-SystemJobScheduler: Scheduling work ID 5b918256-1b1d-4265-8e73-51393c14e90cJob ID 0
D/WM-GreedyScheduler: Starting work for 5b918256-1b1d-4265-8e73-51393c14e90c
D/WM-SystemJobScheduler: Scheduling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31cJob ID 1
D/WM-GreedyScheduler: Starting tracking for 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0)
D/WM-ConstraintTracker: up2: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
droid-missing: android.os.Vibrator.areAllPrimitivesSupported()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.BinCleaningWorker
D/WM-NetworkStateTracker: Network capabilities changed: android.net.NetworkCapabilities@58a55449
D/WM-WorkerWrapper: Starting work for org.qosp.notes.components.workers.SyncWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=5b918256-1b1d-4265-8e73-51393c14e90c, generation=0) is already enqueued for processing
D/ct2: syncNotes: Starting synchronization
I/ct2: syncNotes: Sync not available or disabled
D/WM-Processor: Work WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, tags={ org.qosp.notes.components.workers.SyncWorker } ]
D/ct2: deleteNotes: Permanently deleting 0 notes
D/WM-Processor: b83 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c
D/WM-SystemJobService: 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31c executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 5ccdbf5c-6a74-4dcb-9a63-8314a72dc31cJob ID 1

## Not covered yet: Android parts the app called while running (calls)
- android.os.Vibrator.areAllPrimitivesSupported() (2)
