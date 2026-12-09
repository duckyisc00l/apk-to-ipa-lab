# Android-lite: ntfy

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 12372 classes
ctorfix: 62 interface-method calls fixed in 45 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 408 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 12372 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 43
compat: 21 missing methods rewritten, 13 without helper, 23 classes absent from the rt
java resources: 96 files from the APK added to app.jar
coverage: 97.9% (84948 of 86739 framework uses), 136 missing classes, 534 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.transition.Transition (44)
- android.app.SearchableInfo (31)
- android.view.TextureView (24)
- android.provider.DocumentsContract (23)
- android.transition.TransitionSet (22)
- android.widget.TabHost (19)
- android.app.ActivityOptions (18)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.graphics.Gainmap (17)
- android.print.PrintAttributes$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.system.Os (13)
- android.widget.PopupMenu (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
autostub: 173 classes generated (177 overrides inherited from the runtime), 417 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 20 views measured
- one-view relayout: 0.19 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.heckel.ntfy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@7a8c8dcf
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@645aa696
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/NtfyMainActivity: Checking global and subscription-specific 'muted until' timestamp
D/WM-SystemJobScheduler: Scheduling work ID 5c8a71a7-4614-4508-a13b-4ba92f9a2a97Job ID 0
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/WM-SystemJobScheduler: Scheduling work ID a1ac2e05-637c-433b-84d8-9a01d598ed59Job ID 1
D/WM-GreedyScheduler: Starting work for a1ac2e05-637c-433b-84d8-9a01d598ed59
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, generation=0)
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID bede76fb-387f-4b5f-b8cc-3f4c52417d6cJob ID 2
D/WM-GreedyScheduler: Starting work for bede76fb-387f-4b5f-b8cc-3f4c52417d6c
D/WM-GreedyScheduler: Starting tracking for 5c8a71a7-4614-4508-a13b-4ba92f9a2a97
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=5c8a71a7-4614-4508-a13b-4ba92f9a2a97, generation=0)
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-Processor: Work WorkGenerationalId(workSpecId=a1ac2e05-637c-433b-84d8-9a01d598ed59, generation=0) is already enqueued for processing
D/NtfySubscriberMgr: Enqueuing work to refresh subscriber service

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
