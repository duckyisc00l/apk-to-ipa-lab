SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 4 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'J2ME Loader' -> opened a dialog
- tap 'Search' -> opened a dialog
- tap 'view' -> opened a dialog
- tap 'Warning' -> opened a dialog
- tap 'OK' -> the screen changed
- tap 'Search…' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 46 views measured
- one-view relayout: 0.14 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 3.2 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ru.playsoftware.j2meloader density 3.0 screen 1170x2289
I/a: ACRA is enabled for ru.playsoftware.j2meloader, initializing...
I/a: ACRA is disabled for ru.playsoftware.j2meloader
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for ru.playsoftware.j2meloader
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3574e198 id 7f09024a}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3574e198 id 7f09024a}
```
