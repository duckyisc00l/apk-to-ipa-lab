# Android-lite: Droidify

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: 2 dex files -> 7015 classes
ctorfix: 1441 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1445 constructors put back in 1371 classes
app classes: 7200 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 99.3% (45420 of 45756 framework uses), 57 missing classes, 117 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (16)
- android.content.pm.PermissionInfo (12)
- android.widget.Magnifier (10)
- android.media.ImageWriter (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.drm.DrmManagerClient (6)
- android.media.MediaDrm (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.content.pm.PermissionGroupInfo (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
verify: 0 of 38325 app methods have code the JVM cannot map
autostub: 75 classes generated (95 overrides inherited from the runtime), 117 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Droid-ify' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'Explore' -> nothing changed
- tap 'All apps' -> the screen changed
- tap 'No available apps' -> nothing changed
- tap 'F-Droid' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 5 ms, 0 over 16 ms
- full relayout: 1.2 ms, 49 views measured
- one-view relayout: 0.21 ms, 26 views measured

## Notes (system actions)
- notify Downloading: Downloading reproducibility logs
- notify Downloading: Downloading reproducibility logs
- notify Couldn't sync F-Droid: Index couldn't be validated: index.jar must be signed by a single code signer
- notify Couldn't sync IzzyOnDroid F-Droid repository: Index couldn't be validated: index.jar must be signed by a single code signer

## Log (last 200 lines)
```
droid: start com.looker.droidify density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/CleanUpWorker: Periodic work enqueued with duration: 12h
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0997911a-e6a2-424c-bdd3-996427f25b91Job ID 0
D/WM-GreedyScheduler: Starting work for 0997911a-e6a2-424c-bdd3-996427f25b91
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID c67db92f-5cca-4101-a2b0-97fa87a9175cJob ID 1
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0)
D/WM-GreedyScheduler: Starting work for c67db92f-5cca-4101-a2b0-97fa87a9175c
D/WM-WorkerWrapper: Starting work for com.looker.droidify.work.CleanUpWorker
I/CleanUpWorker: doWork: Started Cleanup
D/WM-SystemJobScheduler: Scheduling work ID 1f50fa25-7b0b-46aa-a9af-0a612e56348dJob ID 2
D/WM-GreedyScheduler: Starting work for 1f50fa25-7b0b-46aa-a9af-0a612e56348d
D/WM-Processor: Work WorkGenerationalId(workSpecId=0997911a-e6a2-424c-bdd3-996427f25b91, generation=0) is already enqueued for processing
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c67db92f-5cca-4101-a2b0-97fa87a9175c, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c67db92f-5cca-4101-a2b0-97fa87a9175c, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
