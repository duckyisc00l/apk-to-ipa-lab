SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 01-later` -> saved 01-later.png
- `tapxy 50% 50%` -> ok
- `wait 5000` -> ok
- `shot 02-after-tap` -> saved 02-after-tap.png
- `wait 10000` -> ok
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 1 in k 1170x2289, 64 or more colours on screen

## Missing Android features hit
- system service textservices
- android.view.View.requestUnbufferedDispatch()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.retiolus.exhale density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service textservices
W/AccessibilityBridge: can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection
W/AccessibilityBridge: can't invoke AccessibiiltyRecord#getSourceNodeId with reflection
W/AccessibilityBridge: can't access childNodeIdsField with reflection
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget net_retiolus_exhale_CounterWidget-small drawn 510x510 px, 0 place(s) to tap, in 214 ms
droid: widget net_retiolus_exhale_CounterWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 31 ms
droid: widget net_retiolus_exhale_CounterWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 52 ms
D/ProfileInstaller: Installing profile for net.retiolus.exhale
droid: SurfaceView surface held 1988 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.view.View.requestUnbufferedDispatch()
```
