SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Title' -> opened a dialog
- tap '0 songs' -> the screen changed
- tap 'Damn, this is so empty!' -> the screen changed
- tap 'Hint: You can add media folder' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 15 views measured
- one-view relayout: 0.20 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 14.5 ms, worst 41.7 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.zyrouge.symphony density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/MediaSessionCompat: Couldn't find a unique registered media button receiver in the given context.
D/ProfileInstaller: Installing profile for io.github.zyrouge.symphony
```
