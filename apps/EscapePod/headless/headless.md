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
- full relayout: 0.6 ms, 27 views measured
- one-view relayout: 0.31 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 50.2 ms, worst 56.6 ms over 6 taps
- frame rate after taps: 59.3 fps (6 of 540 frames dropped)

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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/WM-SystemJobScheduler: Scheduling work ID e7ab6224-82e0-4adb-aeba-e8f1e6881326Job ID 0
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
W/jv: Unable to parse. Trying an alternative Date formatter. org.threeten.bp.format.DateTimeParseException: Text '' could not be parsed at index 0
E/jv: Unable to parse. Retry using legacy method. java.lang.StringIndexOutOfBoundsException: begin 0, end 2, length 0
I/MediaController: Init 49c6c24f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
W/jv: Unable to parse. Trying an alternative Date format. java.text.ParseException: Unparseable date: ""
E/jv: Unable to parse. Returning a default date. java.text.ParseException: Unparseable date: ""
V/f50: IDs of active downloads: zero
I/f50: Updating all covers.
I/f50: usableSpace: 113003532288
V/f50: IDs of active downloads: zero
I/ExoPlayerImpl: Init 58ebfd03 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 55795845 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-3
I/MediaController: Init 7bb3a9fe [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.escapepod
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{7249dadf id 7f0801f7}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FragmentNavigator: Ignoring navigate() call: FragmentManager has already saved its state
I/MediaController: Release 49c6c24f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.session, media3.exoplayer, media3.decoder]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/wo0: Schedule periodic work: update collection
V/f50: .nomedia file exists already in given folder.
D/WM-Processor: Processor cancelling e7ab6224-82e0-4adb-aeba-e8f1e6881326
D/WM-Processor: WorkerWrapper could not be found for e7ab6224-82e0-4adb-aeba-e8f1e6881326
D/WM-GreedyScheduler: Cancelling work ID e7ab6224-82e0-4adb-aeba-e8f1e6881326
I/MediaController: Init d2387c8 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/f50: IDs of active downloads: zero
D/WM-SystemJobScheduler: Scheduling work ID bbe58d4b-9c2b-4c5b-b18b-a6a63d1d7c11Job ID 1
V/f50: IDs of active downloads: zero
V/f50: Exporting podcast collection as OPML
V/f50: Backing up collection as OPML - Thread: DefaultDispatcher-worker-3
```
