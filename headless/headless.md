SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Intent.parseIntent()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 26 views measured
- one-view relayout: 0.69 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-missing: android.content.Intent.parseIntent()
D/IntentScheduler: timestamp=1796774400000 now=1796769871086
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
I/MidnightTimer: Scheduling refresh for 4529738 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-08 224431.db
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
D/ProfileInstaller: Installing profile for org.isoron.uhabits
```
