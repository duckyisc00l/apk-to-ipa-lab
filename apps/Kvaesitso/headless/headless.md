SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.icu.util.LocaleData.getMeasurementSystem()
- android.view.Window.setBackgroundBlurRadius()
- ContentResolver.query content://org.tasks
- intent android.intent.action.SHOW_ALARMS null
- ContentResolver.openInputStream content://com.android.calendar

## Exploring (taps on the app's screens)
- tap '02' -> nothing changed
- tap 'Tuesday, December 22, 2026' -> the screen changed
- tap 'Search' -> nothing changed; keyboard came up, typed text showed
- tap 'Set Kvaesitso as default home' -> nothing changed
- tap 'shortcuts.' -> nothing changed
- tap 'Turn off' -> the screen changed
- tap 'Web search' -> the screen changed
- tap 'YouTube' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 17.1 ms, worst 85.9 ms over 8 taps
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
- openUrl content://com.android.calendar/time/1797948143803
- open https://www.google.com/search?q=a
- open https://www.youtube.com/results?search_query=a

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
D/WM-SystemJobScheduler: Scheduling work ID c8f165f9-333f-4cd2-918e-9328e09bd300 (de.mm20.launcher2.currencies.ExchangeRateWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for c8f165f9-333f-4cd2-918e-9328e09bd300
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=c8f165f9-333f-4cd2-918e-9328e09bd300, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c8f165f9-333f-4cd2-918e-9328e09bd300, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=c8f165f9-333f-4cd2-918e-9328e09bd300, generation=0) is already enqueued for processing
droid-missing: android.view.Window.setBackgroundBlurRadius()
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.currencies.ExchangeRateWorker
D/MM20: Updating currency exchange rates
D/WM-SystemJobScheduler: Scheduling work ID a8a98c90-d1e8-4630-941a-871c80399d51 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for a8a98c90-d1e8-4630-941a-871c80399d51
D/WM-SystemJobScheduler: Scheduling work ID 377597af-9985-46f0-a65d-6d558217f768 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 2
D/WM-GreedyScheduler: Starting work for 377597af-9985-46f0-a65d-6d558217f768
D/WM-Processor: Processor cancelling a8a98c90-d1e8-4630-941a-871c80399d51
D/WM-Processor: WorkerWrapper could not be found for a8a98c90-d1e8-4630-941a-871c80399d51
D/WM-SystemJobScheduler: Cancelling work ID a8a98c90-d1e8-4630-941a-871c80399d51, Job ID 1
D/WM-GreedyScheduler: Cancelling work ID a8a98c90-d1e8-4630-941a-871c80399d51
D/WM-SystemJobScheduler: Scheduling work ID 9ca88fcd-4517-47ba-93cc-b5b0f2b07273 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 3
D/WM-GreedyScheduler: Starting work for 9ca88fcd-4517-47ba-93cc-b5b0f2b07273
W/WM-Processor: Didn't find WorkSpec for id WorkGenerationalId(workSpecId=a8a98c90-d1e8-4630-941a-871c80399d51, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=377597af-9985-46f0-a65d-6d558217f768, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for a8a98c90-d1e8-4630-941a-871c80399d51; Processor.stopWork = false, reason: -512
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9ca88fcd-4517-47ba-93cc-b5b0f2b07273, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=377597af-9985-46f0-a65d-6d558217f768, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9ca88fcd-4517-47ba-93cc-b5b0f2b07273, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=377597af-9985-46f0-a65d-6d558217f768, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.weather.WeatherUpdateWorker
D/WM-WorkerWrapper: Starting work for de.mm20.launcher2.weather.WeatherUpdateWorker
D/WeatherUpdateWorker: Requesting weather data
D/WM-Processor: Work WorkGenerationalId(workSpecId=9ca88fcd-4517-47ba-93cc-b5b0f2b07273, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID a8a98c90-d1e8-4630-941a-871c80399d51
headless: location updates started (accuracy 0 m, every 1000 ms)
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
I/WM-WorkerWrapper: Worker result RETRY for Work [ id=377597af-9985-46f0-a65d-6d558217f768, class=de.mm20.launcher2.weather.WeatherUpdateWorker, tags={ de.mm20.launcher2.weather.WeatherUpdateWorker } ]
I/WM-WorkerWrapper: Worker result RETRY for Work [ id=9ca88fcd-4517-47ba-93cc-b5b0f2b07273, class=de.mm20.launcher2.weather.WeatherUpdateWorker, tags={ de.mm20.launcher2.weather.WeatherUpdateWorker,weather } ]
D/WM-Processor: Processor 377597af-9985-46f0-a65d-6d558217f768 executed; reschedule = true
D/WM-SystemJobService: 377597af-9985-46f0-a65d-6d558217f768 executed on JobScheduler
droid-missing: ContentResolver.query content://org.tasks
D/WM-SystemJobScheduler: Cancelling work ID 377597af-9985-46f0-a65d-6d558217f768, Job ID 2
D/WM-GreedyScheduler: Cancelling work ID 377597af-9985-46f0-a65d-6d558217f768
D/WM-SystemJobScheduler: Scheduling work ID 377597af-9985-46f0-a65d-6d558217f768 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 4
D/WM-SystemJobScheduler: Scheduling work ID 9ca88fcd-4517-47ba-93cc-b5b0f2b07273 (de.mm20.launcher2.weather.WeatherUpdateWorker), Job ID 3
D/WM-Processor: Processor 9ca88fcd-4517-47ba-93cc-b5b0f2b07273 executed; reschedule = true
D/WM-SystemJobService: 9ca88fcd-4517-47ba-93cc-b5b0f2b07273 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c8f165f9-333f-4cd2-918e-9328e09bd300, class=de.mm20.launcher2.currencies.ExchangeRateWorker, tags={ de.mm20.launcher2.currencies.ExchangeRateWorker } ]
D/WM-Processor: Processor c8f165f9-333f-4cd2-918e-9328e09bd300 executed; reschedule = false
D/WM-SystemJobService: c8f165f9-333f-4cd2-918e-9328e09bd300 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c8f165f9-333f-4cd2-918e-9328e09bd300
D/WM-SystemJobScheduler: Scheduling work ID c8f165f9-333f-4cd2-918e-9328e09bd300 (de.mm20.launcher2.currencies.ExchangeRateWorker), Job ID 0
D/ProfileInstaller: Installing profile for de.mm20.launcher2.release
droid-missing: intent android.intent.action.SHOW_ALARMS null
droid-missing: ContentResolver.openInputStream content://com.android.calendar
links: can't read content://com.android.calendar/time/1797948143803: java.io.FileNotFoundException: No content provider: content://com.android.calendar/time/1797948143803
headless: open content://com.android.calendar/time/1797948143803
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x1, action 2)
bench: keyboard up for androidx.compose.ui.platform.AndroidComposeView (input type 0x1, action 2)
headless: open https://www.google.com/search?q=a
headless: open https://www.youtube.com/results?search_query=a
```
