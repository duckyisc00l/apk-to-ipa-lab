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
- tap 'Welcome' -> nothing changed
- tap 'Special Thanks' -> nothing changed
- tap 'Policies' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Weather Provider' -> nothing changed
- tap 'OpenWeatherMap' -> the screen changed
- tap 'TEST API KEY' -> nothing changed
- tap 'Open-Meteo' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 65 views measured
- one-view relayout: 0.30 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 55.0 ms over 8 taps
- frame rate after taps: 59.8 fps (3 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ominous.quickweather density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
