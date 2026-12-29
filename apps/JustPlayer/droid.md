# Android-lite: JustPlayer

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.6M
dex2jar: 4 dex files -> 14894 classes
ctorfix: 7 interface-method calls fixed in 3 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1398 shared return tails copied onto their paths in 1149 methods
ctorfix: 5 methods with mixed-up value kinds repaired, 0 with too small a max stack, 507 new arrays given a slot of their own
ctorfix: 11 constructors put back in 11 classes
app classes: 14881 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 20
compat: 33 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 69 files from the APK added to app.jar
coverage: 99.3% (94427 of 95109 framework uses), 94 missing classes, 208 missing members
type limit: already in MobiVM's compiler
sootcheck: 15525 classes, 111854 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (35)
- android.media.MediaDrm (26)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.service.media.MediaBrowserService (18)
- android.media.metrics.TrackChangeEvent$Builder (16)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.RemoteControlClient (12)
- android.app.RemoteAction (10)
- android.media.ImageWriter (10)
- android.view.WindowInsetsAnimationController (10)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.hardware.HardwareBuffer (8)
- android.media.MediaParser (8)
- android.media.browse.MediaBrowser$MediaItem (8)
- android.service.media.MediaBrowserService$Result (8)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.os.SharedMemory (7)
- android.media.ImageWriter$Builder (6)
verify: 0 of 111854 app methods have code the JVM cannot map
lx: translated and assembled on Linux (41M for both iPhone and Simulator)
autostub: 147 classes generated (98 overrides inherited from the runtime), 208 members added, 0 filled in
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
- `explore 8` -> 3 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.SurfaceView.setSurfaceLifecycle()
- android.media.MediaScannerConnection.scanFile()
- android.content.Context.registerDeviceIdChangeListener()
- android.content.Context.unregisterDeviceIdChangeListener()

## Exploring (taps on the app's screens)
- tap '00:00' -> nothing changed
- tap 'Open' -> opened MediaStoreChooserActivity
- tap 'Settings' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 63 views measured
- one-view relayout: 0.28 ms, 27 views measured

## Speed on the bench (taps)
- tap response: median 4.2 ms, worst 92.2 ms over 3 taps
- frame rate after taps: 58.9 fps (5 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.brouken.player density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.view.SurfaceView.setSurfaceLifecycle()
droid-missing: android.media.MediaScannerConnection.scanFile()
I/ExoPlayerImpl: Init 15f47664 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/DefaultRenderersFactory: Loaded Libdav1dVideoRenderer.
I/DefaultRenderersFactory: Loaded FfmpegVideoRenderer.
I/DefaultRenderersFactory: Loaded FfmpegAudioRenderer.
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 6e4566f1 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
D/ProfileInstaller: Installing profile for com.brouken.player
I/MediaSessionImpl: Release 6e4566f1 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.decoder.ffmpeg, media3.ui, media3.exoplayer, media3.decoder, media3.session]
I/ExoPlayerImpl: Release 15f47664 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34] [media3.common, media3.decoder.ffmpeg, media3.ui, media3.exoplayer, media3.decoder, media3.session]
droid-missing: android.content.Context.unregisterDeviceIdChangeListener()
droid: SurfaceView 1170x2289 not attached, 0 callbacks: surface not yet
I/ExoPlayerImpl: Init 588ab592 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]

## Not covered yet: Android parts the app called while running (calls)
- android.view.SurfaceView.setSurfaceLifecycle() (2)
- android.media.MediaScannerConnection.scanFile() (2)
- android.content.Context.unregisterDeviceIdChangeListener() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
