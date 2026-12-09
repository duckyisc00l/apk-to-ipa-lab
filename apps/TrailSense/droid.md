# Android-lite: TrailSense

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 6768 classes
ctorfix: 172 interface-method calls fixed in 100 classes
ctorfix: 18 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 964 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 247 with too small a max stack
ctorfix: 970 constructors put back in 923 classes
app classes: 6893 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 50
compat: 25 missing methods rewritten, 2 without helper, 7 classes absent from the rt
java resources: 109 files from the APK added to app.jar
coverage: 97.7% (63188 of 64665 framework uses), 141 missing classes, 258 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (113)
- android.hardware.camera2.CaptureResult (86)
- android.widget.PopupMenu (48)
- android.hardware.camera2.CaptureRequest (44)
- android.media.Image (37)
- android.graphics.SurfaceTexture (31)
- android.graphics.BitmapRegionDecoder (29)
- android.hardware.camera2.CameraManager (28)
- android.hardware.camera2.CameraAccessException (25)
- android.media.Image$Plane (24)
- android.hardware.camera2.CameraDevice (23)
- android.app.ApplicationExitInfo (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.CamcorderProfile (14)
- android.hardware.camera2.params.OutputConfiguration (13)
- android.print.PrintDocumentInfo$Builder (13)
- android.provider.DocumentsContract (13)
- android.graphics.pdf.PdfRenderer$Page (12)
- android.hardware.camera2.params.StreamConfigurationMap (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageReader (12)
- android.media.ImageWriter (12)
autostub: 179 classes generated (236 overrides inherited from the runtime), 253 members added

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

## Not covered yet: Android parts the app called while running (calls)
- system service android.hardware.camera2.CameraManager (2)
- android.widget.TextView.getMovementMethod() (2)
- android.text.util.Linkify.addLinks() (2)
- android.hardware.camera2.CameraManager$TorchCallback.<init> (2)
