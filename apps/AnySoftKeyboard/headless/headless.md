SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome!' -> the screen changed
- tap '<━<' -> the screen changed
- tap '2ŵω' -> the screen changed
- tap '₁₂³ⁿ' -> the screen changed
- tap '123' -> the screen changed
- tap 'Thank you for giving AnySoftKe' -> the screen changed
- tap 'As with any other Android keyb' -> the screen changed
- tap 'enable AnySoftKeyboard in Andr' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 1 in 1 s (15 views measured)
- idle main thread: longest task 3 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.10 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 4.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.menny.android.anysoftkeyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
```
