SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- BitmapShader

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 34 views measured
- one-view relayout: 0.18 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.siggen density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
audio: pcm stream 48000 Hz, 1 ch, buffer 1920 frames
droid-missing: BitmapShader
audio: pcm peak 1.0 after 3 writes
```
