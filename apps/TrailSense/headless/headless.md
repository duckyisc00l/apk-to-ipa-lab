SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.graphics.BitmapRegionDecoder.newInstance()
- ImageView.setImageIcon

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.util.NoSuchElementException: List is empty.
- droid-crash: uncaught on DefaultDispatcher-worker-3: java.util.NoSuchElementException: List is empty.

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.19 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 1.4 ms, worst 1.4 ms over 1 taps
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
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID d281acc7-2247-49d1-bfd9-0abe9c2a90ca (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-GreedyScheduler: Starting work for d281acc7-2247-49d1-bfd9-0abe9c2a90ca
D/WM-SystemJobScheduler: Scheduling work ID d17a39bb-091d-438b-8385-26de7dad29e2 (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for d17a39bb-091d-438b-8385-26de7dad29e2
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=d281acc7-2247-49d1-bfd9-0abe9c2a90ca, generation=0)
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=d17a39bb-091d-438b-8385-26de7dad29e2, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d281acc7-2247-49d1-bfd9-0abe9c2a90ca, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=d17a39bb-091d-438b-8385-26de7dad29e2, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=d281acc7-2247-49d1-bfd9-0abe9c2a90ca, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=d17a39bb-091d-438b-8385-26de7dad29e2, generation=0) is already enqueued for processing
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d281acc7-2247-49d1-bfd9-0abe9c2a90ca, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-Processor: yq3 d281acc7-2247-49d1-bfd9-0abe9c2a90ca executed; reschedule = false
D/WM-SystemJobService: d281acc7-2247-49d1-bfd9-0abe9c2a90ca executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID d281acc7-2247-49d1-bfd9-0abe9c2a90ca
I/RepoCleanupWorker: Cleaned up repositories in 25ms with 0 failures
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=d17a39bb-091d-438b-8385-26de7dad29e2, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 d17a39bb-091d-438b-8385-26de7dad29e2 executed; reschedule = false
D/WM-SystemJobService: d17a39bb-091d-438b-8385-26de7dad29e2 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID d17a39bb-091d-438b-8385-26de7dad29e2
D/WM-SystemJobScheduler: Scheduling work ID d17a39bb-091d-438b-8385-26de7dad29e2 (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
droid-missing: android.graphics.BitmapRegionDecoder.newInstance()
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 33 ms
droid-missing: ImageView.setImageIcon
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-small drawn 510x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-medium drawn 1092x510 px, 1 place(s) to tap, in 18 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: 15 widget provider(s) drawing their iPhone widgets
droid-crash: uncaught on DefaultDispatcher-worker-6: java.util.NoSuchElementException: List is empty.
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
	Suppressed: lz0: [eg4{Cancelling}@47bcee9d, Dispatchers.Default]
	Suppressed: lz0: [eg4{Cancelling}@4365dcf8, Dispatchers.Default]

droid-crash: uncaught on DefaultDispatcher-worker-3: java.util.NoSuchElementException: List is empty.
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
	Suppressed: lz0: [eg4{Cancelling}@47bcee9d, Dispatchers.Default]
	Suppressed: lz0: [eg4{Cancelled}@4365dcf8, Dispatchers.Default]

droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-small drawn 510x510 px, 1 place(s) to tap, in 38 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-medium drawn 1092x510 px, 1 place(s) to tap, in 107 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-large drawn 1092x1146 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-small drawn 510x510 px, 1 place(s) to tap, in 66 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 33 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-medium drawn 1092x510 px, 1 place(s) to tap, in 19 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-large drawn 1092x1146 px, 1 place(s) to tap, in 38 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-small drawn 510x510 px, 1 place(s) to tap, in 263 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-medium drawn 1092x510 px, 1 place(s) to tap, in 137 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-large drawn 1092x1146 px, 1 place(s) to tap, in 173 ms
D/ProfileInstaller: Installing profile for com.kylecorry.trail_sense
```
