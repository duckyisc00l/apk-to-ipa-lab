SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 71%` -> ok
- `wait 6000` -> ok
- `shot 1-levels` -> saved 1-levels.png
- `tapxy 25% 38%` -> ok
- `wait 8000` -> ok
- `shot 1b-level-1` -> saved 1b-level-1.png
- `tapxy 90% 85%` -> ok
- `wait 2000` -> ok
- `tapxy 90% 85%` -> ok
- `wait 2000` -> ok
- `shot 2-playing` -> saved 2-playing.png
- `tapxy 10% 85%` -> ok
- `wait 4000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 592 in GameActivitySurfaceView 2289x1170, 64 or more colours on screen

## Missing Android features hit
- android.view.View.setOnCapturedPointerListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.maheshwaran.bouncingorb density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/gti.InputConnection: InputConnection created
D/gti.InputConnection: setEditorInfo
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/GameActivity: Looking for library libgame.so
I/GameActivity: Found library libgame.so. Loading...
droid-missing: android.view.View.setOnCapturedPointerListener()
droid: SurfaceView 0x0 attached, 2 callbacks: surface not yet
V/GameActivity: onImeInsetsChanged from Text Listener
droid: SurfaceView 2289x1170 attached, 2 callbacks: surface created
droid: SurfaceView 2289x1170 attached, 2 callbacks: surface created
E/Unity: java.lang.ClassNotFoundException: com.google.android.play.core.assetpacks.AssetPackManager
V/GameActivity: onImeInsetsChanged from Text Listener
D/gti.InputConnection: setSoftKeyboardActive, active: false
```
