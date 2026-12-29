SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- framework drawable @android:drawable/ic_menu_myplaces
- ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory

## Exploring (taps on the app's screens)
- tap 'Memo Game' -> opened a dialog
- tap 'Open navigation drawer' -> the screen changed
- tap 'Single Player' -> nothing changed
- tap 'Dual player' -> nothing changed
- tap 'Easy' -> nothing changed
- tap 'NEW GAME' -> opened MemoActivity
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 82 views measured
- one-view relayout: 0.08 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 14.0 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlymemory density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: framework drawable @android:drawable/ic_menu_myplaces
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.openInputStream android.resource://org.secuso.privacyfriendlymemory
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
