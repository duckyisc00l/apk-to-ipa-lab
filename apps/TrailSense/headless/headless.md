SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.graphics.BitmapRegionDecoder.newInstance()
- ImageView.setImageIcon

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-11: java.util.NoSuchElementException: List is empty.
- droid-crash: uncaught on DefaultDispatcher-worker-12: java.util.NoSuchElementException: List is empty.

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 19 views measured
- one-view relayout: 0.27 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 1.8 ms, worst 1.8 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.kylecorry.trail_sense density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/TrailSenseApplication: App started
I/PreferenceMigrator: Migrating preferences from version 0 to 40
D/WM-SystemJobScheduler: Scheduling work ID b9372ac0-9190-4cb1-88d4-6d2edbfc1409 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for b9372ac0-9190-4cb1-88d4-6d2edbfc1409
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-SystemJobScheduler: Scheduling work ID 252054fb-c67c-49da-a18e-fe2b82effbfb (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 252054fb-c67c-49da-a18e-fe2b82effbfb
D/WM-Processor: Work WorkGenerationalId(workSpecId=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, generation=0) is already enqueued for processing
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=b9372ac0-9190-4cb1-88d4-6d2edbfc1409, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=252054fb-c67c-49da-a18e-fe2b82effbfb, generation=0) is already enqueued for processing
I/RepoCleanupWorker: Cleaned up repositories in 45ms with 0 failures
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
D/WM-Processor: yq3 b9372ac0-9190-4cb1-88d4-6d2edbfc1409 executed; reschedule = false
D/WM-SystemJobService: b9372ac0-9190-4cb1-88d4-6d2edbfc1409 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID b9372ac0-9190-4cb1-88d4-6d2edbfc1409
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=252054fb-c67c-49da-a18e-fe2b82effbfb, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 252054fb-c67c-49da-a18e-fe2b82effbfb executed; reschedule = false
D/WM-SystemJobService: 252054fb-c67c-49da-a18e-fe2b82effbfb executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 252054fb-c67c-49da-a18e-fe2b82effbfb
D/WM-SystemJobScheduler: Scheduling work ID 252054fb-c67c-49da-a18e-fe2b82effbfb (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
droid-missing: android.graphics.BitmapRegionDecoder.newInstance()
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 39 ms
droid-missing: ImageView.setImageIcon
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-small drawn 510x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-large drawn 1092x1146 px, 1 place(s) to tap, in 26 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-large drawn 1092x1146 px, 1 place(s) to tap, in 26 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 26 ms
droid: 15 widget provider(s) drawing their iPhone widgets
droid-crash: uncaught on DefaultDispatcher-worker-11: java.util.NoSuchElementException: List is empty.
	at x2.g(Unknown Source)
	at si0.Y0(Unknown Source)
	at tr.s(Unknown Source)
	at tr.e(Unknown Source)
	at ga0.c0(Unknown Source)
	at tk2.c0(Unknown Source)
	at x82.N(Unknown Source)
	at gj4.r(Unknown Source)
	at js4.s(Unknown Source)
	at js4.g(Unknown Source)
	at rs2.s(Unknown Source)
	at rs2.g(Unknown Source)
	at oy2.t(Unknown Source)
	at q12.A(Unknown Source)
	at ks4.s(Unknown Source)
	at so.j(Unknown Source)
	at t01.run(Unknown Source)
	at uq1.run(Unknown Source)
	at cp4.run(Unknown Source)
	at jp0.run(Unknown Source)
	Suppressed: lz0: [eg4{Cancelling}@481a266d, Dispatchers.Default]
	Suppressed: lz0: [eg4{Cancelling}@71934e02, Dispatchers.Default]

droid-crash: uncaught on DefaultDispatcher-worker-12: java.util.NoSuchElementException: List is empty.
	at x2.g(Unknown Source)
	at si0.Y0(Unknown Source)
	at tr.s(Unknown Source)
	at tr.e(Unknown Source)
	at ga0.c0(Unknown Source)
	at tk2.c0(Unknown Source)
	at x82.N(Unknown Source)
	at gj4.r(Unknown Source)
	at js4.s(Unknown Source)
	at js4.g(Unknown Source)
	at rs2.s(Unknown Source)
	at rs2.g(Unknown Source)
	at oy2.t(Unknown Source)
	at q12.A(Unknown Source)
	at ks4.s(Unknown Source)
	at so.j(Unknown Source)
	at t01.run(Unknown Source)
	at uq1.run(Unknown Source)
	at cp4.run(Unknown Source)
	at jp0.run(Unknown Source)
	Suppressed: lz0: [eg4{Cancelling}@481a266d, Dispatchers.Default]
	Suppressed: lz0: [eg4{Cancelled}@71934e02, Dispatchers.Default]

droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-small drawn 510x510 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-small drawn 510x510 px, 1 place(s) to tap, in 18 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-small drawn 510x510 px, 1 place(s) to tap, in 36 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-small drawn 510x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-medium drawn 1092x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-medium drawn 1092x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-medium drawn 1092x510 px, 1 place(s) to tap, in 13 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-medium drawn 1092x510 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 6 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-large drawn 1092x1146 px, 1 place(s) to tap, in 25 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-large drawn 1092x1146 px, 1 place(s) to tap, in 25 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-medium drawn 1092x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-large drawn 1092x1146 px, 1 place(s) to tap, in 23 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-large drawn 1092x1146 px, 1 place(s) to tap, in 24 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-large drawn 1092x1146 px, 1 place(s) to tap, in 26 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-small drawn 510x510 px, 1 place(s) to tap, in 37 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 29 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-small drawn 510x510 px, 1 place(s) to tap, in 176 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-medium drawn 1092x510 px, 1 place(s) to tap, in 78 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-large drawn 1092x1146 px, 1 place(s) to tap, in 57 ms
D/ProfileInstaller: Installing profile for com.kylecorry.trail_sense
```
