# Android-lite: GitNex

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 81 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.8M
dex2jar: 2 dex files -> 4362 classes
ctorfix: 11 interface-method calls fixed in 10 classes
ctorfix: 666 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 748 shared return tails copied onto their paths in 378 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 182 with too small a max stack, 263 new arrays given a slot of their own
ctorfix: 669 constructors put back in 626 classes
app classes: 4478 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 25
compat: 38 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 99.7% (51277 of 51437 framework uses), 23 missing classes, 69 missing members
type limit: already in MobiVM's compiler
sootcheck: 5122 classes, 27935 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.RoundedCorner (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.MediaDrm (3)
- android.os.DropBoxManager$Entry (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.net.ssl.EchConfigList (2)
- android.net.ssl.EchConfigMismatchException (2)
- android.os.DropBoxManager (2)
- android.text.style.TtsSpan$Builder (2)
- android.view.textclassifier.TextClassificationManager (2)
- android.view.textclassifier.TextClassifier (2)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 27917 app methods have code the JVM cannot map
lx: translated and assembled on Linux (552K for both iPhone and Simulator)
autostub: 33 classes generated (52 overrides inherited from the runtime), 72 members added, 0 filled in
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
- `explore 8` -> 7 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'GitNex' -> nothing changed
- tap 'Show dropdown menu' -> opened a menu or pop-up
- tap 'Where can I get an access token?' -> opened a dialog
- tap 'SETUP PROXY AUTHORIZATION' -> opened a dialog
- tap '15.1.0' -> nothing changed
- tap 'Gitea' -> nothing changed
- tap 'Where can I get an access toke' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 61 views measured
- one-view relayout: 0.13 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 13.2 ms, worst 24.5 ms over 7 taps
- frame rate after taps: 59.9 fps (1 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mian.gitnex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID e41f318e-fbd0-498a-865b-c802bd7486e1 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for e41f318e-fbd0-498a-865b-c802bd7486e1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e41f318e-fbd0-498a-865b-c802bd7486e1, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: kr1: processing WorkGenerationalId(workSpecId=e41f318e-fbd0-498a-865b-c802bd7486e1, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=e41f318e-fbd0-498a-865b-c802bd7486e1, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=e41f318e-fbd0-498a-865b-c802bd7486e1, generation=0) is already enqueued for processing
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-WorkerWrapper: Starting work for org.mian.gitnex.notifications.NotificationsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e41f318e-fbd0-498a-865b-c802bd7486e1, class=org.mian.gitnex.notifications.NotificationsWorker, tags={ org.mian.gitnex.notifications.NotificationsWorker,notifications_worker } ]
D/WM-Processor: kr1 e41f318e-fbd0-498a-865b-c802bd7486e1 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e41f318e-fbd0-498a-865b-c802bd7486e1, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
