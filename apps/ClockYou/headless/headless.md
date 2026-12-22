SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.AnalogClock.<init>

## Exploring (taps on the app's screens)
- tap 'Full-screen alarms' -> nothing changed
- tap 'appear over the lock screen.' -> nothing changed
- tap 'Maybe later' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 17.0 ms, worst 39.0 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.bnyro.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 447 ms
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 41 ms
droid: widget com_bnyro_clock_presentation_widgets_DigitalClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 48 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 19 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget com_bnyro_clock_presentation_widgets_VerticalClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 50 ms
droid-missing: android.widget.AnalogClock.<init>
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-small drawn 510x510 px, 1 place(s) to tap, in 6 ms
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_bnyro_clock_presentation_widgets_AnalogClockWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
D/ProfileInstaller: Installing profile for com.bnyro.clock
```
