SUMMARY: FAIL

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 0-start` -> saved 0-start.png
- `wait 15000` -> ok
- `shot 1-later` -> saved 1-later.png
- `tapxy 50% 50%` -> FAIL (nothing handles a tap there)

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.takeSurface()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 35 views measured
- one-view relayout: 0.09 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start br.com.nfsindustries.Pong density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/PopupManager: You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments
droid-missing: android.view.Window.takeSurface()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 not attached, 1 callbacks: surface not yet
D/LVLDL: Service Bound
droid: SurfaceView 2289x1170 not attached, 1 callbacks: surface not yet
```
