SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Open Sudoku' -> nothing changed
- tap 'Advent calendar' -> opened WelcomeInputActivity
- tap 'Still to do: day 25' -> opened WelcomeInputActivity
- tap 'RANDOM' -> opened a dialog
- tap 'Puzzle Lists' -> opened FolderListActivity
- tap '5 folders · 225 puzzles' -> opened FolderListActivity
- tap 'Settings' -> opened GameSettingsActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 34 views measured
- one-view relayout: 0.05 ms, 9 views measured

## Speed on the bench (taps)
- tap response: median 26.7 ms, worst 77.8 ms over 7 taps
- frame rate after taps: 59.0 fps (10 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.opensudoku density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for org.moire.opensudoku
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
