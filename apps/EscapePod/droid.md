# Android-lite: EscapePod

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3525 classes
ctorfix: 6 interface-method calls fixed in 5 classes
ctorfix: 537 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1005 shared return tails copied onto their paths in 444 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 351 with too small a max stack, 345 new arrays given a slot of their own
ctorfix: 541 constructors put back in 502 classes
app classes: 3635 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.3% (39233 of 39497 framework uses), 42 missing classes, 84 missing members
type limit: big methods are typed with Soot's older type assigner when it can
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
verify: 0 of 25345 app methods have code the JVM cannot map
autostub: 67 classes generated (81 overrides inherited from the runtime), 84 members added, 0 filled in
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
- tap 'ADD PODCAST' -> opened a dialog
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
- full relayout: 0.9 ms, 27 views measured
- one-view relayout: 0.42 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 27.8 ms, worst 58.9 ms over 6 taps
- frame rate after taps: 59.6 fps (4 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.y20k.escapepod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/Escapepod: Escapepod application started.
I/kj2: Theme: Follow System Mode activated.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/wo0: Schedule periodic work: update collection
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
E/jv: Unable to parse. Retry using legacy method. java.lang.StringIndexOutOfBoundsException: begin 0, end 2, length 0
D/WM-SystemJobScheduler: Scheduling work ID 6cae6588-5da7-45d9-8195-2f70bc582179Job ID 0
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
E/jv: Unable to parse. Returning a default date. java.text.ParseException: Unparseable date: ""
V/f50: IDs of active downloads: zero
I/MediaController: Init 37091312 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.registerDeviceIdChangeListener() (2)
