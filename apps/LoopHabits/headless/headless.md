SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Create some new habits' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Track your progress' -> nothing changed
- tap 'Loop Habit Tracker helps you c' -> nothing changed
- tap 'good habits.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.6 ms, 26 views measured
- one-view relayout: 0.86 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/IntentScheduler: timestamp=1797379200000 now=1797348666876
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MidnightTimer: Scheduling refresh for 30533943 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /tmp/wide/LoopHabits/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-15 153107.db
I/MidnightTimer: Pausing timer
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
D/ProfileInstaller: Installing profile for org.isoron.uhabits
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome has been deselected.
D/Log: AppIntroBaseFragm: Slide Create some new habits has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```
