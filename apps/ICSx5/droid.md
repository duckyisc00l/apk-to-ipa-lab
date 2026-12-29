# Android-lite: ICSx5

android.jar: /tmp/android-34.jar
assets: 7 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.4M
dex2jar: 3 dex files -> 13689 classes
ctorfix: 139 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1485 shared return tails copied onto their paths in 997 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 269 new arrays given a slot of their own
ctorfix: 143 constructors put back in 126 classes
app classes: 13709 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 296
compat: 13 missing methods rewritten, 2 without helper, 7 classes absent from the rt
java resources: 2026 files from the APK added to app.jar
coverage: 98.8% (19387 of 19622 framework uses), 41 missing classes, 75 missing members
type limit: already in MobiVM's compiler
sootcheck: 14146 classes, 78889 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (15)
- android.content.EntityIterator (10)
- android.widget.Magnifier (10)
- android.app.RemoteAction (8)
- android.content.Entity (8)
- android.widget.Magnifier$Builder (7)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.content.AbstractThreadedSyncAdapter (5)
- android.content.Entity$NamedContentValues (4)
- android.provider.CalendarContract$CalendarEntity (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.text.Annotation (3)
- android.view.ScrollCaptureSession (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
verify: 0 of 78883 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.5M for both iPhone and Simulator)
autostub: 62 classes generated (45 overrides inherited from the runtime), 77 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.util.function.Function)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.ContentResolver.setIsSyncable()
- android.content.ContentResolver.setSyncAutomatically()

## Exploring (taps on the app's screens)
- tap 'open a Webcal URL.' -> opened a dialog
- tap 'Open-Source Information' -> opened a dialog
- tap 'We're happy that you use ICSx⁵' -> opened a dialog
- tap 'open-source software (GPLv3).' -> opened a dialog
- tap 'was and still is much work to' -> opened a dialog
- tap 'maintain ICSx⁵, please conside' -> opened a dialog
- tap 'MAYBE LATER' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 17 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 1.6 ms, worst 14.9 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start at.bitfire.icsdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID d440cd5f-e7bc-4fe8-914d-1c3c56092493Job ID 0
D/WM-GreedyScheduler: Starting tracking for d440cd5f-e7bc-4fe8-914d-1c3c56092493
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=d440cd5f-e7bc-4fe8-914d-1c3c56092493, generation=0)
I/icsx5: Account not found, creating
droid-missing: android.content.ContentResolver.setIsSyncable()
droid-missing: android.content.ContentResolver.setSyncAutomatically()
D/WM-SystemJobScheduler: Scheduling work ID 30db57e4-c689-4dd5-b450-8e9d26cef528Job ID 1

## Not covered yet: Android parts the app called while running (calls)
- android.content.ContentResolver.setSyncAutomatically() (2)
- android.content.ContentResolver.setIsSyncable() (2)
