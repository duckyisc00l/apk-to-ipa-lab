# Android-lite: Transistor

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 3484 classes
ctorfix: 6 interface-method calls fixed in 5 classes
ctorfix: 543 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 946 shared return tails copied onto their paths in 442 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 354 with too small a max stack, 363 new arrays given a slot of their own
ctorfix: 547 constructors put back in 509 classes
app classes: 3595 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.3% (35966 of 36227 framework uses), 43 missing classes, 81 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (21)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.RoundedCorner (4)
- android.app.PictureInPictureUiState (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 25031 app methods have code the JVM cannot map
autostub: 68 classes generated (82 overrides inherited from the runtime), 81 members added, 0 filled in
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
- `explore 8` -> 6 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()

## Exploring (taps on the app's screens)
- tap 'ADD NEW STATION' -> opened a dialog
- tap 'SETTINGS' -> the screen changed
- tap 'General' -> nothing changed
- tap 'App Theme' -> opened a dialog
- tap 'Current theme: Same as device' -> opened a dialog
- tap 'Dynamic Colors' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.0 ms, 30 views measured
- one-view relayout: 0.57 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 46.2 ms, worst 51.7 ms over 6 taps
- frame rate after taps: 59.4 fps (5 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.y20k.transistor density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Transistor: Transistor application started.
I/rc: Theme: Follow System Mode activated.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
V/u40: Reading collection - Thread: main
V/u40: Saving collection of radio stations to storage. Async = false. Size = 0
V/u40: Saving collection - Thread: main
W/u40: Not saving collection. Reason: Trying to override an collection with more than one station
V/u40: Broadcasting that collection has changed.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/rm: Loading collection of stations from storage
V/u40: Reading collection - Thread: DefaultDispatcher-worker-1
V/rm: Loading collection of stations from storage
V/u40: Reading collection - Thread: DefaultDispatcher-worker-1
I/MediaController: Init 4748a0f9 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
V/u40: Reading collection - Thread: main

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.registerDeviceIdChangeListener() (2)
