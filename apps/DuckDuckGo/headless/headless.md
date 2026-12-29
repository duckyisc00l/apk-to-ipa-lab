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
- idle layouts: 2 in 1 s (52 views measured)
- idle main thread: longest task 10 ms, 0 over 16 ms
- full relayout: 0.6 ms, 46 views measured
- one-view relayout: 0.42 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 0.7 ms over 6 taps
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
D/WM-Processor: Processor aea028da-5ffa-4aab-a96e-b2b11c62cd91 executed; reschedule = false
D/WM-SystemJobService: aea028da-5ffa-4aab-a96e-b2b11c62cd91 executed on JobScheduler
D/WM-Processor: Processor b431a043-e5ba-49e0-978d-9bd0a824fbb7 executed; reschedule = false
D/WM-SystemJobService: b431a043-e5ba-49e0-978d-9bd0a824fbb7 executed on JobScheduler
D/WM-Processor: Processor 030329aa-1351-4b53-979f-554e0f112d70 executed; reschedule = false
D/WM-SystemJobService: 030329aa-1351-4b53-979f-554e0f112d70 executed on JobScheduler
D/WM-Processor: Processor 9c5fc5d3-0648-48d4-a930-604f0700f108 executed; reschedule = false
D/WM-SystemJobService: 9c5fc5d3-0648-48d4-a930-604f0700f108 executed on JobScheduler
D/WM-Processor: Processor 5ddd61c9-c578-49c7-aa0c-4c73258b7bdb executed; reschedule = false
D/WM-SystemJobService: 5ddd61c9-c578-49c7-aa0c-4c73258b7bdb executed on JobScheduler
D/WM-Processor: Processor be45ced3-1a36-4b62-923a-7956c02ecbdb executed; reschedule = false
D/WM-SystemJobService: be45ced3-1a36-4b62-923a-7956c02ecbdb executed on JobScheduler
D/WM-Processor: Processor c84458e8-e575-44d8-b822-865ef9b3eff1 executed; reschedule = false
D/WM-SystemJobService: c84458e8-e575-44d8-b822-865ef9b3eff1 executed on JobScheduler
D/WM-Processor: Processor af80f417-eb7d-454d-ae73-8190ad12167c executed; reschedule = false
D/WM-SystemJobService: af80f417-eb7d-454d-ae73-8190ad12167c executed on JobScheduler
D/WM-Processor: Processor f4b59455-fb12-46a7-a379-68143c5cc0d3 executed; reschedule = false
D/WM-SystemJobService: f4b59455-fb12-46a7-a379-68143c5cc0d3 executed on JobScheduler
D/WM-Processor: Processor d439c265-5e21-49a5-af80-cbb8178c6838 executed; reschedule = false
D/WM-SystemJobService: d439c265-5e21-49a5-af80-cbb8178c6838 executed on JobScheduler
D/WM-Processor: Processor 7c5c4a96-ec26-47c5-87b6-47cec6cea22c executed; reschedule = false
D/WM-SystemJobService: 7c5c4a96-ec26-47c5-87b6-47cec6cea22c executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.statistics.api.OfflinePixelWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker
D/WM-GreedyScheduler: Cancelling work ID aea028da-5ffa-4aab-a96e-b2b11c62cd91
D/WM-SystemJobScheduler: Scheduling work ID af80f417-eb7d-454d-ae73-8190ad12167cJob ID 7
W/LOTTIE: Animation contains merge paths but they are disabled.
D/WM-SystemJobScheduler: Scheduling work ID f4b59455-fb12-46a7-a379-68143c5cc0d3Job ID 12
D/WM-SystemJobScheduler: Scheduling work ID d439c265-5e21-49a5-af80-cbb8178c6838Job ID 11
D/WM-SystemJobScheduler: Scheduling work ID 7c5c4a96-ec26-47c5-87b6-47cec6cea22cJob ID 10
D/WM-GreedyScheduler: Cancelling work ID b431a043-e5ba-49e0-978d-9bd0a824fbb7
D/WM-GreedyScheduler: Cancelling work ID 030329aa-1351-4b53-979f-554e0f112d70
D/WM-GreedyScheduler: Cancelling work ID 9c5fc5d3-0648-48d4-a930-604f0700f108
D/WM-GreedyScheduler: Cancelling work ID 5ddd61c9-c578-49c7-aa0c-4c73258b7bdb
D/WM-GreedyScheduler: Cancelling work ID be45ced3-1a36-4b62-923a-7956c02ecbdb
D/WM-GreedyScheduler: Cancelling work ID c84458e8-e575-44d8-b822-865ef9b3eff1
D/WM-GreedyScheduler: Cancelling work ID af80f417-eb7d-454d-ae73-8190ad12167c
D/WM-GreedyScheduler: Cancelling work ID f4b59455-fb12-46a7-a379-68143c5cc0d3
D/WM-GreedyScheduler: Cancelling work ID d439c265-5e21-49a5-af80-cbb8178c6838
D/WM-GreedyScheduler: Cancelling work ID 7c5c4a96-ec26-47c5-87b6-47cec6cea22c
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5f2a5f41-7fbc-40f4-89ba-2d623fbcf212, tags={ com.duckduckgo.app.privacy.cleanup.TrackersDbCleanerWorker,TrackersBlockedDbCleanerTag } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=75d0e5b1-9c72-468b-9fc4-ec6d9bafcecf, tags={ com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker,APP_TRACKER_LIST_UPDATE_WORKER_TAG } ]
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 204 ms
droid: 5 widget provider(s) drawing their iPhone widgets
D/WM-Processor: Processor 5f2a5f41-7fbc-40f4-89ba-2d623fbcf212 executed; reschedule = false
D/WM-SystemJobService: 5f2a5f41-7fbc-40f4-89ba-2d623fbcf212 executed on JobScheduler
D/WM-Processor: Processor 75d0e5b1-9c72-468b-9fc4-ec6d9bafcecf executed; reschedule = false
D/WM-SystemJobService: 75d0e5b1-9c72-468b-9fc4-ec6d9bafcecf executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 5f2a5f41-7fbc-40f4-89ba-2d623fbcf212Job ID 5
D/WM-SystemJobScheduler: Scheduling work ID 75d0e5b1-9c72-468b-9fc4-ec6d9bafcecfJob ID 9
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=783fa8a1-7b3c-4d1a-9dff-58ce94e4960d, tags={ com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker,FINGERPRINT_PROTECTION_SEED_WORKER_TAG } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=ed8d916a-6c2e-4fe7-8b67-32910012ac7e, tags={ com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker,FIRST_PARTY_COOKIES_EXPIRE_WORKER_TAG } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9aa76bf6-d54b-47d5-8185-2a1160c138ba, tags={ com.duckduckgo.app.statistics.api.OfflinePixelWorker,com.duckduckgo.statistics.offlinepixels.schedule } ]
D/WM-GreedyScheduler: Cancelling work ID 5f2a5f41-7fbc-40f4-89ba-2d623fbcf212
D/WM-SystemJobScheduler: Scheduling work ID 783fa8a1-7b3c-4d1a-9dff-58ce94e4960dJob ID 17
D/WM-SystemJobScheduler: Scheduling work ID ed8d916a-6c2e-4fe7-8b67-32910012ac7eJob ID 16
D/WM-SystemJobScheduler: Scheduling work ID 9aa76bf6-d54b-47d5-8185-2a1160c138baJob ID 6
D/WM-GreedyScheduler: Cancelling work ID 75d0e5b1-9c72-468b-9fc4-ec6d9bafcecf
D/WM-GreedyScheduler: Starting tracking for e3a8fb72-f46c-4b90-8210-5afa8c7b48e4
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController send initial capabilities
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=e3a8fb72-f46c-4b90-8210-5afa8c7b48e4, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=e3a8fb72-f46c-4b90-8210-5afa8c7b48e4, generation=0)
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 58 ms
D/WM-Processor: Processor 783fa8a1-7b3c-4d1a-9dff-58ce94e4960d executed; reschedule = false
D/WM-SystemJobService: 783fa8a1-7b3c-4d1a-9dff-58ce94e4960d executed on JobScheduler
D/WM-Processor: Processor ed8d916a-6c2e-4fe7-8b67-32910012ac7e executed; reschedule = false
D/WM-SystemJobService: ed8d916a-6c2e-4fe7-8b67-32910012ac7e executed on JobScheduler
D/WM-Processor: Processor 9aa76bf6-d54b-47d5-8185-2a1160c138ba executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=9aa76bf6-d54b-47d5-8185-2a1160c138ba, generation=0)
D/WM-SystemJobService: 9aa76bf6-d54b-47d5-8185-2a1160c138ba executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.global.job.AppConfigurationWorker
D/WM-GreedyScheduler: Cancelling work ID 783fa8a1-7b3c-4d1a-9dff-58ce94e4960d
D/WM-GreedyScheduler: Cancelling work ID ed8d916a-6c2e-4fe7-8b67-32910012ac7e
D/WM-GreedyScheduler: Cancelling work ID 9aa76bf6-d54b-47d5-8185-2a1160c138ba
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 83 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 31 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 36 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=e3a8fb72-f46c-4b90-8210-5afa8c7b48e4, tags={ com.duckduckgo.app.global.job.AppConfigurationWorker,AppConfigurationWorker } ]
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 55 ms
D/WM-Processor: Processor e3a8fb72-f46c-4b90-8210-5afa8c7b48e4 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID e3a8fb72-f46c-4b90-8210-5afa8c7b48e4
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=e3a8fb72-f46c-4b90-8210-5afa8c7b48e4, generation=0)
D/WM-SystemJobService: e3a8fb72-f46c-4b90-8210-5afa8c7b48e4 executed on JobScheduler
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-StopWorkRunnable: StopWorkRunnable for e3a8fb72-f46c-4b90-8210-5afa8c7b48e4; Processor.stopWork = false
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 33 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 13 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 54 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
D/WM-Processor: Processor cancelling 79af1016-9123-4b3d-99e0-b360c0901b66
D/WM-Processor: WorkerWrapper could not be found for 79af1016-9123-4b3d-99e0-b360c0901b66
D/WM-GreedyScheduler: Cancelling work ID 79af1016-9123-4b3d-99e0-b360c0901b66
D/WM-SystemJobScheduler: Scheduling work ID e3a8fb72-f46c-4b90-8210-5afa8c7b48e4Job ID 20
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 77 ms
D/WM-GreedyScheduler: Starting work for 23078b48-c8f2-462a-b340-e13c0fca4cd6
D/WM-GreedyScheduler: Starting tracking for 9488e249-c180-428f-aa69-c2470a720b03
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=23078b48-c8f2-462a-b340-e13c0fca4cd6, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=499ffa9d-28e7-4d05-9883-e3b14f3e71fa, tags={ com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker,PRIVACY_CONFIG_DOWNLOADER_WORKER_TAG } ]
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
D/WM-Processor: Processor 499ffa9d-28e7-4d05-9883-e3b14f3e71fa executed; reschedule = false
D/WM-SystemJobService: 499ffa9d-28e7-4d05-9883-e3b14f3e71fa executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 499ffa9d-28e7-4d05-9883-e3b14f3e71fa
D/WM-SystemJobScheduler: Scheduling work ID 9488e249-c180-428f-aa69-c2470a720b03Job ID 21
D/WM-GreedyScheduler: Starting tracking for 9488e249-c180-428f-aa69-c2470a720b03
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
droid: widget com_duckduckgo_widget_SearchOnlyWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 33 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=9488e249-c180-428f-aa69-c2470a720b03, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=9488e249-c180-428f-aa69-c2470a720b03, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=9488e249-c180-428f-aa69-c2470a720b03, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=9488e249-c180-428f-aa69-c2470a720b03, generation=0) is already enqueued for processing
droid: widget com_duckduckgo_widget_SearchOnlyWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
D/WM-WorkerWrapper: Starting work for com.duckduckgo.adblocking.impl.ScriptletDownloadWorker
droid: widget com_duckduckgo_widget_SearchOnlyWidget-small drawn 510x510 px, 1 place(s) to tap, in 13 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-small drawn 510x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 19 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 32 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-medium drawn 1092x510 px, 4 place(s) to tap, in 26 ms
droid: widget com_duckduckgo_duckchat_impl_widget_DuckAiWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 58 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=9488e249-c180-428f-aa69-c2470a720b03, tags={ com.duckduckgo.adblocking.impl.ScriptletDownloadWorker } ]
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 48 ms
D/WM-Processor: Processor 9488e249-c180-428f-aa69-c2470a720b03 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=9488e249-c180-428f-aa69-c2470a720b03, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 9488e249-c180-428f-aa69-c2470a720b03
D/WM-SystemJobService: 9488e249-c180-428f-aa69-c2470a720b03 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 499ffa9d-28e7-4d05-9883-e3b14f3e71faJob ID 13
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
droid: widget com_duckduckgo_widget_SearchWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 28 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-small drawn 510x510 px, 1 place(s) to tap, in 26 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-large drawn 1092x1146 px, 1 place(s) to tap, in 42 ms
droid: widget com_duckduckgo_widget_SearchWidget-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_duckduckgo_widget_SearchWidgetLight-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_duckduckgo_widget_SearchWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
droid: widget com_duckduckgo_widget_SearchAndFavoritesWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 47 ms
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=23078b48-c8f2-462a-b340-e13c0fca4cd6, tags={ com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker,REMOTE_MESSAGING_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor 23078b48-c8f2-462a-b340-e13c0fca4cd6 executed; reschedule = false
D/WM-SystemJobService: 23078b48-c8f2-462a-b340-e13c0fca4cd6 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 23078b48-c8f2-462a-b340-e13c0fca4cd6
D/ProfileInstaller: Installing profile for com.duckduckgo.mobile.android
```
