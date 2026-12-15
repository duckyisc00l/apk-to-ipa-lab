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
- full relayout: 0.8 ms, 27 views measured
- one-view relayout: 0.44 ms, 15 views measured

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
I/MediaController: Init 2d96543c [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
E/jv: Unable to parse. Returning a default date. java.text.ParseException: Unparseable date: ""
V/f50: IDs of active downloads: zero
D/WM-SystemJobScheduler: Scheduling work ID 522f8398-7788-4310-bac0-58ddf203c47cJob ID 0
V/f50: IDs of active downloads: zero
I/f50: Updating all covers.
I/f50: usableSpace: 92835319808
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/ExoPlayerImpl: Init 6b9ce1bf [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 611df6e3 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: IDs of active downloads: zero
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-1
I/MediaController: Init a7e2d9d [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.escapepod
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{1c25b8a7 id 7f0801f7}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FragmentNavigator: Ignoring navigate() call: FragmentManager has already saved its state
I/MediaController: Release 2d96543c [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.session, media3.exoplayer, media3.decoder]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/wo0: Schedule periodic work: update collection
V/f50: .nomedia file exists already in given folder.
D/WM-Processor: Processor cancelling 522f8398-7788-4310-bac0-58ddf203c47c
D/WM-Processor: WorkerWrapper could not be found for 522f8398-7788-4310-bac0-58ddf203c47c
D/WM-GreedyScheduler: Cancelling work ID 522f8398-7788-4310-bac0-58ddf203c47c
I/MediaController: Init 1500e009 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
D/WM-SystemJobScheduler: Scheduling work ID 8b5d85ad-3649-455d-bcb1-31c3aca287a9Job ID 1
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-3
```
