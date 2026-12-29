# Android-lite: Tasks

android.jar: /tmp/android-34.jar
assets: 135 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.4M
dex2jar: 2 dex files -> 12708 classes
ctorfix: 263 interface-method calls fixed in 115 classes
ctorfix: 2200 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 12182 shared return tails copied onto their paths in 2295 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 608 with too small a max stack, 522 new arrays given a slot of their own
ctorfix: 2204 constructors put back in 2143 classes
app classes: 12901 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 4; native methods with no stand-in: 191
compat: 48 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 1580 files from the APK added to app.jar
coverage: 99.3% (48950 of 49292 framework uses), 51 missing classes, 90 missing members
type limit: already in MobiVM's compiler
sootcheck: 13545 classes, 62589 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.appsearch.GenericDocument$Builder (20)
- android.view.textclassifier.TextClassification (17)
- android.graphics.Movie (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.ApplicationExitInfo (11)
- android.widget.Magnifier (10)
- android.app.appsearch.GenericDocument (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.app.ActivityManager$RecentTaskInfo (5)
- android.media.MediaDrm (5)
- android.view.RoundedCorner (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.os.OutcomeReceiver (4)
- android.view.inputmethod.InsertGesture (4)
- android.view.inputmethod.RemoveSpaceGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 62569 app methods have code the JVM cannot map
lx: translated and assembled on Linux (7.2M for both iPhone and Simulator)
autostub: 67 classes generated (81 overrides inherited from the runtime), 95 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.ContentResolver.addStatusChangeListener()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.tasks density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 7c038e53-17e0-4e26-97f1-f77039cff0a3 (org.tasks.receivers.ExternalRefreshWork), Job ID 0
D/WM-GreedyScheduler: Starting work for 7c038e53-17e0-4e26-97f1-f77039cff0a3
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ebfb9259-be82-46bf-8d12-35a6de11813f (org.tasks.scheduling.NotificationSchedulerWork), Job ID 1
D/WM-GreedyScheduler: Starting work for ebfb9259-be82-46bf-8d12-35a6de11813f
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ebfb9259-be82-46bf-8d12-35a6de11813f, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID ff963a85-f93b-4833-9620-5ed094a806e0 (org.tasks.jobs.BackupWork), Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID 540bda4e-d660-4be8-bead-a718118ceee2 (org.tasks.jobs.RemoteConfigWork), Job ID 3
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID d60931aa-a118-47f8-b121-d04233068f41 (org.tasks.jobs.UpdatePurchaseWork), Job ID 4
D/WM-GreedyScheduler: Starting work for d60931aa-a118-47f8-b121-d04233068f41
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID a26aa2b0-8b64-4e7c-8d18-c6bd4efdd723 (org.tasks.jobs.RefreshWork), Job ID 5
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-SystemJobScheduler: Scheduling work ID bdd924a5-8bf1-4693-825f-4884b452902f (org.tasks.jobs.BlogFeedWork), Job ID 6
D/WM-GreedyScheduler: Starting tracking for 540bda4e-d660-4be8-bead-a718118ceee2
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d60931aa-a118-47f8-b121-d04233068f41, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=7c038e53-17e0-4e26-97f1-f77039cff0a3, generation=0) is already enqueued for processing
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ebfb9259-be82-46bf-8d12-35a6de11813f, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.receivers.ExternalRefreshWork
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=540bda4e-d660-4be8-bead-a718118ceee2, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- android.content.ContentResolver.addStatusChangeListener() (2)
