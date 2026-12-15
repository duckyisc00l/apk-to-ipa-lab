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
- tap 'EUR' -> nothing changed
- tap 'European Euro' -> nothing changed
- tap 'USD' -> the screen changed
- tap 'US dollar' -> nothing changed
- tap '0.932' -> the screen changed
- tap '1.073' -> the screen changed
- tap 'GBP' -> the screen changed
- tap 'Pound sterling' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 24 views measured
- one-view relayout: 0.15 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.currency density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
droid: focus android.widget.EditText{217ed35e id 7f05001e}
```
