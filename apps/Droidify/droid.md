# Android-lite: Droidify

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.2M
dex2jar: 2 dex files -> 7015 classes
ctorfix: 1441 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3563 shared return tails copied onto their paths in 868 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 501 new arrays given a slot of their own
ctorfix: 1445 constructors put back in 1371 classes
app classes: 7200 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 16
compat: 15 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 33 files from the APK added to app.jar
coverage: 99.4% (45462 of 45716 framework uses), 46 missing classes, 83 missing members
type limit: already in MobiVM's compiler
sootcheck: 7637 classes, 38325 methods read, 1 MobiVM can't read (first: com.looker.droidify.installer.installers.LegacyInstaller java.lang.Object install(com.looker.droidify.installer.model.InstallItem,kotlin.coroutines.Continuation): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field providers : android.content.pm.ProviderInfo[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: int[] requestedPermissionsFlags>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_REQUIRED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_GRANTED>, <android.content.pm.PackageInfo: int REQUESTED_PERMISSION_NEVER_FOR_LOCATION>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (16)
- android.widget.Magnifier (10)
- android.media.ImageWriter (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.drm.DrmManagerClient (6)
- android.media.MediaDrm (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.view.RoundedCorner (5)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.content.pm.PermissionGroupInfo (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.text.Annotation (3)
- android.view.ScrollCaptureSession (3)
- android.view.SoundEffectConstants (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
verify: 0 of 38325 app methods have code the JVM cannot map
lx: translated and assembled on Linux (708K for both iPhone and Simulator)
autostub: 60 classes generated (80 overrides inherited from the runtime), 83 members added, 0 filled in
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

## The app's native code
native frames: none (no window was asked for)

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
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 49 views measured
- one-view relayout: 0.18 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 4.5 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID 22379fa4-1ae0-4219-a875-6bf959cf5c8fJob ID 0
D/WM-GreedyScheduler: Starting work for 22379fa4-1ae0-4219-a875-6bf959cf5c8f
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=22379fa4-1ae0-4219-a875-6bf959cf5c8f, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID d133bcb4-b50d-4fc0-ab16-739805b1f547Job ID 1
D/WM-GreedyScheduler: Starting work for d133bcb4-b50d-4fc0-ab16-739805b1f547
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=22379fa4-1ae0-4219-a875-6bf959cf5c8f, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
