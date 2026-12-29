# Android-lite: Findroid

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 8980 classes
ctorfix: 135 interface-method calls fixed in 69 classes
ctorfix: 1120 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3238 shared return tails copied onto their paths in 838 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 428 with too small a max stack, 658 new arrays given a slot of their own
ctorfix: 1124 constructors put back in 1085 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 9127 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 33
compat: 33 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 126 files from the APK added to app.jar
coverage: 99.0% (35380 of 35739 framework uses), 61 missing classes, 84 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9771 classes, 68085 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.widget.Magnifier (12)
- android.app.RemoteAction (8)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.media.AudioDescriptor (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.InsertGesture (4)
- android.view.inputmethod.RemoveSpaceGesture (4)
- android.view.textclassifier.TextSelection (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 68085 app methods have code the JVM cannot map
lx: translated and assembled on Linux (103M for both iPhone and Simulator)
autostub: 90 classes generated (95 overrides inherited from the runtime), 91 members added, 0 filled in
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
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to Findroid' -> nothing changed
- tap 'Findroid is a third-party clie' -> nothing changed
- tap 'itself does not contain any me' -> nothing changed
- tap 'Jellyfin server.' -> nothing changed
- tap 'Learn more about Jellyfin' -> the screen changed
- tap 'Continue' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 6.4 ms, worst 10.5 ms over 6 taps
- frame rate after taps: 59.9 fps (1 of 540 frames dropped)

## Notes (system actions)
- open https://jellyfin.org/

## Log (last 200 lines)
```
droid: start dev.jdtech.jellyfin density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0a955b70-c854-460e-8486-de703c5cbf9aJob ID 0
D/WM-GreedyScheduler: Starting tracking for 0a955b70-c854-460e-8486-de703c5cbf9a
D/WM-SystemJobScheduler: Scheduling work ID c31c83ea-a13b-48c4-8c61-f084e0123946Job ID 1
D/WM-GreedyScheduler: Starting work for c31c83ea-a13b-48c4-8c61-f084e0123946
D/WM-GreedyScheduler: Starting tracking for 0a955b70-c854-460e-8486-de703c5cbf9a
D/WM-Processor: ix3: processing WorkGenerationalId(workSpecId=c31c83ea-a13b-48c4-8c61-f084e0123946, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=0a955b70-c854-460e-8486-de703c5cbf9a, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c31c83ea-a13b-48c4-8c61-f084e0123946, generation=0)
D/WM-WorkerWrapper: Starting work for dev.jdtech.jellyfin.work.MpvCleanupWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
