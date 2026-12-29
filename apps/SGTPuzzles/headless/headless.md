SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## App errors (first line of each)
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 5 views measured

## Notes (system actions)
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
- open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles

## Log (last 200 lines)
```
droid: start name.boyle.chris.sgtpuzzles density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-toast: Puzzles is missing a required file! Try reinstalling from Google Play
headless: open https://play.google.com/store/apps/details?id=name.boyle.chris.sgtpuzzles
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
D/ProfileInstaller: Installing profile for name.boyle.chris.sgtpuzzles
```
