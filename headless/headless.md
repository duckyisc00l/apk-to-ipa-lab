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
- android.view.inputmethod.InputMethodManager.getCurrentInputMethodInfo()

## Exploring (taps on the app's screens)
- tap 'Thanks for using FlorisBoard!' -> nothing changed
- tap 'guides you through the require' -> nothing changed
- tap 'FlorisBoard on your device.' -> nothing changed
- tap 'Enable FlorisBoard' -> nothing changed
- tap 'Android requires that every cu' -> nothing changed
- tap 'keyboard is separately enabled' -> nothing changed
- tap 'you can use it. Open the Syste' -> nothing changed
- tap 'Language & Input Settings, the' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.04 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 61.7 ms, worst 65.4 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.patrickgold.florisboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PREFS: Failure(java.io.FileNotFoundException: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/jetpref_datastore/florisboard-app-prefs.jetpref (No such file or directory))
droid-missing: android.view.inputmethod.InputMethodManager.getCurrentInputMethodInfo()
D/ProfileInstaller: Installing profile for dev.patrickgold.florisboard
```
