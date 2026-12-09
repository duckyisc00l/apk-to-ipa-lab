# Android-lite: OuterTune

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 9755 classes
ctorfix: 229 interface-method calls fixed in 126 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1657 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 520 with too small a max stack
ctorfix: 1662 constructors put back in 1641 classes
app classes: 9898 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 14
compat: 39 missing methods rewritten, 18 without helper, 18 classes absent from the rt
java resources: 141 files from the APK added to app.jar
coverage: 97.5% (17036 of 17470 framework uses), 69 missing classes, 126 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (23)
- android.media.MediaDrm (21)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.app.ActivityOptions (9)
- android.service.media.MediaBrowserService (8)
- android.media.browse.MediaBrowser (7)
- android.view.textclassifier.TextClassification (7)
- android.hardware.display.DisplayManager (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.system.OsConstants (5)
- android.app.RemoteAction (4)
- android.graphics.SurfaceTexture (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.security.NetworkSecurityPolicy (4)
- android.system.Os (4)
- android.view.inputmethod.BaseInputConnection (4)
autostub: 113 classes generated (107 overrides inherited from the runtime), 127 members added

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- system service media_metrics (2)
- system service display (2)
- android.provider.DocumentsContract.getTreeDocumentId() (2)
- android.provider.DocumentsContract.buildDocumentUriUsingTree() (2)
- android.os.Vibrator.areAllPrimitivesSupported() (2)
- android.media.AudioAttributes.getFlags() (2)
