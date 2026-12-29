SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Show password' -> nothing changed
- tap 'Forgot Password?' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 54 views measured
- one-view relayout: 0.34 ms, 51 views measured

## Speed on the bench (taps)
- tap response: median 2.9 ms, worst 2.9 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)
- in-app browser https://commons.wikimedia.org/wiki/Special:PasswordReset

## Log (last 200 lines)
```
droid: start fr.free.nrw.commons density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for fr.free.nrw.commons, initializing...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-small drawn 510x510 px, 1 place(s) to tap, in 42 ms
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 30 ms
droid: widget fr_free_nrw_commons_widget_PicOfDayAppWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
V/OkHttp: --> GET https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/Palenis_December_2021-1.jpg/330px-Palenis_December_2021-1.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail
V/OkHttp: <-- 200 OK https://thumb.wikimedia.org/wikipedia/commons/thumb/4/44/Palenis_December_2021-1.jpg/330px-Palenis_December_2021-1.jpg?utm_source=commons.wikimedia.org&utm_campaign=imageinfo&utm_content=thumbnail (161ms, 42696-byte body)
D/ProfileInstaller: Installing profile for fr.free.nrw.commons
D/UrlUtilsKt: Launching web url https://commons.wikimedia.org/wiki/Special:PasswordReset
headless: in-app browser https://commons.wikimedia.org/wiki/Special:PasswordReset
```
