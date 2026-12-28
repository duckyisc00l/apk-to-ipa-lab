SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 30000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 27% 79%` -> ok
- `wait 2000` -> ok
- `shot 1-started` -> saved 1-started.png
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `shot 2-flapping` -> saved 2-flapping.png
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `swipe 50% 50% 50% 50% 150` -> ok
- `wait 100` -> ok
- `shot 3-flapping-more` -> saved 3-flapping-more.png
- `wait 6000` -> ok
- `shot 4-later` -> saved 4-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1115 in SurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.DefaultCompany.FlappyBird density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
audio: pcm peak 0.0 after 300 writes
```
