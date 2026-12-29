SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- android.database.AbstractWindowedCursor.<init>
- android.database.AbstractWindowedCursor.setWindow()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> nothing changed
- tap 'Hi there.' -> nothing changed
- tap 'Ready for a faster browser tha' -> nothing changed
- tap 'you in control?' -> nothing changed
- tap 'AI is always optional, and pri' -> nothing changed
- tap 'protection is always on.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 46 views measured
- one-view relayout: 0.36 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 59.8 ms, worst 61.9 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
droid-missing: drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
D/Trackers: isLightModeEnabled for SYSTEM_DEFAULT true
D/WM-Processor: Processor 77be7465-59da-4bd6-bd79-38451810f36d executed; reschedule = false
D/WM-SystemJobService: 77be7465-59da-4bd6-bd79-38451810f36d executed on JobScheduler
D/WM-Processor: Processor ab35cbd8-71b4-4d17-b225-1b0ae3fe41e2 executed; reschedule = false
D/WM-SystemJobService: ab35cbd8-71b4-4d17-b225-1b0ae3fe41e2 executed on JobScheduler
D/WM-Processor: Processor c64351a1-f8c1-4228-bf03-632a70c09e1d executed; reschedule = false
D/WM-SystemJobService: c64351a1-f8c1-4228-bf03-632a70c09e1d executed on JobScheduler
D/WM-Processor: Processor 9e382185-cf4d-4b32-a5b6-250a42745d49 executed; reschedule = false
D/WM-SystemJobService: 9e382185-cf4d-4b32-a5b6-250a42745d49 executed on JobScheduler
D/WM-Processor: Processor 55492c22-f497-4ee8-a761-b2345a4c8226 executed; reschedule = false
D/WM-SystemJobService: 55492c22-f497-4ee8-a761-b2345a4c8226 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.statistics.api.OfflinePixelWorker
D/WM-Processor: Processor 2859958c-575c-4ee9-acc1-b519808c3a7c executed; reschedule = false
D/WM-SystemJobService: 2859958c-575c-4ee9-acc1-b519808c3a7c executed on JobScheduler
D/WM-Processor: Processor 629a216e-e43c-4a7a-948a-155cc5e272fa executed; reschedule = false
D/WM-SystemJobService: 629a216e-e43c-4a7a-948a-155cc5e272fa executed on JobScheduler
D/WM-Processor: Processor 725e9a10-99fd-421c-a269-8a4a3141b150 executed; reschedule = false
D/WM-SystemJobService: 725e9a10-99fd-421c-a269-8a4a3141b150 executed on JobScheduler
D/WM-Processor: Processor 33049541-4a07-4d36-a005-c170fa3b8bfc executed; reschedule = false
D/WM-SystemJobService: 33049541-4a07-4d36-a005-c170fa3b8bfc executed on JobScheduler
D/WM-Processor: Processor dad6df91-0cd3-4bc2-905e-96b3422b0eb3 executed; reschedule = false
D/WM-SystemJobService: dad6df91-0cd3-4bc2-905e-96b3422b0eb3 executed on JobScheduler
D/WM-Processor: Processor 729afb25-0c72-41bb-aef4-cc9227b8e271 executed; reschedule = false
D/WM-SystemJobService: 729afb25-0c72-41bb-aef4-cc9227b8e271 executed on JobScheduler
D/WM-Processor: Processor 562c54f2-48b1-4d26-8dd5-0fb6f9a336a3 executed; reschedule = false
D/WM-SystemJobService: 562c54f2-48b1-4d26-8dd5-0fb6f9a336a3 executed on JobScheduler
W/LOTTIE: Animation contains merge paths but they are disabled.
D/WM-GreedyScheduler: Cancelling work ID 77be7465-59da-4bd6-bd79-38451810f36d
D/WM-SystemJobScheduler: Scheduling work ID 2859958c-575c-4ee9-acc1-b519808c3a7cJob ID 4
D/WM-SystemJobScheduler: Scheduling work ID 629a216e-e43c-4a7a-948a-155cc5e272faJob ID 10
D/WM-SystemJobScheduler: Scheduling work ID 725e9a10-99fd-421c-a269-8a4a3141b150Job ID 7
D/WM-SystemJobScheduler: Scheduling work ID 33049541-4a07-4d36-a005-c170fa3b8bfcJob ID 15
D/WM-SystemJobScheduler: Scheduling work ID dad6df91-0cd3-4bc2-905e-96b3422b0eb3Job ID 12
D/WM-SystemJobScheduler: Scheduling work ID 729afb25-0c72-41bb-aef4-cc9227b8e271Job ID 11
D/WM-SystemJobScheduler: Scheduling work ID 562c54f2-48b1-4d26-8dd5-0fb6f9a336a3Job ID 16
D/WM-GreedyScheduler: Cancelling work ID ab35cbd8-71b4-4d17-b225-1b0ae3fe41e2
D/WM-GreedyScheduler: Cancelling work ID c64351a1-f8c1-4228-bf03-632a70c09e1d
D/WM-GreedyScheduler: Cancelling work ID 9e382185-cf4d-4b32-a5b6-250a42745d49
D/WM-GreedyScheduler: Cancelling work ID 55492c22-f497-4ee8-a761-b2345a4c8226
D/WM-GreedyScheduler: Cancelling work ID 2859958c-575c-4ee9-acc1-b519808c3a7c
D/WM-GreedyScheduler: Cancelling work ID 629a216e-e43c-4a7a-948a-155cc5e272fa
D/WM-GreedyScheduler: Cancelling work ID 725e9a10-99fd-421c-a269-8a4a3141b150
D/WM-GreedyScheduler: Cancelling work ID 33049541-4a07-4d36-a005-c170fa3b8bfc
D/WM-GreedyScheduler: Cancelling work ID dad6df91-0cd3-4bc2-905e-96b3422b0eb3
D/WM-GreedyScheduler: Cancelling work ID 729afb25-0c72-41bb-aef4-cc9227b8e271
D/WM-GreedyScheduler: Cancelling work ID 562c54f2-48b1-4d26-8dd5-0fb6f9a336a3
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=578bd24d-e577-4d20-8d54-adf8c3971720, tags={ com.duckduckgo.app.privacy.cleanup.TrackersDbCleanerWorker,TrackersBlockedDbCleanerTag } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=61da2fd1-534b-40a6-bfb6-600f71618fb0, tags={ com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker,APP_TRACKER_LIST_UPDATE_WORKER_TAG } ]
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 258 ms
droid: 5 widget provider(s) drawing their iPhone widgets
D/WM-Processor: Processor 578bd24d-e577-4d20-8d54-adf8c3971720 executed; reschedule = false
D/WM-SystemJobService: 578bd24d-e577-4d20-8d54-adf8c3971720 executed on JobScheduler
D/WM-Processor: Processor 61da2fd1-534b-40a6-bfb6-600f71618fb0 executed; reschedule = false
D/WM-SystemJobService: 61da2fd1-534b-40a6-bfb6-600f71618fb0 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 578bd24d-e577-4d20-8d54-adf8c3971720Job ID 5
D/WM-SystemJobScheduler: Scheduling work ID 61da2fd1-534b-40a6-bfb6-600f71618fb0Job ID 9
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c531a795-999f-481f-8bfb-e1a1ef0d1e95, tags={ com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker,FINGERPRINT_PROTECTION_SEED_WORKER_TAG } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5d2697b4-69e9-4314-8a5b-aa774df01c80, tags={ com.duckduckgo.app.statistics.api.OfflinePixelWorker,com.duckduckgo.statistics.offlinepixels.schedule } ]
D/WM-GreedyScheduler: Cancelling work ID 578bd24d-e577-4d20-8d54-adf8c3971720
D/WM-SystemJobScheduler: Scheduling work ID c531a795-999f-481f-8bfb-e1a1ef0d1e95Job ID 17
D/WM-SystemJobScheduler: Scheduling work ID 5d2697b4-69e9-4314-8a5b-aa774df01c80Job ID 6
D/WM-GreedyScheduler: Cancelling work ID 61da2fd1-534b-40a6-bfb6-600f71618fb0
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 69 ms
D/WM-Processor: Processor c531a795-999f-481f-8bfb-e1a1ef0d1e95 executed; reschedule = false
D/WM-SystemJobService: c531a795-999f-481f-8bfb-e1a1ef0d1e95 executed on JobScheduler
D/WM-Processor: Processor 5d2697b4-69e9-4314-8a5b-aa774df01c80 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5d2697b4-69e9-4314-8a5b-aa774df01c80, generation=0)
D/WM-SystemJobService: 5d2697b4-69e9-4314-8a5b-aa774df01c80 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID c531a795-999f-481f-8bfb-e1a1ef0d1e95
D/WM-GreedyScheduler: Cancelling work ID 5d2697b4-69e9-4314-8a5b-aa774df01c80
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 69 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 30 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 24 ms
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/WM-GreedyScheduler: Starting tracking for 03051784-19ea-442f-92a9-3fe667b09c13
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=03051784-19ea-442f-92a9-3fe667b09c13, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=03051784-19ea-442f-92a9-3fe667b09c13, generation=0)
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 49 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.global.job.AppConfigurationWorker
D/WM-Processor: Processor cancelling bd24cf19-091d-4a00-bd2a-0afba0da12c7
D/WM-Processor: WorkerWrapper could not be found for bd24cf19-091d-4a00-bd2a-0afba0da12c7
D/WM-GreedyScheduler: Cancelling work ID bd24cf19-091d-4a00-bd2a-0afba0da12c7
D/WM-SystemJobScheduler: Scheduling work ID 9844285a-7cbf-4c84-bce4-159f8c526d7eJob ID 20
D/WM-GreedyScheduler: Starting work for 9844285a-7cbf-4c84-bce4-159f8c526d7e
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9844285a-7cbf-4c84-bce4-159f8c526d7e, generation=0)
droid: widget com_duckduckgo_widget_SearchOnlyWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 76 ms
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9844285a-7cbf-4c84-bce4-159f8c526d7e, generation=0)
droid: widget com_duckduckgo_widget_SearchOnlyWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
D/WM-GreedyScheduler: Starting tracking for dbfd7175-9fb4-48af-811e-c39d9e0c85b4
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=45c442c1-a980-4df2-845e-0790166287e9, tags={ com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker,PRIVACY_CONFIG_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=9844285a-7cbf-4c84-bce4-159f8c526d7e, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController send initial capabilities
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=dbfd7175-9fb4-48af-811e-c39d9e0c85b4, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=dbfd7175-9fb4-48af-811e-c39d9e0c85b4, generation=0)
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 15 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker
D/WM-Processor: Processor 45c442c1-a980-4df2-845e-0790166287e9 executed; reschedule = false
D/WM-SystemJobService: 45c442c1-a980-4df2-845e-0790166287e9 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 45c442c1-a980-4df2-845e-0790166287e9
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 30 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.adblocking.impl.ScriptletDownloadWorker
D/WM-SystemJobScheduler: Scheduling work ID 45c442c1-a980-4df2-845e-0790166287e9Job ID 13
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 30 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 54 ms
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 15 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=03051784-19ea-442f-92a9-3fe667b09c13, tags={ com.duckduckgo.app.global.job.AppConfigurationWorker,AppConfigurationWorker } ]
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 31 ms
D/WM-Processor: Processor 03051784-19ea-442f-92a9-3fe667b09c13 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 03051784-19ea-442f-92a9-3fe667b09c13
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=03051784-19ea-442f-92a9-3fe667b09c13, generation=0)
D/WM-SystemJobService: 03051784-19ea-442f-92a9-3fe667b09c13 executed on JobScheduler
D/WM-StopWorkRunnable: StopWorkRunnable for 03051784-19ea-442f-92a9-3fe667b09c13; Processor.stopWork = false
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 65 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=dbfd7175-9fb4-48af-811e-c39d9e0c85b4, tags={ com.duckduckgo.adblocking.impl.ScriptletDownloadWorker } ]
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
D/WM-Processor: Processor dbfd7175-9fb4-48af-811e-c39d9e0c85b4 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=dbfd7175-9fb4-48af-811e-c39d9e0c85b4, generation=0)
D/WM-SystemJobService: dbfd7175-9fb4-48af-811e-c39d9e0c85b4 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID dbfd7175-9fb4-48af-811e-c39d9e0c85b4
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: widget com_duckduckgo_widget_SearchOnlyWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9844285a-7cbf-4c84-bce4-159f8c526d7e, tags={ com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker,REMOTE_MESSAGING_DOWNLOADER_WORKER_TAG } ]
droid: widget com_duckduckgo_widget_SearchOnlyWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
D/WM-Processor: Processor 9844285a-7cbf-4c84-bce4-159f8c526d7e executed; reschedule = false
D/WM-SystemJobService: 9844285a-7cbf-4c84-bce4-159f8c526d7e executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 9844285a-7cbf-4c84-bce4-159f8c526d7e
D/WM-SystemJobScheduler: Scheduling work ID 03051784-19ea-442f-92a9-3fe667b09c13Job ID 21
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 46 ms
D/ProfileInstaller: Installing profile for com.duckduckgo.mobile.android
```
