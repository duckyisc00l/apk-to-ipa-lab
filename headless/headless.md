SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service display
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioManager.getAudioDevicesForAttributes()
- android.provider.Settings$Global.getInt()
- system service captioning
- system service phone
- system service media_metrics
- android.media.AudioManager.getPlaybackOffloadSupport()
- android.media.AudioTrack.addOnRoutingChangedListener()

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.media density 3.0 screen 1170x2289
I/ExoPlayerImpl: Init 5cc7c2a6 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: system service display
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
droid-missing: android.provider.Settings$Global.getInt()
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
perf: first video frame shown 9 ms after the codec was made
droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
I/mediacheck: exo: video 1280x720
I/mediacheck: exo: first frame in 158 ms
I/mediacheck: exo: ready in 159 ms, 6000 ms long
audio: pcm peak 0.0 after 30 writes
audio: decoded 50 audio/mp4a-latm packets
av: surface 0 showed 30 frames
```
