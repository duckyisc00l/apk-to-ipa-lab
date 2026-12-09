# Android-lite: DuckDuckGo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 50888 classes
ctorfix: 3373 interface-method calls fixed in 1341 classes
ctorfix: 649 super calls on indirect superinterfaces routed through a direct one in 163 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 1075 with too small a max stack
ctorfix: 1 constructors put back in 1 classes
app classes: 50884 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 79
compat: 36 missing methods rewritten, 19 without helper, 23 classes absent from the rt
java resources: 356 files from the APK added to app.jar
coverage: 98.5% (96654 of 98126 framework uses), 148 missing classes, 310 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (51)
- android.hardware.Camera$Parameters (40)
- android.transition.TransitionSet (35)
- android.webkit.WebBackForwardList (34)
- android.app.ActivityOptions (31)
- android.app.assist.AssistStructure$ViewNode (29)
- android.graphics.pdf.PdfRenderer$Page (24)
- android.graphics.pdf.PdfRendererPreV$Page (24)
- android.hardware.Camera (21)
- android.net.VpnService$Builder (21)
- android.app.SearchableInfo (17)
- android.webkit.WebHistoryItem (17)
- android.app.slice.SliceItem (16)
- android.net.http.SslError (16)
- android.graphics.pdf.models.selection.SelectionBoundary (15)
- android.net.VpnService (15)
- android.transition.TransitionManager (14)
- android.graphics.pdf.PdfRenderer (13)
- android.net.http.SslCertificate (13)
- android.app.slice.Slice$Builder (12)
- android.service.autofill.Dataset$Builder (12)
- android.service.quicksettings.TileService (12)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 196 classes generated (186 overrides inherited from the runtime), 309 members added

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- system service android.hardware.biometrics.BiometricManager (1)
- android.webkit.WebView.getWebViewClassLoader() (1)
- android.webkit.WebView.getCurrentWebViewPackage() (1)
- android.system.Os.fsync() (1)
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable() (1)
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer() (1)
- android.os.Process.getStartRequestedUptimeMillis() (1)
- android.os.FileObserver.startWatching() (1)
- android.os.FileObserver.<init> (1)

## Errors the runtime caught (the app kept going)
- uncaught on arch_disk_io_1: java.lang.IllegalStateException: Cannot perform this operation because the transaction has already been marked successful. (1)
- uncaught on DefaultDispatcher-worker-13: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (1)
- start com.duckduckgo.app.onboarding.ui.OnboardingActivity: java.lang.NullPointerException: Cannot invoke "android.graphics.drawable.Drawable.mutate()" because the return value of "android.view.View.ge (1)
