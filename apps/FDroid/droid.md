# Android-lite: FDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 24530 classes
ctorfix: 825 interface-method calls fixed in 431 classes
ctorfix: 30 super calls on indirect superinterfaces routed through a direct one in 28 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 763 with too small a max stack
ctorfix: 4 constructors put back in 4 classes
app classes: 24525 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 20 missing methods rewritten, 8 without helper, 100 classes absent from the rt
java resources: 161 files from the APK added to app.jar
coverage: 97.6% (32064 of 32856 framework uses), 88 missing classes, 282 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera$Parameters (40)
- android.app.SearchableInfo (31)
- android.bluetooth.BluetoothAdapter (27)
- android.hardware.Camera (21)
- android.hardware.input.InputManager (11)
- android.bluetooth.BluetoothDevice (10)
- android.widget.Magnifier (10)
- android.view.TextureView (9)
- android.hardware.Camera$Size (8)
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
- android.view.inputmethod.InputContentInfo (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.RemoteAction (4)
autostub: 123 classes generated (143 overrides inherited from the runtime), 281 members added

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
I/ACRA: ACRA is enabled for org.fdroid.fdroid, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/RepoUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
I/AppUpdateWorker: scheduleOrCancel: enqueueUniquePeriodicWork
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID dbd2de00-86b3-4873-8b2e-53c36f748dfbJob ID 0
D/FDroidDatabase: Finished initial setup
D/WM-SystemJobScheduler: Scheduling work ID 545838f8-27a1-4c6c-8bec-c8a93e8d24ebJob ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 54f64104-d8bd-4ed2-85b3-46820bede6c1Job ID 2
D/WM-GreedyScheduler: Starting work for 54f64104-d8bd-4ed2-85b3-46820bede6c1
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=54f64104-d8bd-4ed2-85b3-46820bede6c1, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (54f64104-d8bd-4ed2-85b3-46820bede6c1) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 54f64104-d8bd-4ed2-85b3-46820bede6c1, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 54f64104-d8bd-4ed2-85b3-46820bede6c1, notificationType :-1)
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
