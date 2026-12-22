# Android-lite: Quillpad

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.5M
dex2jar: 2 dex files -> 5981 classes
ctorfix: 109 interface-method calls fixed in 56 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 1074 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2498 shared return tails copied onto their paths in 720 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 366 with too small a max stack, 650 new arrays given a slot of their own
ctorfix: 1078 constructors put back in 1022 classes
app classes: 6127 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 47 missing methods rewritten, 4 without helper, 1 classes absent from the rt
java resources: 133 files from the APK added to app.jar
coverage: 99.5% (44524 of 44750 framework uses), 37 missing classes, 75 missing members
type limit: already in MobiVM's compiler
sootcheck: 6564 classes, 33510 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (19)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.graphics.Movie (12)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.os.DropBoxManager$Entry (3)
- android.view.ScrollCaptureSession (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.os.DropBoxManager (2)
- android.view.RoundedCorner (2)
- android.view.ScrollCaptureTarget (2)
- android.graphics.drawable.AnimatedImageDrawable (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 33510 app methods have code the JVM cannot map
lx: translated and assembled on Linux (456K for both iPhone and Simulator)
autostub: 56 classes generated (60 overrides inherited from the runtime), 76 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'New Color Scheme' -> nothing changed
- tap 'Options' -> nothing changed
- tap '🟢' -> nothing changed
- tap 'More color options for notes (' -> nothing changed
- tap 'Purple, Brown, Gray)' -> nothing changed
- tap 'Two new themes for the app (Re' -> nothing changed
- tap 'Improved performance and bug f' -> nothing changed
- tap 'Continue' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 13.8 ms, worst 180.9 ms over 8 taps
- frame rate after taps: 59.3 fps (9 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.quillpad density 3.0 screen 1170x2289
D/App: attachBaseContext: Initializing ACRA
I/m: ACRA is enabled for io.github.quillpad, initializing...
I/m: ACRA is disabled for io.github.quillpad
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/[Koin]: [init] declare Android Context
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: Started 50 definitions in 0.34 ms
D/WM-SystemJobScheduler: Scheduling work ID 116d3952-54ff-41eb-9a97-bcfde94e161fJob ID 0
D/WM-GreedyScheduler: Starting work for 116d3952-54ff-41eb-9a97-bcfde94e161f
D/WM-SystemJobScheduler: Scheduling work ID 77decde5-e12b-414b-9a4a-6116db235aadJob ID 1
D/WM-GreedyScheduler: Starting tracking for 77decde5-e12b-414b-9a4a-6116db235aad
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=116d3952-54ff-41eb-9a97-bcfde94e161f, generation=0)
D/WM-ConstraintTracker: up2: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)
D/WM-Processor: b83: processing WorkGenerationalId(workSpecId=77decde5-e12b-414b-9a4a-6116db235aad, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- drawable ?colorDrawerHeaderBackground (a theme attribute the theme doesn't set) (1)
