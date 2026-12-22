# Android-lite: OuterTune

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.7M
dex2jar: 2 dex files -> 9755 classes
ctorfix: 229 interface-method calls fixed in 126 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1657 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3726 shared return tails copied onto their paths in 1050 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 517 with too small a max stack, 704 new arrays given a slot of their own
ctorfix: 1662 constructors put back in 1641 classes
app classes: 9898 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 14
compat: 49 missing methods rewritten, 11 without helper, 10 classes absent from the rt
java resources: 141 files from the APK added to app.jar
coverage: 98.5% (17206 of 17470 framework uses), 55 missing classes, 62 missing members
type limit: already in MobiVM's compiler
sootcheck: 10335 classes, 48777 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (21)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.widget.Magnifier (10)
- android.service.media.MediaBrowserService (8)
- android.media.browse.MediaBrowser (7)
- android.view.textclassifier.TextClassification (7)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.app.RemoteAction (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.text.Annotation (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
verify: 0 of 48777 app methods have code the JVM cannot map
lx: translated and assembled on Linux (2.8M for both iPhone and Simulator)
autostub: 90 classes generated (83 overrides inherited from the runtime), 66 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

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
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 14.4 ms, worst 18.7 ms over 8 taps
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
I/MediaController: Init 332796d3 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/DownloadUtil: -rescanDownloads()
I/MainOtActivity: Automatic scan is disabled, and/or user has not passed OOBE
I/MusicService: Starting MusicService
I/ExoPlayerImpl: Init 3b569985 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 57b75756 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MediaController: Init 12958360 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MusicService: Launching MusicService offloadScope tasks
I/MusicService: +initQueue()
I/MusicService: -initQueue()

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
