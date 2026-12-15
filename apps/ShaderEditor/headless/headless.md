SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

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
- full relayout: 0.2 ms, 29 views measured
- one-view relayout: 0.12 ms, 17 views measured

## Notes (system actions)
- GL context ES 3
- GL surface in ShaderView (depth 16, stencil 0)
- GL context ES 2

## Log (last 200 lines)
```
droid: start de.markusfisch.android.shadereditor density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
headless: GL context ES 3
headless: GL surface in ShaderView (depth 16, stencil 0)
headless: GL frame 1 (3 GL calls so far)
headless: GL context ES 2
headless: GL frame 60 (79 GL calls so far)
D/ProfileInstaller: Installing profile for de.markusfisch.android.shadereditor
```
