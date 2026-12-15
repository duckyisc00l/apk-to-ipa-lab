# Android-lite: MediaCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5424 classes
ctorfix: 26 interface-method calls fixed in 6 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 5424 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 96.5% (11902 of 12338 framework uses), 56 missing classes, 123 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaParser (25)
- android.media.MediaDrm (24)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.ContentInfo$Builder (14)
- android.net.http.UrlResponseInfo (12)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.net.http.UrlRequest$Builder (8)
- android.app.AppComponentFactory (7)
- android.net.http.UrlRequest (7)
- android.text.PrecomputedText (7)
- android.media.MediaParser$SeekMap (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.ContentInfo (6)
- android.media.MediaParser$SeekPoint (5)
- android.media.MediaParser$TrackData (5)
- android.net.http.HeaderBlock (5)
verify: 0 of 37912 app methods have code the JVM cannot map
autostub: 85 classes generated (42 overrides inherited from the runtime), 124 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-exo` -> saved 01-exo.png
- `wait 8000` -> ok
- `shot 02-videoview` -> saved 02-videoview.png
- `wait 5000` -> ok
- `shot 03-mediaplayer` -> saved 03-mediaplayer.png
- `wait 5000` -> ok
- `shot 04-camera2` -> saved 04-camera2.png
- `wait 4000` -> ok
- `shot 05-oldcamera` -> saved 05-oldcamera.png
- `wait 4000` -> ok
- `shot 06-extractor` -> saved 06-extractor.png
- `waitfor 30000 text:all checks done` -> ok
- `shot 07-done` -> saved 07-done.png
- `dump 07-done` -> saved 07-done.tree.txt
- `expect text:exo: first frame` -> PASS
- `expect text:exo: ready` -> PASS
- `expect text:videoview: prepared 1280x720` -> PASS
- `expect text:mediaplayer: video 1280x720` -> PASS
- `expect text:camera2: photo 1920x1080` -> PASS
- `expect text:old camera: photo` -> PASS
- `expect text:all checks done` -> PASS
- `expect text:extractor: decoded` -> PASS
- `expect text:soundpool: loaded` -> PASS
- `expect text:streams true true` -> PASS
- `expect text:enabled true` -> PASS
- `expect text:through four effects, 88200 samples` -> PASS
- `expect text:audiorecord: state 1, recording true` -> PASS
- `expect text:mediarecorder: recording is` -> PASS
- `expect text:videorecord: file` -> PASS
- `expect text:tts: finished` -> PASS
- `expect text:thumbnail: 320x180` -> PASS

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- android.media.AudioManager.getPlaybackOffloadSupport()
- android.media.AudioTrack.addOnRoutingChangedListener()
- android.media.AudioTrack.removeOnRoutingChangedListener()
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.media density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 5119fb47 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()
I/DMCodecAdapterFactory: Creating an asynchronous MediaCodec adapter for track type video

## Not covered yet: Android parts the app called while running (calls)
- android.media.AudioTrack.removeOnRoutingChangedListener() (2)
- android.media.AudioTrack.addOnRoutingChangedListener() (2)
- android.media.AudioManager.getPlaybackOffloadSupport() (2)
- android.media.AudioManager.getAudioDevicesForAttributes() (2)
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet (1)
missing parts: 5 Android parts called but not translated; 96.5% of Android uses covered
autostub: 85 classes generated (42 overrides inherited from the runtime), 124 members added, 0 filled in
app: Media Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
Simulator build: exit 0 in 166 s
iPhone build: exit 0 in 171 s
total 62144
drwxr-xr-x   5 runner  staff       160 Dec 15 15:27 .
drwxr-xr-x  12 runner  staff       384 Dec 15 15:24 ..
drwxrwxrwx  10 runner  staff       320 Dec 15 15:27 MediaCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 15 15:26 MediaCheck.app.dSYM
-rw-rw-rw-   1 runner  staff  31073275 Dec 15 15:27 MediaCheck.ipa
missing parts: 5 Android parts called but not translated; 96.5% of Android uses covered; IPA built
