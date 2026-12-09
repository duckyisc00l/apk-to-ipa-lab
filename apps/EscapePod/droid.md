# Android-lite: EscapePod

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3525 classes
ctorfix: 6 interface-method calls fixed in 5 classes
ctorfix: 537 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 353 with too small a max stack
ctorfix: 541 constructors put back in 502 classes
app classes: 3635 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 14 missing methods rewritten, 1 without helper, 15 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 98.1% (38763 of 39497 framework uses), 69 missing classes, 256 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.media.MediaDrm (21)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.Transition (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.transition.TransitionSet (13)
- android.app.DownloadManager$Query (10)
- android.media.MediaExtractor (9)
- android.app.DownloadManager (8)
- android.hardware.display.DisplayManager (8)
- android.app.DownloadManager$Request (7)
- android.os.SharedMemory (7)
- android.system.OsConstants (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.service.media.MediaBrowserService$Result (6)
- android.system.Os (6)
- android.app.AppOpsManager (5)
autostub: 105 classes generated (98 overrides inherited from the runtime), 253 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service download
- system service media_metrics
- android.content.Context.registerDeviceIdChangeListener()
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setHapticChannelsMuted()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioAttributes$Builder.setIsContentSpatialized()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 29 views measured
- one-view relayout: 0.46 ms, 15 views measured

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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
V/wo0: Schedule periodic work: update collection
W/jv: Unable to parse. Trying an alternative Date formatter. java.time.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. java.time.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. java.time.format.DateTimeParseException: Text '' could not be parsed at index 0
D/WM-SystemJobScheduler: Scheduling work ID a6fbb8de-a317-45a7-b521-e09e6d85d985Job ID 0
E/jv: Unable to parse. Retry using legacy method. java.lang.StringIndexOutOfBoundsException: begin 0, end 2, length 0
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
E/jv: Unable to parse. Returning a default date. java.text.ParseException: Unparseable date: ""
droid-missing: system service download
droid-crash: uncaught on DefaultDispatcher-worker-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null
	at f50.H(Unknown Source)
	at pd.n(Unknown Source)
	at bd.g(Unknown Source)
	at e20.run(Unknown Source)
	at fi0.run(Unknown Source)
	at p32.run(Unknown Source)
	at ht.run(Unknown Source)
	Suppressed: t00: [mz1{Cancelling}@795c0413, Dispatchers.IO]


## Not covered yet: Android parts the app called while running (calls)
- system service media_metrics (2)
- system service download (2)
- android.media.AudioAttributes$Builder.setSpatializationBehavior() (1)
- android.media.AudioAttributes$Builder.setIsContentSpatialized() (1)
- android.media.AudioAttributes$Builder.setHapticChannelsMuted() (1)
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy() (1)
- android.content.Context.registerDeviceIdChangeListener() (1)

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null (2)
- uncaught on DefaultDispatcher-worker-1: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null (2)
