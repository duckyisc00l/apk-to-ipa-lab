SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.AdapterViewAnimator.<init>
- android.widget.StackView.<init>
- android.widget.AdapterViewAnimator.setAdapter()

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
- full relayout: 0.8 ms, 26 views measured
- one-view relayout: 0.50 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 4.2 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/IntentScheduler: timestamp=1798588800000 now=1798540814862
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MidnightTimer: Scheduling refresh for 47985964 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /tmp/wide/LoopHabits/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-29 104015.db
I/MidnightTimer: Pausing timer
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
droid-missing: android.widget.AdapterViewAnimator.<init>
droid-missing: android.widget.StackView.<init>
droid-missing: android.widget.AdapterViewAnimator.setAdapter()
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 39 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 41 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 48 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: 6 widget provider(s) drawing their iPhone widgets
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 20 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 43 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 45 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 44 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 42 ms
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
