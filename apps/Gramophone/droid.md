# Android-lite: Gramophone

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5545 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 824 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 2138 shared return tails copied onto their paths in 664 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 706 new arrays given a slot of their own
ctorfix: 824 constructors put back in 795 classes
app classes: 5682 (dropped 2 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 26
compat: 14 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 12 files from the APK added to app.jar
coverage: 99.3% (55363 of 55751 framework uses), 71 missing classes, 121 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6326 classes, 36525 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaRoute2Info (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.MediaRouter2$RoutingController (12)
- android.media.MediaRouter2 (11)
- android.os.MemoryFile (8)
- android.media.ExifInterface (7)
- android.media.audiofx.DynamicsProcessing (7)
- android.media.browse.MediaBrowser (7)
- android.os.SharedMemory (7)
- android.service.media.MediaBrowserService (7)
- android.bluetooth.BluetoothCodecConfig (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.media.MediaRouter2$RouteCallback (5)
- android.media.audiofx.DynamicsProcessing$Channel (5)
- android.media.LoudnessCodecController (4)
- android.media.RouteDiscoveryPreference$Builder (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.drm.DrmManagerClient (3)
verify: 0 of 36525 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.7M for both iPhone and Simulator)
autostub: 114 classes generated (118 overrides inherited from the runtime), 120 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()
- android.media.VolumeProvider.<init>
- android.media.session.MediaSession.setPlaybackToRemote()

## Exploring (taps on the app's screens)
- tap 'Gramophone' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'List' -> nothing changed
- tap '0 Songs' -> nothing changed
- tap 'Play all' -> nothing changed
- tap 'Shuffle all' -> nothing changed
- tap 'Sort' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.7 ms, 114 views measured
- one-view relayout: 0.27 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.7 ms, worst 18.5 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.akanework.gramophone density 3.0 screen 1170x2289
droid-missing: org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/GramophoneApplication: GramophoneApplication.onCreate()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/MainActivity: onCreate(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 1338fb5 [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
I/MainActivity: onLibraryLoaded()
I/MainActivity: doPlayFromIntent(Intent { act=android.intent.action.MAIN cmp=org.akanework.gramophone/.ui.MainActivity })
I/GramoPlaybackService: +onCreate()
I/ExoPlayerImpl: Init c65a5ef [AndroidXMedia3/1.8.0] [iphone, iPhone, Apple, 34]
E/PostAmpAudioSink: failed to register volume cb
  java.lang.IllegalStateException: failed to add vol cb
      at org.nift4.gramophone.hificore.AudioSystemHiddenApi.addVolumeCallback(Unknown Source)
      at org.akanework.gramophone.logic.utils.PostAmpAudioSink.<init>(Unknown Source)
      at org.akanework.gramophone.logic.utils.exoplayer.GramophoneRenderFactory.createRenderers(Unknown Source)
      at androidx.media3.exoplayer.ExoPlayerImpl.<init>(Unknown Source)
      at org.akanework.gramophone.logic.GramophonePlaybackService.onCreate(Unknown Source)
      at lab.droid.Services$1.run(Services.java:29)
      at lab.droid.Droid.guard(Droid.java:355)

## Not covered yet: Android parts the app called while running (calls)
- org.lsposed.hiddenapibypass.HiddenApiBypass.setHiddenApiExemptions() (2)
- android.media.session.MediaSession.setPlaybackToRemote() (1)
- android.media.VolumeProvider.<init> (1)
