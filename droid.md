# Android-lite: MediaCheckU

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 5410 classes
ctorfix: 26 interface-method calls fixed in 6 classes
ctorfix: 0 constructors put back in 0 classes
anntry: static code taken out of 2 annotation types
app classes: 5410 (dropped 0 that the runtime provides)
compat: 7 missing methods rewritten, 1 without helper, 9 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 87.8% (10653 of 12134 framework uses), 129 missing classes, 370 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (165)
- android.view.accessibility.AccessibilityRecord (46)
- android.location.LocationManager (27)
- android.location.Location (26)
- android.app.RemoteInput (25)
- android.media.MediaParser (25)
- android.media.MediaDrm (24)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (24)
- android.app.Notification$BubbleMetadata (21)
- android.text.TextDirectionHeuristics (20)
- android.view.accessibility.AccessibilityWindowInfo (19)
- android.app.Notification$BubbleMetadata$Builder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.location.GnssStatus (15)
- android.app.RemoteInput$Builder (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.text.style.StyleSpan (14)
- android.view.ContentInfo$Builder (14)
- android.app.ActivityOptions (13)
- android.graphics.fonts.Font$Builder (13)
- android.provider.DocumentsContract (13)
- android.net.http.UrlResponseInfo (12)
verify: 1 of 36780 app methods have code the JVM cannot map (see verify.md)
autostub: 183 classes generated (123 overrides inherited from the runtime), 366 members added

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
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioManager.getAudioDevicesForAttributes()
- system service captioning
- system service phone
- system service media_metrics
- android.media.AudioManager.getPlaybackOffloadSupport()
- android.media.AudioTrack.addOnRoutingChangedListener()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.media density 3.0 screen 1170x2289
I/ExoPlayerImpl: Init 5afa04c [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
droid-missing: system service captioning
droid-missing: system service phone
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()
I/DMCodecAdapterFactory: Creating an asynchronous MediaCodec adapter for track type video
av: video decoder video/avc
MediaCodec: video/avc decoder 1280x720 to the screen
av: video/avc stream 1280x720
av: surface 0 shows 1280x720
av: decoded 1 samples (key)
I/DMCodecAdapterFactory: Creating an asynchronous MediaCodec adapter for track type audio
audio: decoder audio/mp4a-latm 44100 Hz x1, csd 5 bytes
av: surface 0 showed 1 frames
perf: first video frame shown 10 ms after the codec was made
I/mediacheck: exo: video 1280x720
droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()
I/mediacheck: exo: first frame in 559 ms
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
I/mediacheck: exo: ready in 562 ms, 6000 ms long
audio: pcm peak 0.0 after 30 writes
audio: decoded 50 audio/mp4a-latm packets
av: surface 0 showed 30 frames
```
      2 droid-missing: system service phone
      2 droid-missing: system service media_metrics
      2 droid-missing: system service captioning
      2 droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()
      2 droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()
      2 droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
      2 droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
      2 droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
autostub: 183 classes generated (123 overrides inherited from the runtime), 366 members added
app: Media Check 1.0 (1), orientation any
Simulator build: exit 0 in 453 s
iPhone build: exit 0 in 346 s
total 54440
drwxr-xr-x   5 runner  staff       160 Dec 14 18:21 .
drwxr-xr-x  10 runner  staff       320 Dec 14 18:15 ..
drwxrwxrwx  10 runner  staff       320 Dec 14 18:20 MediaCheckU.app
drwxrwxrwx   3 runner  staff        96 Dec 14 18:20 MediaCheckU.app.dSYM
-rw-rw-rw-   1 runner  staff  27382678 Dec 14 18:21 MediaCheckU.ipa
