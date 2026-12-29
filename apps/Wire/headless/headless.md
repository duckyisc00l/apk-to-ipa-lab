SUMMARY: PASS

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

## Exploring (taps on the app's screens)
- tap 'Next' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 3.9 ms, worst 3.9 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.wire density 3.0 screen 1170x2289
W/GooglePlayServicesUtil: com.wire requires the Google Play Store, but it is missing.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/WireApplication: startup:application.onCreate.begin
I/SQLiteConnection: Database keying operation returned:0
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/WireApplication: startup:application.onCreate.afterSetup (+137ms)
I/WireApplication: startup:deferred.startup.begin
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/WireActivity: startup:activity.onCreate.begin
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/WireActivity: startup:activity.onCreate.afterSuper (+50ms)
I/WireActivity: startup:activity.startupCoroutine.begin (+57ms)
I/WireActivity: startup:activity.observePersistentConnectionStatus.start (+57ms)
E/CoreLogic: DataNotFound
E/CoreLogic: DataNotFound
I/WireActivity: startup:activity.initialAppState.start (+73ms)
I/SQLiteConnection: Database keying operation returned:0
I/SQLiteConnection: Database keying operation returned:0
I/WireApplication: startup:activity.started:WireActivity
E/CoreLogic: DataNotFound
I/WireApplication: startup:activity.resumed:WireActivity
I/WireApplication: startup:deferred.lifecycleObserver.attach
I/WireApplication: startup:deferred.globalObservers.observe.start
I/WireApplication: startup:deferred.syncLifecycle.observe.start
I/WireActivity: startup:activity.initialAppState.resolved:app/new_welcome_empty_start_screen (+108ms)
I/WireApplication: startup:deferred.callBackground.observe.start
E/CoreLogic: DataNotFound
W/WireAppLogger: GlobalObserversManager: unable to get current valid session, skipping pending messages retry on app open: SessionNotFound
I/WireApplication: startup:deferred.assetUpload.observe.start
I/WireApplication: startup:deferred.driveUploadNotification.observe.start
E/CoreLogic: DataNotFound
E/CoreLogic: DataNotFound
I/WireApplication: startup:deferred.offlineDownloadService.observe.start
I/WireApplication: startup:deferred.recentlyEndedCall.observe.start
E/CoreLogic: DataNotFound
D/WM-SystemJobScheduler: Scheduling work ID ca3f4346-737c-479c-bc45-23570631d5a4 (com.wire.kalium.logic.sync.WrapperWorker), Job ID 0
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/WireActivity: startup:activity.setContent.done (+254ms)
I/WireActivity: startup:activity.splash.hide (+254ms)
I/WireActivity: startup:activity.splash.dismissed (+254ms)
I/WireActivity: startup:activity.deferredLogging.triggered (+254ms)
I/WireActivity: startup:activity.initialIntent.dispatched (+254ms)
I/WireApplication: startup:deferred.logging.begin
I/WireApplication: startup:deferred.logging.end
E/CoreLogic: DataNotFound
E/CoreLogic: DataNotFound
D/AnonymousAnalyticsManagerImpl: View tracking is disabled for this build.
D/AnonymousAnalyticsManagerImpl: View tracking is disabled for this build.
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/CoreLogic: DataNotFound
D/ProfileInstaller: Installing profile for com.wire
```
