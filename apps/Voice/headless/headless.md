SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()

## Exploring (taps on the app's screens)
- tap 'Made for Your' -> nothing changed
- tap 'Audiobooks' -> nothing changed
- tap 'Voice plays the audiobooks on' -> nothing changed
- tap 'remembers your place in each o' -> nothing changed
- tap 'Let's go' -> the screen changed
- tap 'Your Library, Your' -> nothing changed
- tap 'Way' -> nothing changed
- tap 'Pick the folder with your audi' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.11 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.ph1b.audiobook density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 62010f5c [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 1fdfafd2 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 53ab0286 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 6f667ad1 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for de.ph1b.audiobook
```
