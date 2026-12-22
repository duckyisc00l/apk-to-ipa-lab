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
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/f50: Updating all covers.
I/f50: usableSpace: 91779059712
I/ExoPlayerImpl: Init 749c877b [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 76a36b71 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-1
I/MediaController: Init 66ea1466 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.escapepod
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{345e5a17 id 7f0801f7}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FragmentNavigator: Ignoring navigate() call: FragmentManager has already saved its state
I/MediaController: Release 37091312 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.session, media3.exoplayer, media3.decoder]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/wo0: Schedule periodic work: update collection
V/f50: .nomedia file exists already in given folder.
D/WM-Processor: Processor cancelling 6cae6588-5da7-45d9-8195-2f70bc582179
D/WM-Processor: WorkerWrapper could not be found for 6cae6588-5da7-45d9-8195-2f70bc582179
D/WM-GreedyScheduler: Cancelling work ID 6cae6588-5da7-45d9-8195-2f70bc582179
I/MediaController: Init 238ad8c [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
D/WM-SystemJobScheduler: Scheduling work ID 6e604c0a-deba-4277-b4a1-3e17a12873a4Job ID 1
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-1
```
