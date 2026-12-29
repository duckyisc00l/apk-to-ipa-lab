SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- ImageView.setImageIcon

## Smoothness
- idle layouts: 0 in 1 s (4 views measured)
- idle main thread: longest task 236 ms, 1 over 16 ms
- full relayout: 0.4 ms, 17 views measured
- one-view relayout: 0.36 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 1dd9c9e9-d8d8-4dd6-a198-52f6af035586
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
D/WM-SystemJobScheduler: Scheduling work ID 848b68ff-4984-4120-a726-cb253695bc6c (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 848b68ff-4984-4120-a726-cb253695bc6c
D/WM-Processor: Work WorkGenerationalId(workSpecId=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, generation=0) is already enqueued for processing
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0)
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1dd9c9e9-d8d8-4dd6-a198-52f6af035586, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=848b68ff-4984-4120-a726-cb253695bc6c, generation=0) is already enqueued for processing
I/RepoCleanupWorker: Cleaned up repositories in 21ms with 0 failures
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
D/WM-Processor: yq3 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 executed; reschedule = false
D/WM-SystemJobService: 1dd9c9e9-d8d8-4dd6-a198-52f6af035586 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 1dd9c9e9-d8d8-4dd6-a198-52f6af035586
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=848b68ff-4984-4120-a726-cb253695bc6c, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 848b68ff-4984-4120-a726-cb253695bc6c executed; reschedule = false
D/WM-SystemJobService: 848b68ff-4984-4120-a726-cb253695bc6c executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 848b68ff-4984-4120-a726-cb253695bc6c
D/WM-SystemJobScheduler: Scheduling work ID 848b68ff-4984-4120-a726-cb253695bc6c (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 206 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 101 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 235 ms
droid: 15 widget provider(s) drawing their iPhone widgets
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-small drawn 510x510 px, 1 place(s) to tap, in 74 ms
droid-missing: ImageView.setImageIcon
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-small drawn 510x510 px, 1 place(s) to tap, in 99 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-small drawn 510x510 px, 1 place(s) to tap, in 149 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-small drawn 510x510 px, 1 place(s) to tap, in 87 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-small drawn 510x510 px, 1 place(s) to tap, in 131 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-small drawn 510x510 px, 1 place(s) to tap, in 77 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-medium drawn 1092x510 px, 1 place(s) to tap, in 152 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-small drawn 510x510 px, 1 place(s) to tap, in 132 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-small drawn 510x510 px, 1 place(s) to tap, in 68 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-medium drawn 1092x510 px, 1 place(s) to tap, in 222 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-medium drawn 1092x510 px, 1 place(s) to tap, in 133 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-medium drawn 1092x510 px, 1 place(s) to tap, in 218 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-medium drawn 1092x510 px, 1 place(s) to tap, in 124 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-medium drawn 1092x510 px, 1 place(s) to tap, in 104 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetLocation-large drawn 1092x1146 px, 1 place(s) to tap, in 411 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSun-large drawn 1092x1146 px, 1 place(s) to tap, in 276 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-small drawn 510x510 px, 1 place(s) to tap, in 62 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetMoon-large drawn 1092x1146 px, 1 place(s) to tap, in 199 ms
droid: widget com_kylecorry_trail_sense_tools_flashlight_widgets_AppWidgetFlashlight-large drawn 1092x1146 px, 1 place(s) to tap, in 378 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-medium drawn 1092x510 px, 1 place(s) to tap, in 181 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-medium drawn 1092x510 px, 1 place(s) to tap, in 156 ms
droid: widget com_kylecorry_trail_sense_tools_pedometer_widgets_AppWidgetPedometer-large drawn 1092x1146 px, 1 place(s) to tap, in 188 ms
droid: widget com_kylecorry_trail_sense_tools_paths_widgets_AppWidgetBacktrack-large drawn 1092x1146 px, 1 place(s) to tap, in 276 ms
droid: widget com_kylecorry_trail_sense_tools_sensors_widgets_AppWidgetElevation-large drawn 1092x1146 px, 1 place(s) to tap, in 226 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-small drawn 510x510 px, 1 place(s) to tap, in 96 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-medium drawn 1092x510 px, 1 place(s) to tap, in 129 ms
droid: widget com_kylecorry_trail_sense_tools_beacons_widgets_AppWidgetNearbyBeacons-large drawn 1092x1146 px, 1 place(s) to tap, in 139 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressureChart-large drawn 1092x1146 px, 1 place(s) to tap, in 125 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-medium drawn 1092x510 px, 1 place(s) to tap, in 154 ms
droid: widget com_kylecorry_trail_sense_tools_astronomy_widgets_AppWidgetSunAndMoonChart-large drawn 1092x1146 px, 1 place(s) to tap, in 282 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-small drawn 510x510 px, 1 place(s) to tap, in 35 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-small drawn 510x510 px, 1 place(s) to tap, in 34 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-medium drawn 1092x510 px, 1 place(s) to tap, in 54 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-medium drawn 1092x510 px, 1 place(s) to tap, in 132 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetPressure-large drawn 1092x1146 px, 1 place(s) to tap, in 55 ms
droid: widget com_kylecorry_trail_sense_tools_weather_widgets_AppWidgetWeather-large drawn 1092x1146 px, 1 place(s) to tap, in 117 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTides-small drawn 510x510 px, 1 place(s) to tap, in 42 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTideChart-small drawn 510x510 px, 1 place(s) to tap, in 126 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTides-medium drawn 1092x510 px, 1 place(s) to tap, in 55 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTides-large drawn 1092x1146 px, 1 place(s) to tap, in 231 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTideChart-medium drawn 1092x510 px, 1 place(s) to tap, in 54 ms
droid: widget com_kylecorry_trail_sense_tools_tides_widgets_AppWidgetTideChart-large drawn 1092x1146 px, 1 place(s) to tap, in 224 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-small drawn 510x510 px, 1 place(s) to tap, in 333 ms
D/ProfileInstaller: Installing profile for com.kylecorry.trail_sense
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-medium drawn 1092x510 px, 1 place(s) to tap, in 339 ms
droid: widget com_kylecorry_trail_sense_tools_map_widgets_AppWidgetMap-large drawn 1092x1146 px, 1 place(s) to tap, in 236 ms
```
