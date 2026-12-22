SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-9: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> the screen changed
- tap 'Hi there.' -> the screen changed
- tap 'Ready for a faster browser tha' -> nothing changed
- tap 'you in control?' -> nothing changed
- tap 'AI is always optional, and pri' -> nothing changed
- tap 'protection is always on.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 47 views measured
- one-view relayout: 0.62 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.9 ms over 6 taps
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
D/WM-Processor: Processor adf1188e-bef1-40c8-952f-62c91f0b5bc1 executed; reschedule = false
D/WM-SystemJobService: adf1188e-bef1-40c8-952f-62c91f0b5bc1 executed on JobScheduler
D/WM-Processor: Processor 55f0b751-f9a4-4908-b74f-57fa1fd6b3df executed; reschedule = false
D/WM-SystemJobService: 55f0b751-f9a4-4908-b74f-57fa1fd6b3df executed on JobScheduler
D/WM-Processor: Processor f7bdb67d-4cb9-45ed-b3bb-e306ac3ce83d executed; reschedule = false
D/WM-SystemJobService: f7bdb67d-4cb9-45ed-b3bb-e306ac3ce83d executed on JobScheduler
D/WM-Processor: Processor 45a4e08a-74a4-4283-8668-56f1b8a0640c executed; reschedule = false
D/WM-SystemJobService: 45a4e08a-74a4-4283-8668-56f1b8a0640c executed on JobScheduler
D/WM-Processor: Processor 00c39c06-223a-4244-9eed-b5a807410f10 executed; reschedule = false
D/WM-SystemJobService: 00c39c06-223a-4244-9eed-b5a807410f10 executed on JobScheduler
D/WM-Processor: Processor 14c2b4c3-b716-4c21-854e-8fd987d2d654 executed; reschedule = false
D/WM-SystemJobService: 14c2b4c3-b716-4c21-854e-8fd987d2d654 executed on JobScheduler
D/WM-Processor: Processor cfbfa188-8787-4a1f-a3c2-87e79279110c executed; reschedule = false
D/WM-SystemJobService: cfbfa188-8787-4a1f-a3c2-87e79279110c executed on JobScheduler
D/WM-Processor: Processor cab29b79-f30a-420b-b3bc-59829b485281 executed; reschedule = false
D/WM-SystemJobService: cab29b79-f30a-420b-b3bc-59829b485281 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.statistics.api.OfflinePixelWorker
D/WM-Processor: Processor 4a739f6a-c4ca-4520-a0aa-13790a0d660f executed; reschedule = false
D/WM-SystemJobService: 4a739f6a-c4ca-4520-a0aa-13790a0d660f executed on JobScheduler
D/WM-Processor: Processor da5df2e0-8397-4e68-b7bc-233664756090 executed; reschedule = false
D/WM-SystemJobService: da5df2e0-8397-4e68-b7bc-233664756090 executed on JobScheduler
D/WM-Processor: Processor d3b52f68-0fc8-4f81-8a2f-8c5331a94132 executed; reschedule = false
D/WM-SystemJobService: d3b52f68-0fc8-4f81-8a2f-8c5331a94132 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID adf1188e-bef1-40c8-952f-62c91f0b5bc1
W/LOTTIE: Animation contains merge paths but they are disabled.
D/WM-GreedyScheduler: Cancelling work ID 55f0b751-f9a4-4908-b74f-57fa1fd6b3df
D/WM-GreedyScheduler: Cancelling work ID f7bdb67d-4cb9-45ed-b3bb-e306ac3ce83d
D/WM-GreedyScheduler: Cancelling work ID 45a4e08a-74a4-4283-8668-56f1b8a0640c
D/WM-GreedyScheduler: Cancelling work ID 00c39c06-223a-4244-9eed-b5a807410f10
D/WM-GreedyScheduler: Cancelling work ID 14c2b4c3-b716-4c21-854e-8fd987d2d654
D/WM-GreedyScheduler: Cancelling work ID cfbfa188-8787-4a1f-a3c2-87e79279110c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=25e772d2-52b1-4e36-ac3b-ed9aba512052, tags={ com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker,APP_TRACKER_LIST_UPDATE_WORKER_TAG } ]
D/WM-Processor: Processor 25e772d2-52b1-4e36-ac3b-ed9aba512052 executed; reschedule = false
D/WM-SystemJobService: 25e772d2-52b1-4e36-ac3b-ed9aba512052 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID cab29b79-f30a-420b-b3bc-59829b485281
D/WM-SystemJobScheduler: Scheduling work ID 25e772d2-52b1-4e36-ac3b-ed9aba512052Job ID 9
D/WM-GreedyScheduler: Cancelling work ID 4a739f6a-c4ca-4520-a0aa-13790a0d660f
D/WM-GreedyScheduler: Cancelling work ID da5df2e0-8397-4e68-b7bc-233664756090
D/WM-GreedyScheduler: Cancelling work ID d3b52f68-0fc8-4f81-8a2f-8c5331a94132
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=335ab797-a771-454a-aea9-e7413e4228e1, tags={ com.duckduckgo.app.statistics.api.OfflinePixelWorker,com.duckduckgo.statistics.offlinepixels.schedule } ]
D/WM-GreedyScheduler: Cancelling work ID 25e772d2-52b1-4e36-ac3b-ed9aba512052
D/WM-Processor: Processor 335ab797-a771-454a-aea9-e7413e4228e1 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=335ab797-a771-454a-aea9-e7413e4228e1, generation=0)
D/WM-SystemJobService: 335ab797-a771-454a-aea9-e7413e4228e1 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 335ab797-a771-454a-aea9-e7413e4228e1Job ID 6
D/WM-GreedyScheduler: Cancelling work ID 335ab797-a771-454a-aea9-e7413e4228e1
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Starting tracking for 3e7376d7-58df-4190-bb56-720722683f0d
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 254 ms
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f7ad7e6c-29c9-4f13-aad4-2759507dc623, tags={ com.duckduckgo.app.privacy.cleanup.TrackersDbCleanerWorker,TrackersBlockedDbCleanerTag } ]
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=3e7376d7-58df-4190-bb56-720722683f0d, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=3e7376d7-58df-4190-bb56-720722683f0d, generation=0)
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 22 ms
D/WM-Processor: Processor f7ad7e6c-29c9-4f13-aad4-2759507dc623 executed; reschedule = false
D/WM-SystemJobService: f7ad7e6c-29c9-4f13-aad4-2759507dc623 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.global.job.AppConfigurationWorker
D/WM-GreedyScheduler: Cancelling work ID f7ad7e6c-29c9-4f13-aad4-2759507dc623
D/WM-SystemJobScheduler: Scheduling work ID f7ad7e6c-29c9-4f13-aad4-2759507dc623Job ID 5
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 42 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 30 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 42 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3e7376d7-58df-4190-bb56-720722683f0d, tags={ com.duckduckgo.app.global.job.AppConfigurationWorker,AppConfigurationWorker } ]
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 66 ms
D/WM-Processor: Processor 3e7376d7-58df-4190-bb56-720722683f0d executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=3e7376d7-58df-4190-bb56-720722683f0d, generation=0)
D/WM-SystemJobService: 3e7376d7-58df-4190-bb56-720722683f0d executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 3e7376d7-58df-4190-bb56-720722683f0d
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-Processor: Processor cancelling 49bf1ce3-d7b6-4685-abc3-bd8620c17ec1
D/WM-Processor: WorkerWrapper could not be found for 49bf1ce3-d7b6-4685-abc3-bd8620c17ec1
D/WM-GreedyScheduler: Cancelling work ID 49bf1ce3-d7b6-4685-abc3-bd8620c17ec1
D/WM-SystemJobScheduler: Scheduling work ID 3e7376d7-58df-4190-bb56-720722683f0dJob ID 20
D/WM-GreedyScheduler: Starting work for e05b033e-646a-4f78-9ccb-91ec90d1f7e0
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e8af5fc2-d11f-4907-8419-3ccd78784918, tags={ com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker,PRIVACY_CONFIG_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e05b033e-646a-4f78-9ccb-91ec90d1f7e0, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID e05b033e-646a-4f78-9ccb-91ec90d1f7e0Job ID 21
D/WM-Processor: Processor e8af5fc2-d11f-4907-8419-3ccd78784918 executed; reschedule = false
D/WM-SystemJobService: e8af5fc2-d11f-4907-8419-3ccd78784918 executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=e05b033e-646a-4f78-9ccb-91ec90d1f7e0, generation=0)
D/WM-GreedyScheduler: Starting tracking for 57f9a0c4-5f76-4ca5-8c53-3a1aad629341
D/WM-GreedyScheduler: Cancelling work ID e8af5fc2-d11f-4907-8419-3ccd78784918
D/WM-GreedyScheduler: Starting tracking for 57f9a0c4-5f76-4ca5-8c53-3a1aad629341
D/WM-Processor: Work WorkGenerationalId(workSpecId=e05b033e-646a-4f78-9ccb-91ec90d1f7e0, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkerWrapper: Starting work for com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=57f9a0c4-5f76-4ca5-8c53-3a1aad629341, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=57f9a0c4-5f76-4ca5-8c53-3a1aad629341, generation=0)
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 21 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.adblocking.impl.ScriptletDownloadWorker
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 41 ms
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 58 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=57f9a0c4-5f76-4ca5-8c53-3a1aad629341, tags={ com.duckduckgo.adblocking.impl.ScriptletDownloadWorker } ]
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 19 ms
D/WM-Processor: Processor 57f9a0c4-5f76-4ca5-8c53-3a1aad629341 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=57f9a0c4-5f76-4ca5-8c53-3a1aad629341, generation=0)
D/WM-SystemJobService: 57f9a0c4-5f76-4ca5-8c53-3a1aad629341 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 57f9a0c4-5f76-4ca5-8c53-3a1aad629341
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 31 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e05b033e-646a-4f78-9ccb-91ec90d1f7e0, tags={ com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker,REMOTE_MESSAGING_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor e05b033e-646a-4f78-9ccb-91ec90d1f7e0 executed; reschedule = false
D/WM-SystemJobService: e05b033e-646a-4f78-9ccb-91ec90d1f7e0 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID e05b033e-646a-4f78-9ccb-91ec90d1f7e0
D/WM-SystemJobScheduler: Scheduling work ID e8af5fc2-d11f-4907-8419-3ccd78784918Job ID 13
droid: widget com_duckduckgo_widget_SearchOnlyWidget-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 55 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 28 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 16 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 46 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 35 ms
droid: 5 widget provider(s) drawing their iPhone widgets
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 44 ms
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 31 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 8 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-small drawn 510x510 px, 1 place(s) to tap, in 9 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_duckduckgo_widget_SearchOnlyWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 31 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 11 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 10 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 18 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 32 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 22 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 32 ms
D/ProfileInstaller: Installing profile for com.duckduckgo.mobile.android
```
