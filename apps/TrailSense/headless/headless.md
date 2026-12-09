SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service android.hardware.camera2.CameraManager
- android.text.util.Linkify.addLinks()
- android.widget.TextView.getMovementMethod()
- android.hardware.camera2.CameraManager$TorchCallback.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 17 views measured
- one-view relayout: 0.38 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kylecorry.trail_sense density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service android.hardware.camera2.CameraManager
I/TrailSenseApplication: App started
I/PreferenceMigrator: Migrating preferences from version 0 to 40
D/WM-SystemJobScheduler: Scheduling work ID 01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID 0d4a60a3-2509-4aa5-b316-41a9a5764b55 (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 0d4a60a3-2509-4aa5-b316-41a9a5764b55
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=0d4a60a3-2509-4aa5-b316-41a9a5764b55, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
droid-missing: android.text.util.Linkify.addLinks()
droid-missing: android.widget.TextView.getMovementMethod()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.hardware.camera2.CameraManager$TorchCallback.<init>
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0d4a60a3-2509-4aa5-b316-41a9a5764b55, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=0d4a60a3-2509-4aa5-b316-41a9a5764b55, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
I/RepoCleanupWorker: Cleaned up repositories in 13ms with 0 failures
D/WM-Processor: yq3 01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef executed; reschedule = false
D/WM-SystemJobService: 01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 01e9af5c-01a3-4e2c-98a0-8f8d2d7c4bef
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0d4a60a3-2509-4aa5-b316-41a9a5764b55, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 0d4a60a3-2509-4aa5-b316-41a9a5764b55 executed; reschedule = false
D/WM-SystemJobService: 0d4a60a3-2509-4aa5-b316-41a9a5764b55 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 0d4a60a3-2509-4aa5-b316-41a9a5764b55
D/WM-SystemJobScheduler: Scheduling work ID 0d4a60a3-2509-4aa5-b316-41a9a5764b55 (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/ProfileInstaller: Installing profile for com.kylecorry.trail_sense
```
