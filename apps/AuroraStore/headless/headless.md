SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'About' -> opened a dialog
- tap 'Learn more about Aurora Store' -> opened a dialog
- tap 'FAQs' -> the screen changed
- tap 'Have questions? Find out the a' -> nothing changed
- tap 'Source code' -> the screen changed
- tap 'Find out what's inside' -> nothing changed
- tap 'Learn how Aurora Store uses yo' -> the screen changed
- tap 'Disclaimer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 1.6 ms, worst 25.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/POLICY.md
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/DISCLAIMER.md

## Log (last 200 lines)
```
droid: start com.aurora.store density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HttpClient: Proxy is disabled
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/MigrationReceiver: No need to run migrations
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for com.aurora.store
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/POLICY.md
headless: in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/DISCLAIMER.md
```
