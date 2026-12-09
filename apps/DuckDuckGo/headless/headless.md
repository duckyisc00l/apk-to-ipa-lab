SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.os.FileObserver.<init>
- android.os.FileObserver.startWatching()
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.webkit.WebView.getCurrentWebViewPackage()
- android.webkit.WebView.getWebViewClassLoader()
- android.system.Os.fsync()
- system service android.hardware.biometrics.BiometricManager
- android.os.Process.getStartRequestedUptimeMillis()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 1 ms, 0 over 16 ms
- full relayout: 0.7 ms, 16 views measured
- one-view relayout: 0.61 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
D/WM-WorkerWrapper: Starting work for com.duckduckgo.history.impl.scheduleddeletion.RealHistoryDeletionWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=c8f6cdf9-a0f7-4cac-95bb-7f40b151aec4, tags={ com.duckduckgo.adclick.impl.pixels.AdClickDailyReportingWorker,DAILY_REPORTING_AD_CLICK_WORKER_TAG } ]
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0)
D/WM-Processor: Processor c8f6cdf9-a0f7-4cac-95bb-7f40b151aec4 executed; reschedule = false
D/WM-SystemJobService: c8f6cdf9-a0f7-4cac-95bb-7f40b151aec4 executed on JobScheduler
D/WM-WorkerWrapper: Starting work for com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.mobile.android.vpn.heartbeat.VpnServiceHeartbeatMonitorWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.mobile.android.vpn.pixels.DeviceShieldStatusReportingWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.networkprotection.impl.pixels.NetworkProtectionStatusReportingWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.statistics.api.OfflinePixelWorker
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-WorkerWrapper: Starting work for com.duckduckgo.sync.impl.pixels.SyncDailyReportingWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=8872f711-eee7-4c69-8333-52653a052e70, tags={ com.duckduckgo.adclick.impl.DataRemovalAdClickWorker,DATA_REMOVAL_AD_CLICK_WORKER_TAG } ]
D/WM-Processor: Work WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0) is already enqueued for processing
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=51a77fb8-5137-47ee-9203-95c85e730e69, tags={ com.duckduckgo.app.browser.defaultbrowsing.DefaultBrowserChangedSurveyWorker,DEFAULT_BROWSER_CHANGED_SURVEY_WORKER_TAG } ]
D/WM-Processor: Processor 8872f711-eee7-4c69-8333-52653a052e70 executed; reschedule = false
D/WM-SystemJobService: 8872f711-eee7-4c69-8333-52653a052e70 executed on JobScheduler
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f2e826e9-af4b-401f-ac39-aff64e95967f, tags={ com.duckduckgo.app.browser.httperrors.HttpErrorDailyReportingWorker,DAILY_REPORTING_HTTP_ERROR_WORKER_TAG } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=16eecbf7-3658-43a8-ab24-8e6c3005b896, tags={ com.duckduckgo.app.pixels.RealEnqueuedPixelWorker,com.duckduckgo.pixels.enqueued.worker } ]
D/WM-Processor: Processor 51a77fb8-5137-47ee-9203-95c85e730e69 executed; reschedule = false
D/WM-SystemJobService: 51a77fb8-5137-47ee-9203-95c85e730e69 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=446148a6-8594-4be4-bd67-94577005e4af, tags={ com.duckduckgo.app.privacy.cleanup.TrackersDbCleanerWorker,TrackersBlockedDbCleanerTag } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=2d60a2a7-80af-4253-87cc-c37d81c51ba2, tags={ com.duckduckgo.brokensite.impl.CleanupBrokenSiteLastSentReportWorker,CLEANUP_BROKEN_SITE_REPORT_WORKER_TAG } ]
D/WM-Processor: Processor f2e826e9-af4b-401f-ac39-aff64e95967f executed; reschedule = false
D/WM-SystemJobService: f2e826e9-af4b-401f-ac39-aff64e95967f executed on JobScheduler
D/WM-Processor: Processor 16eecbf7-3658-43a8-ab24-8e6c3005b896 executed; reschedule = false
D/WM-SystemJobService: 16eecbf7-3658-43a8-ab24-8e6c3005b896 executed on JobScheduler
D/WM-Processor: Processor 446148a6-8594-4be4-bd67-94577005e4af executed; reschedule = false
D/WM-SystemJobService: 446148a6-8594-4be4-bd67-94577005e4af executed on JobScheduler
D/WM-Processor: Processor 2d60a2a7-80af-4253-87cc-c37d81c51ba2 executed; reschedule = false
D/WM-SystemJobService: 2d60a2a7-80af-4253-87cc-c37d81c51ba2 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=7374b4b9-7204-4370-ac1c-2c3a9c6c62d4, tags={ com.duckduckgo.history.impl.scheduleddeletion.RealHistoryDeletionWorker,com.duckduckgo.history.delete.worker } ]
D/WM-WorkerWrapper: Starting work for com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker
D/WM-WorkerWrapper: Starting work for com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker
D/WM-GreedyScheduler: Cancelling work ID c8f6cdf9-a0f7-4cac-95bb-7f40b151aec4
D/WM-SystemJobScheduler: Scheduling work ID c8f6cdf9-a0f7-4cac-95bb-7f40b151aec4Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 8872f711-eee7-4c69-8333-52653a052e70Job ID 0
D/WM-SystemJobScheduler: Scheduling work ID 51a77fb8-5137-47ee-9203-95c85e730e69Job ID 2
D/WM-SystemJobScheduler: Scheduling work ID f2e826e9-af4b-401f-ac39-aff64e95967fJob ID 3
D/WM-SystemJobScheduler: Scheduling work ID 16eecbf7-3658-43a8-ab24-8e6c3005b896Job ID 4
D/WM-SystemJobScheduler: Scheduling work ID 446148a6-8594-4be4-bd67-94577005e4afJob ID 5
D/WM-SystemJobScheduler: Scheduling work ID 2d60a2a7-80af-4253-87cc-c37d81c51ba2Job ID 7
D/WM-SystemJobScheduler: Scheduling work ID 7374b4b9-7204-4370-ac1c-2c3a9c6c62d4Job ID 8
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6242ae3d-9642-48f8-9561-73c88e85172e, tags={ com.duckduckgo.mobile.android.vpn.heartbeat.VpnServiceHeartbeatMonitorWorker,VpnServiceHeartbeatMonitorWorker } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=cd9e219c-3825-4e60-8778-cdf398c68bf2, tags={ com.duckduckgo.mobile.android.vpn.pixels.DeviceShieldStatusReportingWorker,WORKER_STATUS_REPORTING_TAG } ]
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5143bd72-2f21-48a2-bb2d-b42f9ff95d08, tags={ com.duckduckgo.networkprotection.impl.pixels.NetworkProtectionStatusReportingWorker,WORKER_STATUS_REPORTING_TAG_V2 } ]
D/WM-Processor: Processor 7374b4b9-7204-4370-ac1c-2c3a9c6c62d4 executed; reschedule = false
D/WM-SystemJobService: 7374b4b9-7204-4370-ac1c-2c3a9c6c62d4 executed on JobScheduler
D/WM-Processor: Processor 6242ae3d-9642-48f8-9561-73c88e85172e executed; reschedule = false
D/WM-SystemJobService: 6242ae3d-9642-48f8-9561-73c88e85172e executed on JobScheduler
D/WM-Processor: Processor cd9e219c-3825-4e60-8778-cdf398c68bf2 executed; reschedule = false
D/WM-SystemJobService: cd9e219c-3825-4e60-8778-cdf398c68bf2 executed on JobScheduler
D/WM-Processor: Processor 5143bd72-2f21-48a2-bb2d-b42f9ff95d08 executed; reschedule = false
D/WM-SystemJobService: 5143bd72-2f21-48a2-bb2d-b42f9ff95d08 executed on JobScheduler
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=3302e167-4e90-4c16-b468-c1417267fdaf, tags={ com.duckduckgo.sync.impl.pixels.SyncDailyReportingWorker,DAILY_REPORTING_SYNC_WORKER_TAG } ]
D/WM-GreedyScheduler: Cancelling work ID 8872f711-eee7-4c69-8333-52653a052e70
D/WM-SystemJobScheduler: Scheduling work ID 6242ae3d-9642-48f8-9561-73c88e85172eJob ID 10
D/WM-SystemJobScheduler: Scheduling work ID cd9e219c-3825-4e60-8778-cdf398c68bf2Job ID 11
D/WM-SystemJobScheduler: Scheduling work ID 5143bd72-2f21-48a2-bb2d-b42f9ff95d08Job ID 12
D/WM-SystemJobScheduler: Scheduling work ID 3302e167-4e90-4c16-b468-c1417267fdafJob ID 15
D/WM-Processor: Processor 3302e167-4e90-4c16-b468-c1417267fdaf executed; reschedule = false
D/WM-SystemJobService: 3302e167-4e90-4c16-b468-c1417267fdaf executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 51a77fb8-5137-47ee-9203-95c85e730e69
D/WM-GreedyScheduler: Cancelling work ID f2e826e9-af4b-401f-ac39-aff64e95967f
D/WM-GreedyScheduler: Cancelling work ID 16eecbf7-3658-43a8-ab24-8e6c3005b896
D/WM-GreedyScheduler: Cancelling work ID 446148a6-8594-4be4-bd67-94577005e4af
D/WM-GreedyScheduler: Cancelling work ID 2d60a2a7-80af-4253-87cc-c37d81c51ba2
D/WM-Processor: Processor cancelling 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-Processor: WorkerWrapper interrupted for 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-GreedyScheduler: Cancelling work ID 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-SystemJobScheduler: Scheduling work ID 59958f91-025d-4aeb-b842-0691917ec3c9Job ID 20
D/WM-GreedyScheduler: Starting work for 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-Processor: Processor cancelling 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-Processor: WorkerWrapper interrupted for 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-GreedyScheduler: Cancelling work ID 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-SystemJobService: Job is already being executed by SystemJobService: WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 7b88536f-e9b7-4294-993d-4ae488dd123aJob ID 21
D/WM-GreedyScheduler: Starting work for 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-GreedyScheduler: Cancelling work ID 7374b4b9-7204-4370-ac1c-2c3a9c6c62d4
I/WM-WorkerWrapper: Work [ id=59958f91-025d-4aeb-b842-0691917ec3c9, tags={ com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker,FINGERPRINT_PROTECTION_SEED_WORKER_TAG } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.WorkerWrapper.interrupt(Unknown Source)
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.Processor.stopAndCancelWork(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.cancel(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.$r8$lambda$7CMxqlNCknD_Q1NSUJ5_L0sWGBQ(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable$$ExternalSyntheticLambda4.run(Unknown Source)
	at androidx.room.RoomDatabase.$r8$lambda$bNnW08bMruDX4DuvntvGeRm0ICM(Unknown Source)
	at androidx.room.RoomDatabase$$ExternalSyntheticLambda2.invoke(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.forNameInline(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueueWorkWithPrerequisites(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueueContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.processContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.addToDatabase(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueue(Unknown Source)
	at androidx.work.impl.WorkContinuationImpl.$r8$lambda$DjqAsqOCg9_k11Nb5y7XPUJB0yc(Unknown Source)
	at androidx.work.impl.WorkContinuationImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.work.OperationKt.$r8$lambda$XKAkIiEN7OgIvwuLUZRQpJhjmyE(Unknown Source)
	at androidx.work.OperationKt$$ExternalSyntheticLambda1.run(Unknown Source)
	at androidx.work.impl.utils.SerialExecutorImpl$Task.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for 59958f91-025d-4aeb-b842-0691917ec3c9 is ENQUEUED; not doing any work and rescheduling for later execution
I/WM-WorkerWrapper: Work [ id=7b88536f-e9b7-4294-993d-4ae488dd123a, tags={ com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker,FIRST_PARTY_COOKIES_EXPIRE_WORKER_TAG } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.WorkerWrapper.interrupt(Unknown Source)
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.Processor.stopAndCancelWork(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.cancel(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.$r8$lambda$7CMxqlNCknD_Q1NSUJ5_L0sWGBQ(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable$$ExternalSyntheticLambda4.run(Unknown Source)
	at androidx.room.RoomDatabase.$r8$lambda$bNnW08bMruDX4DuvntvGeRm0ICM(Unknown Source)
	at androidx.room.RoomDatabase$$ExternalSyntheticLambda2.invoke(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.room.RoomDatabase.runInTransaction(Unknown Source)
	at androidx.work.impl.utils.CancelWorkRunnable.forNameInline(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueueWorkWithPrerequisites(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueueContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.processContinuation(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.addToDatabase(Unknown Source)
	at androidx.work.impl.utils.EnqueueRunnable.enqueue(Unknown Source)
	at androidx.work.impl.WorkContinuationImpl.$r8$lambda$DjqAsqOCg9_k11Nb5y7XPUJB0yc(Unknown Source)
	at androidx.work.impl.WorkContinuationImpl$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at androidx.work.OperationKt.$r8$lambda$XKAkIiEN7OgIvwuLUZRQpJhjmyE(Unknown Source)
	at androidx.work.OperationKt$$ExternalSyntheticLambda1.run(Unknown Source)
	at androidx.work.impl.utils.SerialExecutorImpl$Task.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for 7b88536f-e9b7-4294-993d-4ae488dd123a is ENQUEUED; not doing any work and rescheduling for later execution
D/WM-SystemJobService: Job is already being executed by SystemJobService: WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0)
D/WM-Processor: Processor 59958f91-025d-4aeb-b842-0691917ec3c9 executed; reschedule = true
D/WM-SystemJobService: 59958f91-025d-4aeb-b842-0691917ec3c9 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 6242ae3d-9642-48f8-9561-73c88e85172e
D/WM-SystemJobScheduler: Scheduling work ID 59958f91-025d-4aeb-b842-0691917ec3c9Job ID 20
D/WM-SystemJobScheduler: Scheduling work ID 7b88536f-e9b7-4294-993d-4ae488dd123aJob ID 21
D/WM-GreedyScheduler: Starting work for 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-GreedyScheduler: Cancelling work ID cd9e219c-3825-4e60-8778-cdf398c68bf2
D/WM-Processor: Processor 7b88536f-e9b7-4294-993d-4ae488dd123a executed; reschedule = true
D/WM-SystemJobService: 7b88536f-e9b7-4294-993d-4ae488dd123a executed on JobScheduler
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 5143bd72-2f21-48a2-bb2d-b42f9ff95d08
D/WM-GreedyScheduler: Starting work for 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-GreedyScheduler: Cancelling work ID 3302e167-4e90-4c16-b468-c1417267fdaf
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 59958f91-025d-4aeb-b842-0691917ec3c9; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0)
D/WM-StopWorkRunnable: StopWorkRunnable for 7b88536f-e9b7-4294-993d-4ae488dd123a; Processor.stopWork = false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0)
D/WM-GreedyScheduler: Cancelling work ID 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-GreedyScheduler: Starting work for 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-Processor: Work WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0) is already enqueued for processing
D/WM-GreedyScheduler: Cancelling work ID 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-GreedyScheduler: Starting work for 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-Processor: Work WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0) is already enqueued for processing
D/WM-Processor: Work WorkGenerationalId(workSpecId=6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0, generation=0) is already enqueued for processing
D/WM-WorkerWrapper: Starting work for com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker
D/WM-Processor: WorkerWrapper interrupted for 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-StopWorkRunnable: StopWorkRunnable for 59958f91-025d-4aeb-b842-0691917ec3c9; Processor.stopWork = true
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=59958f91-025d-4aeb-b842-0691917ec3c9, generation=0)
D/WM-Processor: WorkerWrapper interrupted for 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-StopWorkRunnable: StopWorkRunnable for 7b88536f-e9b7-4294-993d-4ae488dd123a; Processor.stopWork = true
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7b88536f-e9b7-4294-993d-4ae488dd123a, generation=0)
D/WM-WorkerWrapper: com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker is not in ENQUEUED state. Nothing more to do
D/WM-WorkerWrapper: Status for 59958f91-025d-4aeb-b842-0691917ec3c9 is RUNNING; not doing any work and rescheduling for later execution
D/WM-WorkerWrapper: com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker is not in ENQUEUED state. Nothing more to do
D/WM-WorkerWrapper: Status for 7b88536f-e9b7-4294-993d-4ae488dd123a is RUNNING; not doing any work and rescheduling for later execution
D/WM-Processor: Processor 59958f91-025d-4aeb-b842-0691917ec3c9 executed; reschedule = true
I/WM-WorkerWrapper: Work [ id=59958f91-025d-4aeb-b842-0691917ec3c9, tags={ com.duckduckgo.fingerprintprotection.impl.FingerprintProtectionSeedWorker,FINGERPRINT_PROTECTION_SEED_WORKER_TAG } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.WorkerWrapper.interrupt(Unknown Source)
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.Processor.stopWork(Unknown Source)
	at androidx.work.impl.utils.StopWorkRunnable.run(Unknown Source)
	at androidx.work.impl.utils.SerialExecutorImpl$Task.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for 59958f91-025d-4aeb-b842-0691917ec3c9 is ENQUEUED; not doing any work and rescheduling for later execution
I/WM-WorkerWrapper: Work [ id=7b88536f-e9b7-4294-993d-4ae488dd123a, tags={ com.duckduckgo.cookies.impl.features.firstparty.FirstPartyCookiesModifierWorker,FIRST_PARTY_COOKIES_EXPIRE_WORKER_TAG } ] was cancelled
androidx.work.impl.WorkerStoppedException
	at androidx.work.impl.WorkerWrapper.interrupt(Unknown Source)
	at androidx.work.impl.Processor.interrupt(Unknown Source)
	at androidx.work.impl.Processor.stopWork(Unknown Source)
	at androidx.work.impl.utils.StopWorkRunnable.run(Unknown Source)
	at androidx.work.impl.utils.SerialExecutorImpl$Task.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/WM-WorkerWrapper: Status for 7b88536f-e9b7-4294-993d-4ae488dd123a is ENQUEUED; not doing any work and rescheduling for later execution
D/WM-SystemJobService: 59958f91-025d-4aeb-b842-0691917ec3c9 executed on JobScheduler
D/WM-Processor: Processor 7b88536f-e9b7-4294-993d-4ae488dd123a executed; reschedule = true
D/WM-SystemJobService: 7b88536f-e9b7-4294-993d-4ae488dd123a executed on JobScheduler
D/WM-Processor: Processor 59958f91-025d-4aeb-b842-0691917ec3c9 executed; reschedule = true
D/WM-SystemJobService: 59958f91-025d-4aeb-b842-0691917ec3c9 executed on JobScheduler
D/WM-Processor: Processor 7b88536f-e9b7-4294-993d-4ae488dd123a executed; reschedule = true
D/WM-SystemJobService: 7b88536f-e9b7-4294-993d-4ae488dd123a executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-SystemJobScheduler: Scheduling work ID 59958f91-025d-4aeb-b842-0691917ec3c9Job ID 22
D/WM-SystemJobScheduler: Scheduling work ID 7b88536f-e9b7-4294-993d-4ae488dd123aJob ID 23
D/WM-GreedyScheduler: Cancelling work ID 7b88536f-e9b7-4294-993d-4ae488dd123a
D/WM-GreedyScheduler: Cancelling work ID 59958f91-025d-4aeb-b842-0691917ec3c9
D/WM-GreedyScheduler: Cancelling work ID 7b88536f-e9b7-4294-993d-4ae488dd123a
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0, tags={ com.duckduckgo.app.statistics.api.OfflinePixelWorker,com.duckduckgo.statistics.offlinepixels.schedule } ]
D/WM-Processor: Processor 6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0 executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0, generation=0)
D/WM-SystemJobService: 6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 6c6f46de-408c-4fc3-a1bc-3b3b8c2e99a0Job ID 6
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=f320755f-3261-4706-aaaa-6ce0a9bfca60, tags={ com.duckduckgo.mobile.android.vpn.blocklist.AppTrackerListUpdateWorker,APP_TRACKER_LIST_UPDATE_WORKER_TAG } ]
D/WM-Processor: Processor f320755f-3261-4706-aaaa-6ce0a9bfca60 executed; reschedule = false
D/WM-SystemJobService: f320755f-3261-4706-aaaa-6ce0a9bfca60 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID f320755f-3261-4706-aaaa-6ce0a9bfca60
D/WM-SystemJobScheduler: Scheduling work ID f320755f-3261-4706-aaaa-6ce0a9bfca60Job ID 9
D/WM-GreedyScheduler: Starting tracking for 5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67, generation=0)
D/WM-WorkerWrapper: Starting work for com.duckduckgo.app.global.job.AppConfigurationWorker
D/ProfileInstaller: Installing profile for com.duckduckgo.mobile.android
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67, tags={ com.duckduckgo.app.global.job.AppConfigurationWorker,AppConfigurationWorker } ]
D/WM-Processor: Processor 5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67 executed; reschedule = false
D/WM-GreedyScheduler: Stopping tracking for WorkGenerationalId(workSpecId=5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67, generation=0)
D/WM-SystemJobService: 5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67 executed on JobScheduler
D/WM-GreedyScheduler: Cancelling work ID 5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController unregister shared callback
D/WM-Processor: Processor cancelling 2735676b-dec4-44c9-9420-79b1f74d8735
D/WM-Processor: WorkerWrapper could not be found for 2735676b-dec4-44c9-9420-79b1f74d8735
D/WM-GreedyScheduler: Cancelling work ID 2735676b-dec4-44c9-9420-79b1f74d8735
D/WM-SystemJobScheduler: Scheduling work ID 5ccbc9d9-6ee4-4add-bdcc-3c259cfc9e67Job ID 24
D/WM-GreedyScheduler: Starting work for 048b533a-c93e-4996-8b02-1c1d1356181c
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=048b533a-c93e-4996-8b02-1c1d1356181c, generation=0)
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=581f7058-7e7f-4a5d-b873-3295dd238ec4, tags={ com.duckduckgo.privacy.config.impl.workers.PrivacyConfigDownloadWorker,PRIVACY_CONFIG_DOWNLOADER_WORKER_TAG } ]
D/WM-WorkerWrapper: Starting work for com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker
D/WM-Processor: Processor 581f7058-7e7f-4a5d-b873-3295dd238ec4 executed; reschedule = false
D/WM-SystemJobService: 581f7058-7e7f-4a5d-b873-3295dd238ec4 executed on JobScheduler
D/WM-SystemJobScheduler: Scheduling work ID 581f7058-7e7f-4a5d-b873-3295dd238ec4Job ID 13
D/WM-GreedyScheduler: Starting tracking for 0a34ec4f-ca09-47ab-bbdb-60501259bc63
D/WM-GreedyScheduler: Cancelling work ID 581f7058-7e7f-4a5d-b873-3295dd238ec4
D/WM-GreedyScheduler: Starting tracking for 0a34ec4f-ca09-47ab-bbdb-60501259bc63
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0a34ec4f-ca09-47ab-bbdb-60501259bc63, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0a34ec4f-ca09-47ab-bbdb-60501259bc63, generation=0)
D/WM-WorkerWrapper: Starting work for com.duckduckgo.adblocking.impl.ScriptletDownloadWorker
I/WM-WorkerWrapper: Worker result SUCCESS for Work [ id=048b533a-c93e-4996-8b02-1c1d1356181c, tags={ com.duckduckgo.remote.messaging.impl.RemoteMessagingConfigDownloadWorker,REMOTE_MESSAGING_DOWNLOADER_WORKER_TAG } ]
D/WM-Processor: Processor 048b533a-c93e-4996-8b02-1c1d1356181c executed; reschedule = false
D/WM-GreedyScheduler: Cancelling work ID 048b533a-c93e-4996-8b02-1c1d1356181c
D/WM-SystemJobService: 048b533a-c93e-4996-8b02-1c1d1356181c executed on JobScheduler
```
