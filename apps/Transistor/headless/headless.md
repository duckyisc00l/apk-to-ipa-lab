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
I/ExoPlayerImpl: Init 565b064f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 67389cb8 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 69c79f09 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.transistor
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{1051817b id 7f0801e0}
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FragmentNavigator: Ignoring navigate() call: FragmentManager has already saved its state
I/MediaController: Release 4748a0f9 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.session, media3.exoplayer, media3.decoder]
V/rm: Loading collection of stations from storage
V/u40: Reading collection - Thread: DefaultDispatcher-worker-3
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
V/u40: .nomedia file exists already in given folder.
I/MediaController: Init 60297f36 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
```
