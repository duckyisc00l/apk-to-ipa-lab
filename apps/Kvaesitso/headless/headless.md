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
- android.icu.util.LocaleData.getMeasurementSystem()
- android.view.Window.setBackgroundBlurRadius()
- ContentResolver.query content://org.tasks
- intent android.intent.action.SHOW_ALARMS null
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap '11' -> nothing changed
- tap '33' -> nothing changed
- tap 'Tuesday, December 29, 2026' -> the screen changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'Set Kvaesitso as default home' -> nothing changed
- tap 'shortcuts.' -> nothing changed
- tap 'Turn off' -> the screen changed
- tap 'Web search' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 4.4 ms, worst 80.5 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 1000 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 1000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 1000 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- openUrl content://com.android.calendar/time/1798544004668
- open https://www.google.com/search?q=a

## Log (last 200 lines)
```
droid: start de.mm20.launcher2.release density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.icu.util.LocaleData.getMeasurementSystem()
D/WM-SystemJobScheduler: Scheduling work ID b002214d-080d-4823-bdc4-ef76ae7bf185 (de.mm20.launcher2.currencies.ExchangeRateWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for b002214d-080d-4823-bdc4-ef76ae7bf185
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=b002214d-080d-4823-bdc4-ef76ae7bf185, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
droid-missing: android.view.Window.setBackgroundBlurRadius()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b002214d-080d-4823-bdc4-ef76ae7bf185, generation=0)
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.currencies.ExchangeRateWorker
D/MM20: Updating currency exchange rates
D/WM-Processor: Work WorkGenerationalId(workSpecId=b002214d-080d-4823-bdc4-ef76ae7bf185, generation=0) is already enqueued for processing
D/WM-SystemJobScheduler: Scheduling work ID a3ca27e0-5809-4884-b72f-9e20540a1e63 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for a3ca27e0-5809-4884-b72f-9e20540a1e63
D/WM-SystemJobScheduler: Scheduling work ID 1f56e270-09e7-49b3-ab91-701409057553 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 1f56e270-09e7-49b3-ab91-701409057553
D/WM-Processor: Processor cancelling a3ca27e0-5809-4884-b72f-9e20540a1e63
D/WM-Processor: WorkerWrapper could not be found for a3ca27e0-5809-4884-b72f-9e20540a1e63
D/WM-SystemJobScheduler: Cancelling work ID a3ca27e0-5809-4884-b72f-9e20540a1e63, Job ID 1
D/WM-GreedyScheduler: Cancelling work ID a3ca27e0-5809-4884-b72f-9e20540a1e63
D/WM-SystemJobScheduler: Scheduling work ID 2370f7d1-bfeb-4099-a8a4-4cee755d1f02 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 2370f7d1-bfeb-4099-a8a4-4cee755d1f02
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=a3ca27e0-5809-4884-b72f-9e20540a1e63, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=1f56e270-09e7-49b3-ab91-701409057553, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for a3ca27e0-5809-4884-b72f-9e20540a1e63; Processor.stopWork = false, reason: -512
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=2370f7d1-bfeb-4099-a8a4-4cee755d1f02, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1f56e270-09e7-49b3-ab91-701409057553, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=2370f7d1-bfeb-4099-a8a4-4cee755d1f02, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=1f56e270-09e7-49b3-ab91-701409057553, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=2370f7d1-bfeb-4099-a8a4-4cee755d1f02, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID a3ca27e0-5809-4884-b72f-9e20540a1e63
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.weather.WeatherUpdateWorker
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.weather.WeatherUpdateWorker
D/WeatherUpdateWorker: Requesting weather data
headless: location updates started (accuracy 0 m, every 1000 ms)
droid-missing: ContentResolver.query content://org.tasks
headless: location updates stopped
headless: location updates started (accuracy 100 m, every 1000 ms)
headless: location updates stopped
headless: geocode 51.50073,-0.12463
W/WeatherUpdateWorker: Weather update failed
D/WeatherUpdateWorker: Requesting weather data
headless: location updates started (accuracy 0 m, every 1000 ms)
headless: location updates stopped
headless: location updates started (accuracy 100 m, every 1000 ms)
headless: location updates stopped
headless: geocode 51.50073,-0.12463
W/WeatherUpdateWorker: Weather update failed
I/WM-WorkerWrapper: Worker result RETRY for Work [ id=1f56e270-09e7-49b3-ab91-701409057553, class=de.mm20.launcher2.weather.WeatherUpdateWorker, tags={ de.mm20.launcher2.weather.WeatherUpdateWorker } ]
I/WM-WorkerWrapper: Worker result RETRY for Work [ id=2370f7d1-bfeb-4099-a8a4-4cee755d1f02, class=de.mm20.launcher2.weather.WeatherUpdateWorker, tags={ de.mm20.launcher2.weather.WeatherUpdateWorker,weather } ]
D/WM-Processor: Processor 1f56e270-09e7-49b3-ab91-701409057553 executed; reschedule = true
D/WM-SystemJobService: 1f56e270-09e7-49b3-ab91-701409057553 executed on JobScheduler
D/WM-SystemJobScheduler: Cancelling work ID 1f56e270-09e7-49b3-ab91-701409057553, Job ID 2
D/WM-Processor: Processor 2370f7d1-bfeb-4099-a8a4-4cee755d1f02 executed; reschedule = true
D/WM-SystemJobService: 2370f7d1-bfeb-4099-a8a4-4cee755d1f02 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 1f56e270-09e7-49b3-ab91-701409057553
D/WM-SystemJobScheduler: Scheduling work ID 1f56e270-09e7-49b3-ab91-701409057553 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 4
D/WM-SystemJobScheduler: Scheduling work ID 2370f7d1-bfeb-4099-a8a4-4cee755d1f02 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 3
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b002214d-080d-4823-bdc4-ef76ae7bf185, class=de.mm20.launcher2.currencies.ExchangeRateWorker, tags={ de.mm20.launcher2.currencies.ExchangeRateWorker } ]
D/WM-Processor: Processor b002214d-080d-4823-bdc4-ef76ae7bf185 executed; reschedule = false
D/WM-SystemJobService: b002214d-080d-4823-bdc4-ef76ae7bf185 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b002214d-080d-4823-bdc4-ef76ae7bf185
D/WM-SystemJobScheduler: Scheduling work ID b002214d-080d-4823-bdc4-ef76ae7bf185 (de.mm20.launcher2.currencies.ExchangeRateWorker), Job ID 0
D/ProfileInstaller: Installing profile for de.mm20.launcher2.release
droid-missing: intent android.intent.action.SHOW_ALARMS null
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time/1798544004668: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1798544004668
headless: open content://com.android.calendar/time/1798544004668
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x1, action 2)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x1, action 2)
headless: open https://www.google.com/search?q=a
```
