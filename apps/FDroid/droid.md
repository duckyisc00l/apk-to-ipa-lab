# Android-lite: FDroid

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 96 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.2M
dex2jar: 3 dex files -> 24530 classes
ctorfix: 825 interface-method calls fixed in 431 classes
ctorfix: 30 super calls on indirect superinterfaces routed through a direct one in 28 classes
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 763 with too small a max stack
ctorfix: 4 constructors put back in 4 classes
app classes: 24523 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 32 missing methods rewritten, 2 without helper, 94 classes absent from the rt
java resources: 161 files from the APK added to app.jar
coverage: 99.0% (32539 of 32857 framework uses), 58 missing classes, 126 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.bluetooth.BluetoothDevice (10)
- android.widget.Magnifier (10)
- android.view.textclassifier.TextClassification (7)
- android.widget.Magnifier$Builder (7)
- android.text.Annotation (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.RemoteAction (4)
- android.bluetooth.BluetoothSocket (4)
- android.net.wifi.WifiConfiguration (4)
- android.text.PrecomputedText$Params (4)
- android.view.InputDevice$MotionRange (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.bluetooth.BluetoothClass (3)
- android.os.DropBoxManager$Entry (3)
- android.telephony.PhoneNumberUtils (3)
- android.view.ContentInfo (3)
- android.view.RoundedCorner (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
verify: 0 of 126398 app methods have code the JVM cannot map
autostub: 81 classes generated (118 overrides inherited from the runtime), 129 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.icu.util.ULocale.addLikelySubtags()

## Exploring (taps on the app's screens)
- tap 'Fetching app repositories…' -> the screen changed
- tap 'F-Droid' -> nothing changed
- tap 'Discover' -> the screen changed
- tap 'Search' -> the screen changed
- tap 'Search…' -> the screen changed; keyboard came up, typed text showed
- tap 'My apps' -> the screen changed
- tap 'Only apps available in F-Droid' -> nothing changed
- tap 'shown here' -> nothing changed
- errors after taps: 0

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
D/WM-SystemJobScheduler: Scheduling work ID cbcef6d7-e75c-4234-b3bf-cd24de9a0ce4Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 9ce0790c-d9ae-4998-acea-b36d901e3572Job ID 1
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/FDroidDatabase: Finished initial setup
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/WM-SystemJobScheduler: Scheduling work ID 02e255c3-9721-4cac-b0bb-49b4699ff735Job ID 2
D/WM-GreedyScheduler: Starting work for 02e255c3-9721-4cac-b0bb-49b4699ff735
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0)
D/WM-WorkerWrapper: Starting work for org.fdroid.repo.RepoUpdateWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=02e255c3-9721-4cac-b0bb-49b4699ff735, generation=0) is already enqueued for processing
I/WM-Processor: Moving WorkSpec (02e255c3-9721-4cac-b0bb-49b4699ff735) to the foreground
I/WM-SystemFgDispatcher: Started foreground service Intent { act=ACTION_START_FOREGROUND cmp=org.fdroid.fdroid/androidx.work.impl.foreground.SystemForegroundService (has extras) }
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 02e255c3-9721-4cac-b0bb-49b4699ff735, notificationType :-1)
D/WM-SystemFgDispatcher: Notifying with (id:1, workSpecId: 02e255c3-9721-4cac-b0bb-49b4699ff735, notificationType :-1)

## Not covered yet: Android parts the app called while running (calls)
- android.icu.util.ULocale.addLikelySubtags() (2)
