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
- `expect text:mediaplayer: effects on session` -> PASS
- `expect text:camera2: photo 1920x1080` -> PASS
- `expect text:old camera: photo` -> PASS
- `expect text:all checks done` -> PASS
- `expect text:extractor: decoded` -> PASS
- `expect text:soundpool: loaded` -> PASS
- `expect text:soundpool: ogg loaded` -> PASS
- `expect text:mediaplayer: ogg played to the end` -> PASS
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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 9 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start lab.droid.media density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
I/ExoPlayerImpl: Init 2e005c4b [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
droid-missing: android.media.AudioManager.getPlaybackOffloadSupport()
headless: GL context ES 2
I/DMCodecAdapterFactory: Creating an asynchronous MediaCodec adapter for track type video
av: video decoder video/avc
MediaCodec: video to Surface(texture) has no view to show in (frames are decoded but not drawn)
MediaCodec: video/avc decoder 1280x720
av: video/avc stream 1280x720
av: decoded 1 samples (key)
I/DMCodecAdapterFactory: Creating an asynchronous MediaCodec adapter for track type audio
audio: decoder audio/mp4a-latm 44100 Hz x1, csd 5 bytes
droid-missing: android.media.AudioTrack.addOnRoutingChangedListener()
audio: pcm stream 44100 Hz, 1 ch, buffer 11025 frames
audio: pcm peak 0.0 after 3 writes
I/mediacheck: exo: ready in 121 ms, 6000 ms long
audio: decoded 50 audio/mp4a-latm packets
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
av: surface 0 shows 1280x720
av: surface 0 showed 1 frames
perf: first video frame shown 111 ms after the codec was made
I/mediacheck: exo: video 1280x720
I/mediacheck: exo: first frame in 221 ms
audio: pcm peak 0.0 after 30 writes
av: surface 0 showed 30 frames
I/ExoPlayerImpl: Release 2e005c4b [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34] [media3.common, media3.exoplayer, media3.decoder, media3.datasource, media3.extractor]
droid-missing: android.media.AudioTrack.removeOnRoutingChangedListener()
droid: SurfaceView 1170x660 not attached, 0 callbacks: surface not yet
droid: SurfaceView 0x0 attached, 0 callbacks: surface not yet
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/clip.mp4
audio: player shows video in a surface
droid: SurfaceView 1170x660 attached, 0 callbacks: surface created
av: surface 1 shows 1280x720
I/mediacheck: videoview: prepared 1280x720 in 4 ms
droid: SurfaceView surface held 355 ms for the app's threads
droid: SurfaceView 1170x660 attached, 0 callbacks: surface created
I/mediacheck: videoview: first frame in 359 ms
I/mediacheck: videoview: playing true at 1137 ms
droid: SurfaceView 1170x658 not attached, 0 callbacks: surface not yet
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/clip.mp4
audio: player shows video in a surface
av: surface 2 shows 1280x720
I/mediacheck: mediaplayer: video 1280x720, ready in 2 ms
I/mediacheck: mediaplayer: effects on session 4, enabled true
I/mediacheck: mediaplayer: texture updated 122 times in 3 s
I/mediacheck: camera2: cameras [0, 1]
I/mediacheck: camera2: facing 1, 5 photo sizes
av: camera 0 opened (test pattern)
camera2: camera 0 (test pattern) opened
I/mediacheck: camera2: opened in 4 ms
camera2: session with preview, reader 640x480 format 0x23, reader 1920x1080 format 0x100
camera2: camera 0 streaming 1280x720 to 1 preview(s)
av: surface 3 shows 1280x720
av: surface 3 showed 1 frames
I/mediacheck: camera2: first frame 640x480 in 31 ms, 3 planes
av: camera 0 photo 1920x1080, 37584 bytes
perf: camera2 photo 1920x1080 in 96 ms
I/mediacheck: camera2: photo 1920x1080, 37584 bytes
av: surface 3 showed 30 frames
I/mediacheck: camera2: preview frames in 4 s: 34
I/mediacheck: old camera: 2 cameras
av: camera 0 opened (test pattern)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
camera: camera 0 (test pattern) opened (old camera API)
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
camera: preview 1280x720 on screen
av: surface 4 shows 1280x720
av: surface 4 showed 1 frames
I/mediacheck: old camera: first frame 1382400 bytes in 186 ms
I/mediacheck: old camera: preview frames in 2 s: 15
av: camera 0 photo 4032x3024, 214006 bytes
perf: camera photo 4032x3024 in 367 ms
I/mediacheck: old camera: photo 214006 bytes
av: surface 4 showed 30 frames
droid: SurfaceView 1170x660 not attached, 1 callbacks: surface not yet
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
droid: SurfaceView 1170x660 attached, 1 callbacks: surface created
extractor: 2 track(s): video/avc x180 audio/mp4a-latm x260
I/mediacheck: extractor: track 0 video/avc
I/mediacheck: extractor: track 1 audio/mp4a-latm
av: video decoder video/avc
MediaCodec: video/avc decoder 1280x720 to the screen
av: video/avc stream 1280x720
av: surface 2 shows 1280x720
av: decoded 1 samples (key)
I/mediacheck: extractor: first frame in 194 ms
av: surface 2 showed 1 frames
perf: first video frame shown 33 ms after the codec was made
av: surface 2 showed 30 frames
droid: SurfaceView 1170x660 not attached, 1 callbacks: surface not yet
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/clip.mp4
I/mediacheck: soundpool: loaded in 2 ms, status 0
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/clip.mp4
I/mediacheck: soundpool: two plays started in 0 ms, streams true true
audio: Ogg Vorbis beep.ogg decoded in 10 ms (22050 Hz, 1 channels, 0.3 s of sound)
audio: player /tmp/lab-ogg/397b99cb-3902.wav
I/mediacheck: soundpool: ogg loaded in 16 ms, status 0, plays true
audio: pcm stream 44100 Hz, 2 ch, buffer 11025 frames
I/mediacheck: extractor: decoded 34 frames in 1100 ms, 30.9 fps
audio: pcm peak 0.09 after 3 writes
I/mediacheck: audiofx: session 6, preset Heavy Metal, bass 600, enabled true
audio: pcm stream 44100 Hz, 2 ch, buffer 11025 frames
audio: microphone 16000 Hz, 1 ch (bench tone)
I/mediacheck: audiorecord: state 1, recording true, buffer 1280 bytes
I/mediacheck: mediaplayer: ogg played to the end 626 ms after start, duration 600 ms
I/mediacheck: audiofx: a second of tone through four effects, 88200 samples taken in 749 ms
I/mediacheck: audiorecord: 16000 samples in 1 s (first after 103 ms), peak 9830
audio: recorder /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/voice.m4a 44100 Hz, 1 ch (bench tone, WAV)
audio: recorded 1500 ms to /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/voice.m4a
I/mediacheck: mediarecorder: file 132358 bytes, amplitude 0
I/mediacheck: mediarecorder: recording is 1500 ms
av: video frame 320x180 at 2000 ms (bench test pattern)
I/mediacheck: thumbnail: 320x180 in 11 ms, video 1280x720, 180 frames
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
camera: preview 1440x1080 (no display)
av: video writer /tmp/probe.mp4 30 fps, turned 0
I/mediacheck: videorecord: 720p profile true
av: video writer /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/clip.mp4 30 fps with sound, turned 0
MediaRecorder: recording its camera to /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/clip.mp4
I/mediacheck: videorecord: started in 0 ms
av: recording 1440x1080
av: bench video: 60 frames 1440x1080 over 1967 ms
I/mediacheck: videorecord: file 46 bytes, stop took 1 ms
I/mediacheck: videorecord: clip nullxnull, null ms
I/mediacheck: tts: ready 0 in 1 ms, English 1
tts: says "Media check finished."
I/mediacheck: tts: speaking after 1 ms
I/mediacheck: tts: finished after 1264 ms
I/mediacheck: all checks done
```
