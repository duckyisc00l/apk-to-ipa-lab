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
- tap '0.840' -> the screen changed
- tap '1.190' -> the screen changed
- tap 'GBP' -> the screen changed
- tap 'Pound sterling' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 24 views measured
- one-view relayout: 0.04 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 3.2 ms, worst 9.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.currency density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 59 ms
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 39 ms
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 51 ms
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-small drawn 510x510 px, 3 place(s) to tap, in 15 ms
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-medium drawn 1092x510 px, 3 place(s) to tap, in 25 ms
droid: widget org_billthefarmer_currency_CurrencyWidgetProvider-large drawn 1092x1146 px, 3 place(s) to tap, in 46 ms
droid: focus android.widget.EditText{49e5f737 id 7f05001e}
droid: focus android.widget.EditText{49e5f737 id 7f05001e}
droid: focus android.widget.EditText{49e5f737 id 7f05001e}
droid: focus android.widget.EditText{49e5f737 id 7f05001e}
```
