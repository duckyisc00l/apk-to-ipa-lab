# Android-lite: FDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 24530 classes
ctorfix: 825 interface-method calls fixed in 431 classes
ctorfix: 30 super calls on indirect superinterfaces routed through a direct one in 28 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 763 with too small a max stack
ctorfix: 4 constructors put back in 4 classes
app classes: 24525 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 2 missing methods rewritten, 19 without helper, 109 classes absent from the rt
java resources: 161 files from the APK added to app.jar
coverage: 97.5% (32024 of 32858 framework uses), 92 missing classes, 288 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera$Parameters (40)
- android.app.SearchableInfo (31)
- android.bluetooth.BluetoothAdapter (27)
- android.hardware.Camera (21)
- android.media.MediaMetadataRetriever (17)
- android.hardware.input.InputManager (11)
- android.bluetooth.BluetoothDevice (10)
- android.widget.Magnifier (10)
- android.view.TextureView (9)
- android.hardware.Camera$Size (8)
- android.location.Location (8)
- android.system.Os (8)
- android.view.inputmethod.InputConnectionWrapper (8)
- android.hardware.Camera$CameraInfo (7)
- android.provider.DocumentsContract (7)
- android.view.KeyCharacterMap (7)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.text.Annotation (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.SurfaceView (5)
autostub: 129 classes generated (157 overrides inherited from the runtime), 285 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fdroid.fdroid density 3.0 screen 1170x2289
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/RepoUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
I/AppUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID a496ad91-c2f9-4de5-ba50-b8593ff1350eJob ID 0
D/FDroidDatabase: Finished initial setup
D/WM-SystemJobScheduler: Scheduling work ID 63a52bc6-5afd-4e3a-b631-f9488aa5e354Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 82eaecbf-4113-4c3c-a267-5c986762a19bJob ID 2
D/WM-GreedyScheduler: Starting work for 82eaecbf-4113-4c3c-a267-5c986762a19b
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=82eaecbf-4113-4c3c-a267-5c986762a19b, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (82eaecbf-4113-4c3c-a267-5c986762a19b) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 82eaecbf-4113-4c3c-a267-5c986762a19b, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 82eaecbf-4113-4c3c-a267-5c986762a19b, notificationType :-1)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
