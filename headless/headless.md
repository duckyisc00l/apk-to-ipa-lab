SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.AdapterViewAnimator.<init>
- android.widget.StackView.<init>
- android.widget.AdapterViewAnimator.setAdapter()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 26 views measured
- one-view relayout: 0.59 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/IntentScheduler: timestamp=1798588800000 now=1798527889247
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MidnightTimer: Scheduling refresh for 60911661 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-29 070449.db
I/MidnightTimer: Pausing timer
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
droid-missing: android.widget.AdapterViewAnimator.<init>
droid-missing: android.widget.StackView.<init>
droid-missing: android.widget.AdapterViewAnimator.setAdapter()
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 40 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 17 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 21 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 11 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 35 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 16 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 19 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 33 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 13 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 32 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 30 ms
droid: 6 widget provider(s) drawing their iPhone widgets
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 8 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 30 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 15 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 32 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 13 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 29 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 14 ms
droid: widget org_isoron_uhabits_widgets_FrequencyWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 31 ms
D/ProfileInstaller: Installing profile for org.isoron.uhabits
```
