SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet

## Exploring (taps on the app's screens)
- tap 'History' -> nothing changed
- tap 'Stats' -> nothing changed
- tap 'GET INTO THE SPIRIT' -> nothing changed
- tap 'The holiday season' -> nothing changed
- tap 'Christmas Hits' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.2 ms, worst 97.6 ms over 5 taps
- frame rate after taps: 59.6 fps (3 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 36b4091c [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 35229f85 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
I/MediaController: Init 72c28d64 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 385e36d4 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
D/ProfileInstaller: Installing profile for com.zionhuang.music
```
