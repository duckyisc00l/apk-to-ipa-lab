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

D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/MediaController: Init 45efd90f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
droid-crash: uncaught on DefaultDispatcher-worker-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local0>" is null
	at f50.H(Unknown Source)
	at vd.n(Unknown Source)
	at bd.g(Unknown Source)
	at e20.run(Unknown Source)
	at fi0.run(Unknown Source)
	at p32.run(Unknown Source)
	at ht.run(Unknown Source)
	Suppressed: t00: [mz1{Cancelling}@44e0904d, Dispatchers.IO]

I/ExoPlayerImpl: Init 26ceffa8 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 126945f9 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setHapticChannelsMuted()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioAttributes$Builder.setIsContentSpatialized()
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-1
I/MediaController: Init 47f4e407 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.escapepod
```
