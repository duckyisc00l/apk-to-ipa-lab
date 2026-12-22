# Android-lite: FDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 96 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.2M
dex2jar: 3 dex files -> 24530 classes
ctorfix: 825 interface-method calls fixed in 431 classes
ctorfix: 30 super calls on indirect superinterfaces routed through a direct one in 28 classes
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2367 shared return tails copied onto their paths in 1736 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 763 with too small a max stack, 775 new arrays given a slot of their own
ctorfix: 4 constructors put back in 4 classes
app classes: 24523 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 32 missing methods rewritten, 2 without helper, 94 classes absent from the rt
java resources: 161 files from the APK added to app.jar
coverage: 99.1% (32563 of 32857 framework uses), 54 missing classes, 120 missing members
type limit: already in MobiVM's compiler
sootcheck: 24960 classes, 126398 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothDevice (10)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.text.Annotation (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.RemoteAction (4)
- android.bluetooth.BluetoothSocket (4)
- android.net.wifi.WifiConfiguration (4)
- android.view.InputDevice$MotionRange (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.bluetooth.BluetoothClass (3)
- android.os.DropBoxManager$Entry (3)
- android.telephony.PhoneNumberUtils (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
verify: 0 of 126398 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 74 classes generated (100 overrides inherited from the runtime), 123 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.LocaleList.matchesLanguageAndScript()

## Exploring (taps on the app's screens)
- tap 'Fetching app repositories…' -> nothing changed
- tap 'F-Droid' -> nothing changed
- tap 'Discover' -> the screen changed
- tap 'Search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 8 views measured
- one-view relayout: 0.28 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 34.0 ms, worst 342.4 ms over 4 taps
- frame rate after taps: 57.3 fps (16 of 360 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID e43a18ee-18b2-4f7d-89eb-62eae54af848Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 4f01d315-594b-427c-9312-c20201a5d1e2Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FDroidDatabase: Finished initial setup
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 1438303a-9a94-4c9c-a462-c9d6d311d061Job ID 2
D/WM-GreedyScheduler: Starting work for 1438303a-9a94-4c9c-a462-c9d6d311d061
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=1438303a-9a94-4c9c-a462-c9d6d311d061, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (1438303a-9a94-4c9c-a462-c9d6d311d061) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 1438303a-9a94-4c9c-a462-c9d6d311d061, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 1438303a-9a94-4c9c-a462-c9d6d311d061, notificationType :-1)

## Not covered yet: Android parts the app called while running (calls)
- android.os.LocaleList.matchesLanguageAndScript() (2)
