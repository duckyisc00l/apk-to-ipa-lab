SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'London, GB' -> nothing changed
- tap 'Refresh' -> nothing changed
- tap 'Search' -> opened a dialog
- tap '11.3 °C' -> nothing changed
- tap 'Overcast clouds' -> nothing changed
- tap 'Wind: 4.1 m/s ↗' -> nothing changed
- tap 'Pressure: 1013.0 hPa/mBar' -> nothing changed
- tap 'Humidity: 84 %' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 209 views measured
- one-view relayout: 0.27 ms, 29 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 20.9 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cz.martykan.forecastie density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
droid: 4 widget provider(s) drawing their iPhone widgets
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.5072&lon=0.1275&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/weather?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/forecast?id=2643743&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/URL: https://api.openweathermap.org/data/2.5/uvi?lat=51.50849914550781&lon=-0.1256999969482422&lang=en&mode=json&appid=66803bb34c2a6e2cfe7ad7e2beb619ec
I/Task: done successfully
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
