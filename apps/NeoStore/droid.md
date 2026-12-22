# Android-lite: NeoStore

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.4M
dex2jar: 1 dex files -> 7186 classes
ctorfix: 109 interface-method calls fixed in 47 classes
ctorfix: 1501 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 5214 shared return tails copied onto their paths in 1025 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 344 with too small a max stack, 376 new arrays given a slot of their own
ctorfix: 1505 constructors put back in 1482 classes
app classes: 7328 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 36 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 16 files from the APK added to app.jar
coverage: 98.6% (23002 of 23340 framework uses), 51 missing classes, 102 missing members
type limit: already in MobiVM's compiler
sootcheck: 7972 classes, 36950 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.pm.PermissionInfo (19)
- android.view.textclassifier.TextClassification (17)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.widget.Magnifier (10)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.media.MediaDrm (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.view.inputmethod.InsertGesture (4)
- android.view.inputmethod.RemoveSpaceGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.ScrollCaptureSession (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 36950 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 70 classes generated (63 overrides inherited from the runtime), 107 members added, 0 filled in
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
- `explore 8` -> 8 taps, 6 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Personalization' -> nothing changed
- tap 'Language' -> opened a dialog
- tap 'System' -> opened a dialog
- tap 'Theme' -> opened a dialog
- tap 'Dynamic System' -> opened a dialog
- tap 'Default tab' -> opened a dialog
- tap 'Latest' -> opened a dialog
- tap 'Layout' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.08 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 25.6 ms, worst 563.9 ms over 8 taps
- frame rate after taps: 57.2 fps (34 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.fdroid density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 44 definitions in 0.454 ms
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/Cache: Deleting file /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data/no_backup/androidx.work.workdb.lck
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data/no_backup
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless/data
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out/headless
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore/out
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide/NeoStore
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp/wide
W/Cache: Deleting directory /tmp/wide/NeoStore/out/headless/data/cache/tmp
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/InstallQueue: Queue health check completed. Queued packages: 0, Processing: false, Current task: null
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/InstallQueue: Queue health check completed. Queued packages: 0, Processing: false, Current task: null
D/WM-SystemJobScheduler: Scheduling work ID 4382bb05-de16-495d-8cad-6ead496de245 (com.machiav3lli.fdroid.manager.work.BatchSyncWorker), Job ID 0

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
