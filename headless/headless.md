SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 85%` -> ok
- `wait 3000` -> ok
- `tapxy 50% 85%` -> ok
- `wait 6000` -> ok
- `shot 1-after-play` -> saved 1-after-play.png
- `tapxy 50% 50%` -> ok
- `wait 2000` -> ok
- `tapxy 50% 50%` -> ok
- `wait 3000` -> ok
- `shot 2-playing` -> saved 2-playing.png
- `wait 5000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 963 in InputEnabledSurfaceView 1170x2289, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.11 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.Avt0r.Pendulum density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/gti.InputConnection: InputConnection created
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/GameActivity: Looking for library libgame.so
I/GameActivity: Found library libgame.so. Loading...
droid: SurfaceView 0x0 attached, 2 callbacks: surface not yet
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
droid: SurfaceView 1170x2289 attached, 2 callbacks: surface created
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
droid: full screen on
droid: SurfaceView 1170x2289 attached, 2 callbacks: surface created
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: onApplyWindowInsetstrue
V/GameActivity: onImeInsetsChanged from Text Listener
```
