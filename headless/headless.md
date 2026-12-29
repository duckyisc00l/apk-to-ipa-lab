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
- tap '■ 2:00' -> the screen changed
- tap 'Stockfish' -> the screen changed
- tap '□ 2:00' -> the screen changed
- tap '1. White's move' -> the screen changed
- tap 'Custom Button 3' -> the screen changed
- tap 'Custom Button 2' -> the screen changed
- tap 'Player' -> the screen changed
- tap 'Computer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 39 views measured
- one-view relayout: 0.07 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 3.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.petero.droidfish density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient7850' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient7850' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4337' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4339' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4341' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4343' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4345' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4347' not found
E/SVGAndroidRenderer: Stroke reference '#linearGradient4349' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient4351' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient3918' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient4010' not found
E/SVGAndroidRenderer: Fill reference '#linearGradient3918' not found
E/SVGAndroidRenderer: Fill reference '#radialGradient3846' not found
droid-toast: Engine error: Cannot run program "/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/engine/engine.exe": an iPhone app can't start other programs
D/tourguide: enforceMotionType 1
D/tourguide: enforceMotionType 2
```
