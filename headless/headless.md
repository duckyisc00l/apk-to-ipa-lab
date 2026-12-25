SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 59%` -> ok
- `wait 6000` -> ok
- `shot 1-how-to` -> saved 1-how-to.png
- `wait 4000` -> ok
- `tapxy 50% 95%` -> ok
- `wait 4000` -> ok
- `tapxy 50% 95%` -> ok
- `wait 5000` -> ok
- `shot 2-level` -> saved 2-level.png
- `tapxy 45% 60%` -> ok
- `wait 3000` -> ok
- `shot 3-belt-tapped` -> saved 3-belt-tapped.png
- `tapxy 56% 45%` -> ok
- `wait 4000` -> ok
- `shot 4-later` -> saved 4-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 491 in d 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.carapacik.beltz density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager
```
