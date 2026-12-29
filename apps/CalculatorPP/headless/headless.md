SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.util.TimingLogger.<init>
- android.util.TimingLogger.reset()
- android.util.TimingLogger.addSplit()
- android.util.TimingLogger.dumpToLog()

## Exploring (taps on the app's screens)
- tap 'Choose mode' -> nothing changed
- tap 'Simple' -> opened a dialog
- tap 'NEXT' -> the screen changed
- tap 'Choose theme' -> nothing changed
- tap 'Dark' -> opened a dialog
- tap '3.1415' -> nothing changed
- tap 'Thank you for choosing Calcula' -> nothing changed
- tap 'Calculator++ is a powerful too' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 40 views measured
- one-view relayout: 0.08 ms, 25 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 35.2 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.solovyev.android.calculator density 3.0 screen 1170x2289
droid-missing: android.util.TimingLogger.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.util.TimingLogger.reset()
droid-missing: android.util.TimingLogger.addSplit()
droid-missing: android.util.TimingLogger.dumpToLog()
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: focus org.solovyev.android.calculator.EditorView{205d38da id 7f09005f}
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-small drawn 510x510 px, 31 place(s) to tap, in 71 ms
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-medium drawn 1092x510 px, 31 place(s) to tap, in 31 ms
droid: widget org_solovyev_android_calculator_widget_CalculatorWidget-large drawn 1092x1146 px, 31 place(s) to tap, in 61 ms
```
