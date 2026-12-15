SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 48 views measured
- one-view relayout: 0.38 ms, 38 views measured

## Notes (system actions)

## Log (last 200 lines)
```
W/LOTTIE: Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [Void]
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
W/LOTTIE: Animation contains merge paths but they are disabled.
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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
D/Trackers: isLightModeEnabled for SYSTEM_DEFAULT true
D/WM-Processor: Processor da613661-2fd2-490b-9146-79d186dcf11e executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID da613661-2fd2-490b-9146-79d186dcf11e
D/WM-SystemJobService: da613661-2fd2-490b-9146-79d186dcf11e executed on JobScheduler
D/WM-Processor: Processor d188c807-413d-48a8-b258-68009affdfc5 executed; reschedule = false
D/WM-SystemJobService: d188c807-413d-48a8-b258-68009affdfc5 executed on JobScheduler
D/WM-Processor: Processor b07429a9-aa88-40a7-a0b2-69bd0f337f42 executed; reschedule = false
D/WM-SystemJobService: b07429a9-aa88-40a7-a0b2-69bd0f337f42 executed on JobScheduler
D/WM-Processor: Processor a55f17a6-5895-4425-890e-0f5a4734f4c4 executed; reschedule = false
D/WM-SystemJobService: a55f17a6-5895-4425-890e-0f5a4734f4c4 executed on JobScheduler
D/WM-Processor: Processor 0d9ec895-ab5b-4f12-b187-b117e98bc03f executed; reschedule = false
D/WM-SystemJobService: 0d9ec895-ab5b-4f12-b187-b117e98bc03f executed on JobScheduler
D/WM-Processor: Processor 4a58f274-6a6f-4fe8-a275-e7e2128fe713 executed; reschedule = false
D/WM-SystemJobService: 4a58f274-6a6f-4fe8-a275-e7e2128fe713 executed on JobScheduler
D/WM-Processor: Processor db9f3c9b-2ef0-4790-8045-1b9076f6e416 executed; reschedule = false
D/WM-SystemJobService: db9f3c9b-2ef0-4790-8045-1b9076f6e416 executed on JobScheduler
D/WM-Processor: Processor 87072564-d73e-4fd5-a5df-aff94d29a0da executed; reschedule = false
D/WM-SystemJobService: 87072564-d73e-4fd5-a5df-aff94d29a0da executed on JobScheduler
D/WM-Processor: Processor 73ecac42-c9ba-4960-97fc-ecce5fada5b3 executed; reschedule = false
D/WM-SystemJobService: 73ecac42-c9ba-4960-97fc-ecce5fada5b3 executed on JobScheduler
D/WM-Processor: Processor 1ae80105-15c9-484c-b5ab-ca3fcc9ccbe7 executed; reschedule = false
D/WM-SystemJobService: 1ae80105-15c9-484c-b5ab-ca3fcc9ccbe7 executed on JobScheduler
D/WM-Processor: Processor c623e330-2c98-4824-90a6-b1ec5fa681fc executed; reschedule = false
D/WM-SystemJobService: c623e330-2c98-4824-90a6-b1ec5fa681fc executed on JobScheduler
D/WM-Processor: Processor 312f5d5f-adb2-4348-affc-55ec676a75dd executed; reschedule = false
D/WM-SystemJobService: 312f5d5f-adb2-4348-affc-55ec676a75dd executed on JobScheduler
D/WM-Processor: Processor 225de95e-8ae7-4854-8a55-d18f74445eb0 executed; reschedule = false
D/WM-SystemJobService: 225de95e-8ae7-4854-8a55-d18f74445eb0 executed on JobScheduler
D/WM-Processor: Processor 23a7f76f-60d0-4f6f-8903-4d7c608a0ba5 executed; reschedule = false
D/WM-SystemJobService: 23a7f76f-60d0-4f6f-8903-4d7c608a0ba5 executed on JobScheduler
D/WM-Processor: Processor e24b1d7a-2190-4e3c-88ef-23036605689f executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e24b1d7a-2190-4e3c-88ef-23036605689f, generation=0)
D/WM-SystemJobService: e24b1d7a-2190-4e3c-88ef-23036605689f executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID da613661-2fd2-490b-9146-79d186dcf11eJob ID 8
D/WM-SystemJobScheduler: Scheduling work ID d188c807-413d-48a8-b258-68009affdfc5Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID b07429a9-aa88-40a7-a0b2-69bd0f337f42Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID a55f17a6-5895-4425-890e-0f5a4734f4c4Job ID 4
D/WM-SystemJobScheduler: Scheduling work ID 0d9ec895-ab5b-4f12-b187-b117e98bc03fJob ID 1
D/WM-SystemJobScheduler: Scheduling work ID 4a58f274-6a6f-4fe8-a275-e7e2128fe713Job ID 3
D/WM-SystemJobScheduler: Scheduling work ID db9f3c9b-2ef0-4790-8045-1b9076f6e416Job ID 7
D/WM-SystemJobScheduler: Scheduling work ID 87072564-d73e-4fd5-a5df-aff94d29a0daJob ID 12
D/WM-SystemJobScheduler: Scheduling work ID 73ecac42-c9ba-4960-97fc-ecce5fada5b3Job ID 15
D/WM-SystemJobScheduler: Scheduling work ID 1ae80105-15c9-484c-b5ab-ca3fcc9ccbe7Job ID 16
D/WM-SystemJobScheduler: Scheduling work ID c623e330-2c98-4824-90a6-b1ec5fa681fcJob ID 11
D/WM-SystemJobScheduler: Scheduling work ID 312f5d5f-adb2-4348-affc-55ec676a75ddJob ID 5
D/WM-SystemJobScheduler: Scheduling work ID 225de95e-8ae7-4854-8a55-d18f74445eb0Job ID 10
D/WM-SystemJobScheduler: Scheduling work ID 23a7f76f-60d0-4f6f-8903-4d7c608a0ba5Job ID 17
D/WM-SystemJobScheduler: Scheduling work ID e24b1d7a-2190-4e3c-88ef-23036605689fJob ID 6
D/WM-StopWorkRunnable: StopWorkRunnable for da613661-2fd2-490b-9146-79d186dcf11e; Processor.stopWork = false
D/WM-GreedyScheduler: Cancelling work ID d188c807-413d-48a8-b258-68009affdfc5
D/WM-GreedyScheduler: Cancelling work ID b07429a9-aa88-40a7-a0b2-69bd0f337f42
D/WM-GreedyScheduler: Cancelling work ID a55f17a6-5895-4425-890e-0f5a4734f4c4
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=420cf34a-8245-441b-b700-5577c06cfc70, tags={ com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker,APP_TRACKER_LIST_UPDATE_WORKER_TAG } ]
D/WM-GreedyScheduler: Cancelling work ID 0d9ec895-ab5b-4f12-b187-b117e98bc03f
D/WM-SystemJobScheduler: Scheduling work ID 420cf34a-8245-441b-b700-5577c06cfc70Job ID 9
D/WM-GreedyScheduler: Cancelling work ID 4a58f274-6a6f-4fe8-a275-e7e2128fe713
D/WM-GreedyScheduler: Cancelling work ID db9f3c9b-2ef0-4790-8045-1b9076f6e416
D/WM-GreedyScheduler: Cancelling work ID 87072564-d73e-4fd5-a5df-aff94d29a0da
D/WM-Processor: Processor 420cf34a-8245-441b-b700-5577c06cfc70 executed; reschedule = false
D/WM-SystemJobService: 420cf34a-8245-441b-b700-5577c06cfc70 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 73ecac42-c9ba-4960-97fc-ecce5fada5b3
D/WM-GreedyScheduler: Cancelling work ID 1ae80105-15c9-484c-b5ab-ca3fcc9ccbe7
D/WM-GreedyScheduler: Cancelling work ID c623e330-2c98-4824-90a6-b1ec5fa681fc
D/WM-GreedyScheduler: Cancelling work ID 312f5d5f-adb2-4348-affc-55ec676a75dd
D/WM-GreedyScheduler: Cancelling work ID 225de95e-8ae7-4854-8a55-d18f74445eb0
D/WM-GreedyScheduler: Cancelling work ID 23a7f76f-60d0-4f6f-8903-4d7c608a0ba5
D/WM-GreedyScheduler: Cancelling work ID e24b1d7a-2190-4e3c-88ef-23036605689f
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-GreedyScheduler: Cancelling work ID 420cf34a-8245-441b-b700-5577c06cfc70
D/WM-GreedyScheduler: Starting tracking for 0af702cf-5db8-44dc-b6ad-47a0f4cf0569
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0af702cf-5db8-44dc-b6ad-47a0f4cf0569, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0af702cf-5db8-44dc-b6ad-47a0f4cf0569, generation=0)
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.global.job.AppConfigurationWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0af702cf-5db8-44dc-b6ad-47a0f4cf0569, tags={ com.duckduckgo.app.global.job.AppConfigurationWorker,AppConfigurationWorker } ]
D/WM-Processor: Processor 0af702cf-5db8-44dc-b6ad-47a0f4cf0569 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0af702cf-5db8-44dc-b6ad-47a0f4cf0569, generation=0)
D/WM-SystemJobService: 0af702cf-5db8-44dc-b6ad-47a0f4cf0569 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 0af702cf-5db8-44dc-b6ad-47a0f4cf0569
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-Processor: Processor cancelling 1695429b-1c34-4180-bc8c-49646eb91d47
D/WM-Processor: WorkerWrapper could not be found for 1695429b-1c34-4180-bc8c-49646eb91d47
D/WM-GreedyScheduler: Cancelling work ID 1695429b-1c34-4180-bc8c-49646eb91d47
D/WM-SystemJobScheduler: Scheduling work ID 0af702cf-5db8-44dc-b6ad-47a0f4cf0569Job ID 20
D/WM-GreedyScheduler: Starting work for cb88599c-fa07-4979-8a21-e5b3a7a5aade
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=1a129cc9-5613-4837-ba6e-7a34eb005ec0, tags={ com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker,PRIVACY_CONFIG_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor 1a129cc9-5613-4837-ba6e-7a34eb005ec0 executed; reschedule = false
D/WM-SystemJobService: 1a129cc9-5613-4837-ba6e-7a34eb005ec0 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID cb88599c-fa07-4979-8a21-e5b3a7a5aadeJob ID 21
D/WM-GreedyScheduler: Starting tracking for 0bcc11c8-a518-4810-84cc-8f3c7e1e22b5
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=cb88599c-fa07-4979-8a21-e5b3a7a5aade, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 1a129cc9-5613-4837-ba6e-7a34eb005ec0
D/WM-GreedyScheduler: Starting tracking for 0bcc11c8-a518-4810-84cc-8f3c7e1e22b5
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=cb88599c-fa07-4979-8a21-e5b3a7a5aade, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=cb88599c-fa07-4979-8a21-e5b3a7a5aade, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkerWrapper: Starting work for com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0bcc11c8-a518-4810-84cc-8f3c7e1e22b5, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0bcc11c8-a518-4810-84cc-8f3c7e1e22b5, generation=0)
D/WM-WorkerWrapper: Starting work for com.duckduckgo.adblocking.impl.ScriptletDownloadWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=0bcc11c8-a518-4810-84cc-8f3c7e1e22b5, tags={ com.duckduckgo.adblocking.impl.ScriptletDownloadWorker } ]
D/WM-Processor: Processor 0bcc11c8-a518-4810-84cc-8f3c7e1e22b5 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=0bcc11c8-a518-4810-84cc-8f3c7e1e22b5, generation=0)
D/WM-SystemJobService: 0bcc11c8-a518-4810-84cc-8f3c7e1e22b5 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 0bcc11c8-a518-4810-84cc-8f3c7e1e22b5
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cb88599c-fa07-4979-8a21-e5b3a7a5aade, tags={ com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker,REMOTE_MESSAGING_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor cb88599c-fa07-4979-8a21-e5b3a7a5aade executed; reschedule = false
D/WM-SystemJobService: cb88599c-fa07-4979-8a21-e5b3a7a5aade executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID cb88599c-fa07-4979-8a21-e5b3a7a5aade
D/WM-SystemJobScheduler: Scheduling work ID 1a129cc9-5613-4837-ba6e-7a34eb005ec0Job ID 13
D/ProfileInstaller: Installing profile for com.duckduckgo.mobile.android
```
