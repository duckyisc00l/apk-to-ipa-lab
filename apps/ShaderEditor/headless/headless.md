SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 1295 in ShaderView 1170x2289, 1 colours on screen

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap '1/1' -> opened a dialog
- tap 'Default' -> nothing changed
- tap 'Open drawer' -> the screen changed
- tap 'Shader' -> the screen changed
- tap '#ifdef GL_FRAGMENT_PRECISION_H' -> nothing changed
- tap 'precision highp float;' -> nothing changed
- tap '#else' -> nothing changed
- tap 'precision mediump float;' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 28 views measured
- one-view relayout: 0.09 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 0.6 ms, worst 6.0 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL context ES 3
- GL surface in ShaderView (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.shadereditor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
headless: GL context ES 2
droid: SurfaceView surface held 1988 ms for the app's threads
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
headless: GL context ES 3
headless: GL surface in ShaderView (depth 16, stencil 0)
headless: GL frame 1, 1170x2289
D/ProfileInstaller: Installing profile for de.markusfisch.android.shadereditor
```
