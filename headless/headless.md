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
native frames: 0 in SurfaceView 0x0, 0 colours on screen

## Missing Android features hit
- android.view.Window.takeSurface()
- android.os.PowerManager.addThermalStatusListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 21 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.Raushan.indian_runner5 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE4: [NetworkChangedManager] Network Available: 100
V/UE4: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE4: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE4: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE4: [GameApp] App in foreground
D/UE4: [GameActivity] Target SDK is 29.  This may cause issues if permissions are denied by the user.
headless: GL context ES 2
headless: GL surface released after 0 frames
droid-missing: android.view.Window.takeSurface()
droid-missing: android.os.PowerManager.addThermalStatusListener()
W/PopupManager: You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
```
