SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Catima' -> nothing changed
- tap 'Click the + plus button to add' -> nothing changed
- tap 'from the ⋮ menu' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 18 views measured
- one-view relayout: 0.14 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 59.9 ms, worst 61.8 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.hackerchick.catima density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for me.hackerchick.catima, initializing...
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget drawing (no widget placed yet) protect.card_locker.ListWidget: java.lang.ArithmeticException: / by zero
D/ProfileInstaller: Installing profile for me.hackerchick.catima
```
