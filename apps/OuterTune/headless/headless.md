SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.provider.DocumentsContract.getTreeDocumentId()
- android.provider.DocumentsContract.buildDocumentUriUsingTree()
- android.os.Vibrator.areAllPrimitivesSupported()
- system service display
- system service media_metrics
- android.media.AudioAttributes.getFlags()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.dd3boh.outertune density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DownloadDirectoryManagerOt: Initializing download manager: 
droid-missing: android.provider.DocumentsContract.getTreeDocumentId()
droid-missing: android.provider.DocumentsContract.buildDocumentUriUsingTree()
W/DocumentFile: Failed query: java.lang.NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null
W/DocumentFile: Failed query: java.lang.NullPointerException: Cannot invoke "android.net.Uri.getScheme()" because "<parameter1>" is null
W/DownloadDirectoryManagerOt: Failed to initiate download manager: Not a valid directory
I/DownloadUtil: DownloadUtil init
I/DownloadUtil: +rescanDownloads()
I/DownloadUtil: -rescanDownloads()
droid-missing: android.os.Vibrator.areAllPrimitivesSupported()
I/MediaController: Init 5827af16 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MainOtActivity: Automatic scan is disabled, and/or user has not passed OOBE
I/MusicService: Starting MusicService
I/ExoPlayerImpl: Init 22fa55b2 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
droid-missing: system service display
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 547c04c4 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes.getFlags()
I/MediaController: Init 28952dea [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MusicService: Launching MusicService offloadScope tasks
I/MusicService: +initQueue()
I/MusicService: -initQueue()
I/MediaController: Init 4b1c0397 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
```
