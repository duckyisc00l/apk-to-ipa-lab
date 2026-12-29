SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.media.AudioManager.getAudioDevicesForAttributes()
- audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet

## Exploring (taps on the app's screens)
- tap 'History' -> nothing changed
- tap 'Stats' -> nothing changed
- tap 'Irresistible sing-alongs' -> nothing changed
- tap 'Country' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 9.0 ms, worst 78.7 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.zionhuang.music density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 7164ca4c [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioManager.getAudioDevicesForAttributes()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 55dfcc6 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
I/MediaController: Init 64ba3208 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 43f9dd56 [AndroidXMedia3/1.4.1] [iphone, iPhone, Apple, 34]
droid-missing: audio effects (Loudness Enhancer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
D/ProfileInstaller: Installing profile for com.zionhuang.music
```
