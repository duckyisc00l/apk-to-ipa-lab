# Android-lite: GitNex

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 4362 classes
ctorfix: 11 interface-method calls fixed in 10 classes
ctorfix: 666 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 183 with too small a max stack
ctorfix: 669 constructors put back in 626 classes
app classes: 4478 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 25
compat: 23 missing methods rewritten, 11 without helper, 32 classes absent from the rt
java resources: 107 files from the APK added to app.jar
coverage: 99.0% (50916 of 51437 framework uses), 48 missing classes, 221 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (17)
- android.media.MediaExtractor (9)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.ActivityOptions (5)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputContentInfo (4)
- android.media.MediaDrm (3)
- android.os.DropBoxManager$Entry (3)
- android.provider.ContactsContract$Contacts (3)
- android.text.util.Linkify (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 69 classes generated (97 overrides inherited from the runtime), 221 members added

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
- android.view.View.getBackgroundTintMode()
- system service android.hardware.biometrics.BiometricManager

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 112 views measured
- one-view relayout: 0.66 ms, 110 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.getBackgroundTintMode()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service android.hardware.biometrics.BiometricManager
E/BiometricManager: Failure in canAuthenticate(). BiometricManager was null.
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: kr1: processing WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-GreedyScheduler: Starting tracking for 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for org.mian.gitnex.notifications.NotificationsWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3ce1f05d-14b6-4058-9f50-0525e3539c34, class=org.mian.gitnex.notifications.NotificationsWorker, tags={ org.mian.gitnex.notifications.NotificationsWorker,notifications_worker } ]
D/WM-Processor: kr1 3ce1f05d-14b6-4058-9f50-0525e3539c34 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=3ce1f05d-14b6-4058-9f50-0525e3539c34, generation=0)
D/WM-SystemJobService: 3ce1f05d-14b6-4058-9f50-0525e3539c34 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34
D/WM-SystemJobScheduler: Scheduling work ID 3ce1f05d-14b6-4058-9f50-0525e3539c34 (org.mian.gitnex.notifications.NotificationsWorker), Job ID 0
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/ProfileInstaller: Installing profile for org.mian.gitnex
```

## Not covered yet: Android parts the app called while running (calls)
- system service android.hardware.biometrics.BiometricManager (2)
- android.view.View.getBackgroundTintMode() (2)
