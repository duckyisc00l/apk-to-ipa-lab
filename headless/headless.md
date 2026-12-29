SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: 5 in pa2 1170x1144, 2 colours on screen

## Missing Android features hit
- android.icu.lang.UCharacter.getDirection()
- android.content.ContentResolver.getMasterSyncAutomatically()
- android.view.View.setVerticalScrollbarPosition()

## Exploring (taps on the app's screens)
- tap 'Telegram X' -> nothing changed
- tap 'The world's fastest messaging' -> nothing changed
- tap 'It is free and secure.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 48 views measured
- one-view relayout: 0.06 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 60.6 ms, worst 61.9 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)
- GL context ES 2
- GL surface in pa2 (depth 16, stencil 0)

## Log (last 200 lines)
```
droid: start org.thunderdog.challegram density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.icu.lang.UCharacter.getDirection()
droid-missing: android.content.ContentResolver.getMasterSyncAutomatically()
droid-missing: android.view.View.setVerticalScrollbarPosition()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x1144 attached, 1 callbacks: surface created
droid: SurfaceView surface held 2002 ms for the app's threads
droid: SurfaceView 1170x1144 attached, 1 callbacks: surface created
headless: GL context ES 2
headless: GL surface in pa2 (depth 16, stencil 0)
headless: GL frame 1, 1170x1144
D/ProfileInstaller: Installing profile for org.thunderdog.challegram
```
