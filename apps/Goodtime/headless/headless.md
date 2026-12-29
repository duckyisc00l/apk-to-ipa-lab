SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()
- android.app.PictureInPictureParams$Builder.setActions()
- android.app.PictureInPictureParams$Builder.setSourceRectHint()

## Exploring (taps on the app's screens)
- tap 'Stay Focused' -> nothing changed
- tap 'Boost productivity with timed' -> nothing changed
- tap 'Choose between a structured co' -> nothing changed
- tap 'flexible count-up timer.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 13.6 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.apps.adrcotfas.goodtime density 3.0 screen 1170x2289
I/e: ACRA is enabled for com.apps.adrcotfas.goodtime, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/LocalAutoBackupManager: AutoBackupManager initialized
I/PurchaseManager: F-Droid build: enabling Pro (no billing backend)
I/TimerManager: new long break data: LongBreakData(streak=0, lastWorkEndTime=0)
I/TimerManager: new break budget: 0s
droid-missing: android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()
droid-missing: android.app.PictureInPictureParams$Builder.setActions()
I/TimerManager: new timerProfile: DomainLabel(label=Label(name=PRODUCTIVITY_DEFAULT_LABEL, colorIndex=24, orderIndex=0, useDefaultTimeProfile=true, timerProfile=TimerProfile(name=null, isCountdown=true, workDuration=25, isBreakEnabled=true, breakDuration=5, isLongBreakEnabled=false, longBreakDuration=15, sessionsBeforeLongBreak=4, workBreakRatio=3), isArchived=false), profile=TimerProfile(name=null, isCountdown=true, workDuration=25, isBreakEnabled=true, breakDuration=5, isLongBreakEnabled=false, longBreakDuration=15, sessionsBeforeLongBreak=4, workBreakRatio=3))
droid-missing: android.app.PictureInPictureParams$Builder.setSourceRectHint()
I/LocalAutoBackupManager: Backup settings changed: autoBackupEnabled=false, path=
I/LocalAutoBackupManager: Auto backup canceled
I/LocalAutoBackupManager: Auto backup canceled
D/ProfileInstaller: Installing profile for com.apps.adrcotfas.goodtime
```
