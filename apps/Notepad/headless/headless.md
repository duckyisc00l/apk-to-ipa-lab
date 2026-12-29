SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 4 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- system service print

## Exploring (taps on the app's screens)
- tap 'No notes found' -> opened a dialog
- tap 'Notepad' -> opened a dialog
- tap 'Welcome to Notepad!' -> opened a dialog
- tap 'To create a note, click the Ne' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 15 views measured
- one-view relayout: 0.54 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 4.5 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.farmerbb.notepad density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service print
D/ProfileInstaller: Installing profile for com.farmerbb.notepad
```
