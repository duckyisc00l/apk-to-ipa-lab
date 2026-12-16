SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 42 views measured
- one-view relayout: 0.04 ms, 9 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.droid.check density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LabCheck: obb dir /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/Android/obb/lab.droid.check: []
audio: pcm stream 44100 Hz, 1 ch, buffer 1764 frames
I/LabCheck: audiotrack played 11025 of 11025 frames
audio: decoder audio/mpeg 44100 Hz x1
I/LabCheck: mediacodec output {sample-rate=44100, pcm-encoding=2, mime=audio/raw, channel-count=1}
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/tone.wav
I/LabCheck: mediacodec decoded 21 mp3 frames to 24192 samples, peak 0
I/LabCheck: mediaplayer ready, duration 250 ms
```
