SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'No hosts configured' -> nothing changed
- tap 'Add host' -> the screen changed
- tap 'Nickname' -> nothing changed; keyboard came up, typed text showed
- tap 'Protocol' -> opened a menu or pop-up
- tap 'ssh' -> nothing changed
- tap 'Username' -> nothing changed; keyboard came up, typed text showed
- tap 'Host' -> nothing changed
- tap 'Port' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 9.3 ms, worst 71.0 ms over 8 taps
- frame rate after taps: 59.0 fps (12 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.connectbot density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /tmp/wide/ConnectBot/out/work/bundle/res/raw/bell.ogg
droid: Conscrypt replaced by the platform TLS
audio: can't read /tmp/wide/ConnectBot/out/work/bundle/res/raw/bell.ogg: java.io.IOException: Failed to instantiate extractor.
D/ProfileInstaller: Installing profile for org.connectbot
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x8001, action 6)
```
