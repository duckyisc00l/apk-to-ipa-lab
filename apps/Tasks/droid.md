# Android-lite: Tasks

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 134 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.3M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 11881 classes
ctorfix: 284 interface-method calls fixed in 123 classes
ctorfix: 2069 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 666 with too small a max stack
ctorfix: 2073 constructors put back in 2009 classes
app classes: 12072 (dropped 6 that the runtime provides)
native methods given Java bodies: 22; library loads routed: 4; native methods with no stand-in: 191
compat: 49 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 1575 files from the APK added to app.jar
coverage: 99.1% (48874 of 49312 framework uses), 67 missing classes, 122 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.appsearch.GenericDocument$Builder (21)
- android.view.textclassifier.TextClassification (17)
- android.graphics.Movie (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.ApplicationExitInfo (11)
- android.widget.Magnifier (10)
- android.app.appfunctions.ExecuteAppFunctionRequest (9)
- android.app.appsearch.GenericDocument (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.os.OutcomeReceiver (4)
- android.text.PrecomputedText$Params (4)
- android.view.inputmethod.InsertGesture (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 59080 app methods have code the JVM cannot map
autostub: 90 classes generated (107 overrides inherited from the runtime), 128 members added, 0 filled in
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

## Missing Android features hit
- android.content.ContentResolver.addStatusChangeListener()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.tasks density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: android.content.ContentResolver.addStatusChangeListener()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 360875aa-2c65-422b-b60a-9d4d9ef73dc5 (org.tasks.scheduling.NotificationSchedulerWork), Job ID 0
D/WM-GreedyScheduler: Starting work for 360875aa-2c65-422b-b60a-9d4d9ef73dc5
D/WM-SystemJobScheduler: Scheduling work ID 7b09983c-1b91-4c2e-8cc0-e9d6dd008bd7 (org.tasks.jobs.BackupWork), Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 506bf60c-c38c-4c1c-84f1-13c1cc12e326 (org.tasks.jobs.RemoteConfigWork), Job ID 2
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID c6ee5b55-70ba-4e09-b417-6b7dfea1806d (org.tasks.jobs.UpdatePurchaseWork), Job ID 3
D/WM-GreedyScheduler: Starting work for c6ee5b55-70ba-4e09-b417-6b7dfea1806d
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID 04361c6e-9aba-409c-8d27-67b606e36870 (org.tasks.jobs.RefreshWork), Job ID 4
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-SystemJobScheduler: Scheduling work ID 3fdfc2b0-cf48-49f3-bca0-db053580b02b (org.tasks.jobs.BlogFeedWork), Job ID 5
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0)
D/WM-GreedyScheduler: Starting tracking for 506bf60c-c38c-4c1c-84f1-13c1cc12e326
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=506bf60c-c38c-4c1c-84f1-13c1cc12e326, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c6ee5b55-70ba-4e09-b417-6b7dfea1806d, generation=0)
D/WM-WorkerWrapper: Starting work for org.tasks.scheduling.NotificationSchedulerWork
D/WM-WorkerWrapper: Starting work for org.tasks.jobs.UpdatePurchaseWork
D/WM-Processor: Work WorkGenerationalId(workSpecId=360875aa-2c65-422b-b60a-9d4d9ef73dc5, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-SystemJobScheduler: Scheduling work ID df87aab0-740c-44a8-9c01-4caff6f1e282 (org.tasks.receivers.ExternalRefreshWork), Job ID 6

## Not covered yet: Android parts the app called while running (calls)
- android.content.ContentResolver.addStatusChangeListener() (2)
