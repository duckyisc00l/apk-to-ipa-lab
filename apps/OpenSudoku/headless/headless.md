SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.media.ToneGenerator.<init>

## Exploring (taps on the app's screens)
- tap 'OpenSudoku' -> opened a dialog
- tap 'Clean, open-source Sudoku' -> nothing changed
- tap '🎲  Play random puzzle' -> the screen changed
- tap 'Puzzle #19' -> the screen changed
- tap 'Mistakes: 0' -> the screen changed
- tap 'Hints: 0' -> nothing changed
- tap '⏱ 00:01' -> nothing changed
- tap '⏱ 00:02' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 15 views measured
- one-view relayout: 0.40 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 17.2 ms, worst 192.3 ms over 8 taps
- frame rate after taps: 59.3 fps (9 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.opensudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for org.moire.opensudoku
droid-missing: android.media.ToneGenerator.<init>
```
