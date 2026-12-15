SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'My Music' -> nothing changed
- tap 'Open navigation drawer' -> the screen changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> the screen changed
- tap 'No albums found.' -> nothing changed
- tap 'No artists found.' -> nothing changed
- tap 'No tracks found.' -> nothing changed
- tap '00:00' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 120 views measured
- one-view relayout: 0.08 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.odyssey density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
D/ProfileInstaller: Installing profile for org.gateshipone.odyssey
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3ec11999 id 7f090216}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{3ec11999 id 7f090216}
```
