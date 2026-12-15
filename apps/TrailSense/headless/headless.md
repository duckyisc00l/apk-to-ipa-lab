SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'NEXT' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 17 views measured
- one-view relayout: 0.30 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 (com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764, generation=0)
E/WM-WorkerFactory: Could not instantiate com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
java.lang.reflect.InvocationTargetException
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at gj4.i(Unknown Source)
	at ph5.e(Unknown Source)
	at nh5.s(Unknown Source)
	at nh5.e(Unknown Source)
	at ga0.c0(Unknown Source)
	at tk2.c0(Unknown Source)
	at nh5.s(Unknown Source)
	at nh5.e(Unknown Source)
	at ri.s(Unknown Source)
	at so.j(Unknown Source)
	at t01.run(Unknown Source)
	at uq1.a(Unknown Source)
	at uq1.run(Unknown Source)
	at cp4.run(Unknown Source)
	at jp0.run(Unknown Source)
Caused by: java.lang.IllegalStateException: No service registered for ci4
	at b21.i(Unknown Source)
	at qy0.b(Unknown Source)
	at com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker.<init>(Unknown Source)
	... 20 more

E/WM-WorkerWrapper: Could not create Worker com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker
I/WM-WorkerWrapper: Worker result FAILURE for Work [ id=e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764, class=com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker, tags={ com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker,com.kylecorry.trail_sense.68103245 } ]
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764, generation=0)
D/WM-Processor: yq3 e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 executed; reschedule = false
D/WM-SystemJobService: e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 7a939a2d-7b5d-45ce-a78e-77be579d0bfa (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/WM-GreedyScheduler: Starting work for 7a939a2d-7b5d-45ce-a78e-77be579d0bfa
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764, generation=0)
D/WM-GreedyScheduler: Cancelling work ID e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764
D/WM-Processor: yq3: processing WorkGenerationalId(workSpecId=7a939a2d-7b5d-45ce-a78e-77be579d0bfa, generation=0)
D/WM-WorkerWrapper: com.kylecorry.trail_sense.settings.migrations.PedometerPreferenceMigrationWorker is not in ENQUEUED state. Nothing more to do
D/WM-WorkerWrapper: Status for e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 is FAILED ; not doing any work
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7a939a2d-7b5d-45ce-a78e-77be579d0bfa, generation=0)
D/WM-Processor: yq3 e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764 executed; reschedule = false
D/WM-WorkerWrapper: Starting work for com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker
D/WM-Processor: Work WorkGenerationalId(workSpecId=7a939a2d-7b5d-45ce-a78e-77be579d0bfa, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID e56fa4fd-6665-4fd2-80ff-3c5d4b5d0764
I/RepoCleanupWorker: Cleaned up repositories in 26ms with 0 failures
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/MarkwonImagesPlugin: `pl.droidsonroids.gif:android-gif-drawable:*` dependency is missing, please add to your project explicitly if you wish to use GIF media-decoder
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7a939a2d-7b5d-45ce-a78e-77be579d0bfa, class=com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker, tags={ com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker,com.kylecorry.trail_sense.2739523 } ]
D/WM-Processor: yq3 7a939a2d-7b5d-45ce-a78e-77be579d0bfa executed; reschedule = false
D/WM-SystemJobService: 7a939a2d-7b5d-45ce-a78e-77be579d0bfa executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 7a939a2d-7b5d-45ce-a78e-77be579d0bfa
D/WM-SystemJobScheduler: Scheduling work ID 7a939a2d-7b5d-45ce-a78e-77be579d0bfa (com.kylecorry.trail_sense.main.persistence.RepoCleanupWorker), Job ID 1
D/ProfileInstaller: Installing profile for com.kylecorry.trail_sense
```
