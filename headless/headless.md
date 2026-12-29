SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.location.GnssStatus$Callback.<init>
- android.location.LocationManager.registerGnssStatusCallback()

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 16 views measured
- one-view relayout: 0.15 ms, 10 views measured

## Notes (system actions)
- location updates started (accuracy 0 m, every 3000 ms)
- location updates stopped
- location updates started (accuracy 100 m, every 3000 ms)

## Log (last 200 lines)
```
droid: start app.organicmaps density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/LogsManager: Logging started
I/MwmApplication: (main) Initializing application
I/OMcore: (main) platform/string_storage_base.cpp:24 StringStorageBase(): Settings path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/settings.ini
W/OMcore: (main) platform/string_storage_base.cpp:49 StringStorageBase(): Loading settings: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/settings.ini; READ; No such file or directory
I/LogsManager: Init file logging
I/LogsManager: isFileLoggingEnabled preference: false
I/LogsManager: Logging to system log
D/GmsApiAvailability: As we can't know right now if the later desired feature is available, we just pretend it to be.
I/NavigationService: (main) 
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Utils: (main) showOnLockScreen = true window = android.view.Window@4e70a728
I/SensorHelper: (main) rotation = 1
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/StoragePathManager: (main) Currently configured storage: N/A
I/StoragePathManager: (main) Begin scanning storages
I/StoragePathManager: (main) Accepted /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/ - external, 112789049344 available of 154894188544 bytes, emulated, state=mounted, primary, label='Internal storage'
I/StoragePathManager: (main) Accepted /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/ - internal, 112789049344 available of 154894188544 bytes
I/StoragePathManager: (main) End scanning storages
I/StoragePathManager: (main) Looking for map files in available storages...
I/StoragePathManager: (main) No map files found at /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/
I/StoragePathManager: (main) No map files found at /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/
I/StoragePathManager: (main) Using default storage /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/
I/OMcore: (main) platform/AndroidPlatform.cpp:124 Initialize(): Flavor name: fdroid
I/OMcore: (main) platform/AndroidPlatform.cpp:125 Initialize(): Build type name: release
I/OMcore: (main) platform/AndroidPlatform.cpp:143 SetWritableDir(): Writable path =  /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/
I/OMcore: (main) platform/AndroidPlatform.cpp:131 Initialize(): Apk path =  /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
I/OMcore: (main) platform/AndroidPlatform.cpp:132 Initialize(): Temporary path =  /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/
I/OrganicMaps: (main) Platform initialized
W/OMcore: (main) platform/platform_android.cpp:134 GetReader(): Can't get reader for: countries.json in scope w
I/OMcore: (main) storage/storage.cpp:1613 LoadCountriesFile(): Loaded countries list for version: 261222
I/OMcore: (main) storage/storage.cpp:183 Storage(): Terrain grid: 1702 blocks, 1159 regions, version 261104
W/OMcore: (main) platform/platform_android.cpp:134 GetReader(): Can't get reader for: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/external/files/notes.xml in scope f
I/OMcore: (main) search/processor.cpp:207 SetPreferredLocale(): New preferred locale: en
W/OMcore: (Thread-7) platform/platform_android.cpp:134 GetReader(): Can't get reader for: countries.json in scope w
W/OMcore: (main) platform/platform_android.cpp:134 GetReader(): Can't get reader for: countries.json in scope w
I/OMcore: (main) map/framework.cpp:433 Framework(): System languages: en
W/OMcore: (main) power_management/power_manager.cpp:69 Load(): Cannot read power manager config file. Exception: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/power_manager_config; READ; No such file or directory
W/OMcore: (Thread-8) platform/platform_android.cpp:126 GetReader(): Can't get reader: LocateZipException /home/vagrant/build/app.organicmaps/libs/coding/zip_reader.cpp:107, "Can't locate file inside zip assets/World.mwm"
W/OMcore: (Thread-8) platform/platform_android.cpp:134 GetReader(): Can't get reader for: World.mwm in scope r
W/OMcore: (Thread-8) platform/local_country_file_utils.cpp:297 FindAllLocalMapsAndCleanup(): Can't find any: World Reason: File not found World.mwm
I/OrganicMaps: (main) Framework initialized
I/LocationState: (main) 
I/LocationState: (main) 
I/LocationState: (main) provider = AndroidNativeProvider mInFirstRun = true oldInterval = 0 interval = 3000
W/OMcore: (Thread-8) platform/platform_android.cpp:126 GetReader(): Can't get reader: LocateZipException /home/vagrant/build/app.organicmaps/libs/coding/zip_reader.cpp:107, "Can't locate file inside zip assets/WorldCoasts.mwm"
W/OMcore: (Thread-8) platform/platform_android.cpp:134 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
W/OMcore: (Thread-8) platform/local_country_file_utils.cpp:297 FindAllLocalMapsAndCleanup(): Can't find any: WorldCoasts Reason: File not found WorldCoasts.mwm
I/OMcore: (Thread-8) map/framework.cpp:705 operator()(): Finished async loading
W/OMcore: (Thread-7) search/geocoder.cpp:709 CacheWorldLocalities(): Can't find World map file.
W/OMcore: (Thread-7) search/cities_boundaries_table.cpp:47 Load(): Can't find World map file.
W/OMcore: (Thread-7) search/processor.cpp:335 LoadCitiesBoundaries(): Can't load cities boundaries
headless: location updates started (accuracy 0 m, every 3000 ms)
headless: location updates stopped
headless: location updates started (accuracy 100 m, every 3000 ms)
droid-missing: android.location.GnssStatus$Callback.<init>
droid-missing: android.location.LocationManager.registerGnssStatusCallback()
W/TtsPlayer: (main) Failed to get usable languages Locale "id" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "ca" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "da" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "et" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "eu" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "gl" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "hr" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sw" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "hu" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "lt" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "nl" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "nb" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "pl" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "pt_PT" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "pt_BR" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "ro" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sk" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sl" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sq" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "fi" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sv" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "vi" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "tr" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "cs" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "el" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "be" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "bg" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "ru" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "sr" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "uk" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "hy" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "he" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "ar" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "fa" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "mr" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "hi" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "th" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "lo" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "zh_CN" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "zh_TW" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "zh_HK" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "zh_MO" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "yue" is not supported by current TTS engine
W/TtsPlayer: (main) Failed to get usable languages Locale "ko" is not supported by current TTS engine
I/OMcore: (main) routing/routing_session.cpp:899 SetTurnNotificationsLocale(): The language for turn notifications is en
W/onAccuracyChanged: Sensor android.sensor.rotation_vector has changed accuracy to 3
I/OMcore: (main) map/bookmark_manager.cpp:3067 SaveBookmarks(): See async files below (SaveKmlFileSafe)
I/OMcore: (Thread-1) map/bookmark_helpers.cpp:602 SaveKmlFileSafe(): Save kml file of type FileType [.kml] to /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/files/bookmarks/My Places.kml
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/Utils: (main) KeepScreenOn = true window = android.view.Window@47289387
W/OMcore: (main) platform/platform_android.cpp:126 GetReader(): Can't get reader: LocateZipException /home/vagrant/build/app.organicmaps/libs/coding/zip_reader.cpp:107, "Can't locate file inside zip assets/World.mwm"
W/OMcore: (main) platform/platform_android.cpp:134 GetReader(): Can't get reader for: World.mwm in scope r
W/OMcore: (main) platform/local_country_file_utils.cpp:297 FindAllLocalMapsAndCleanup(): Can't find any: World Reason: File not found World.mwm
W/OMcore: (main) platform/platform_android.cpp:126 GetReader(): Can't get reader: LocateZipException /home/vagrant/build/app.organicmaps/libs/coding/zip_reader.cpp:107, "Can't locate file inside zip assets/WorldCoasts.mwm"
W/OMcore: (main) platform/platform_android.cpp:134 GetReader(): Can't get reader for: WorldCoasts.mwm in scope r
W/OMcore: (main) platform/local_country_file_utils.cpp:297 FindAllLocalMapsAndCleanup(): Can't find any: WorldCoasts Reason: File not found WorldCoasts.mwm
I/OMcore: (main) platform/platform_unix_impl.cpp:112 GetWritableStorageStatus(): statfs return = 0 ; block size = 4096 ; blocks available = 27536022
I/OMcore: (main) platform/platform_unix_impl.cpp:121 GetWritableStorageStatus(): Free space check: requested = 65440577 ; available = 112787546112
I/Utils: (main) showOnLockScreen = true window = android.view.Window@47289387
I/SensorHelper: (main) rotation = 1
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget app_organicmaps_widget_TrackRecordingWidget-small drawn 510x510 px, 2 place(s) to tap, in 80 ms
droid: widget app_organicmaps_widget_TrackRecordingWidget-medium drawn 1092x510 px, 2 place(s) to tap, in 29 ms
droid: widget app_organicmaps_widget_TrackRecordingWidget-large drawn 1092x1146 px, 2 place(s) to tap, in 77 ms
D/ProfileInstaller: Installing profile for app.organicmaps
```
