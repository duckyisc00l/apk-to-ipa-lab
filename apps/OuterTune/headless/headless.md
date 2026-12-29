SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to' -> nothing changed
- tap 'OuterTune' -> nothing changed
- tap 'YouTube Music Integration' -> the screen changed
- tap 'Access your favorite tracks' -> nothing changed
- tap 'seamlessly' -> nothing changed
- tap 'No YouTube ADs' -> the screen changed
- tap 'Enjoy uninterrupted music play' -> nothing changed
- tap 'Keep your music in harmony acr' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 1.7 ms, worst 8.6 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start com.dd3boh.outertune density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DownloadDirectoryManagerOt: Initializing download manager: 
W/DownloadDirectoryManagerOt: Failed to initiate download manager: No directory provided
I/DownloadUtil: DownloadUtil init
I/DownloadUtil: +rescanDownloads()
I/MediaController: Init 64c63c79 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/DownloadUtil: -rescanDownloads()
I/MainOtActivity: Automatic scan is disabled, and/or user has not passed OOBE
I/MusicService: Starting MusicService
I/ExoPlayerImpl: Init 72fe8a4f [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 6a9950f1 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MediaController: Init 64c4c01 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MusicService: Launching MusicService offloadScope tasks
I/MusicService: +initQueue()
I/MusicService: -initQueue()
I/MediaController: Init 2a32fb6 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
```
