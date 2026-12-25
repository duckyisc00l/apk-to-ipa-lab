SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 60000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 42% 79%` -> ok
- `wait 8000` -> ok
- `shot 1-race` -> saved 1-race.png
- `tapxy 85% 80%` -> ok
- `wait 2000` -> ok
- `tapxy 85% 80%` -> ok
- `wait 3000` -> ok
- `shot 2-driving` -> saved 2-driving.png
- `wait 8000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 170 in c 2289x1170, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.turborace.game density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
```
