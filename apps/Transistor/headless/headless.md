SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service media_metrics
- android.content.Context.registerDeviceIdChangeListener()
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setHapticChannelsMuted()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioAttributes$Builder.setIsContentSpatialized()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 30 views measured
- one-view relayout: 0.44 ms, 14 views measured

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
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
V/rm: Loading collection of stations from storage
V/u40: Reading collection - Thread: DefaultDispatcher-worker-1
I/MediaController: Init 2dfaea86 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
V/u40: Reading collection - Thread: main
I/ExoPlayerImpl: Init 38ba6ce3 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 3a4621bd [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setHapticChannelsMuted()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioAttributes$Builder.setIsContentSpatialized()
I/MediaController: Init 2a898881 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for org.y20k.transistor
```
