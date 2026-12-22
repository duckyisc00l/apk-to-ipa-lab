# Android-lite: ntfy

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: 2 dex files -> 12372 classes
ctorfix: 62 interface-method calls fixed in 45 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1329 shared return tails copied onto their paths in 969 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 407 with too small a max stack, 349 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 12372 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 43
compat: 38 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 96 files from the APK added to app.jar
coverage: 99.0% (85859 of 86737 framework uses), 88 missing classes, 221 missing members
type limit: already in MobiVM's compiler
sootcheck: 13016 classes, 88074 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.graphics.Gainmap (17)
- android.print.PrintAttributes$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.Notification$ProgressStyle (9)
- android.app.RemoteAction (9)
- android.service.media.MediaBrowserService (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.graphics.drawable.AnimatedImageDrawable (8)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 88074 app methods have code the JVM cannot map
lx: translated and assembled on Linux (464K for both iPhone and Simulator)
autostub: 110 classes generated (118 overrides inherited from the runtime), 221 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'It looks like you don't have a' -> nothing changed
- tap 'yet.' -> nothing changed
- tap 'Click the + to create or subsc' -> nothing changed
- tap 'Afterwards you receive notific' -> nothing changed
- tap 'Detailed instructions availabl' -> nothing changed
- tap 'in the docs.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 20 views measured
- one-view relayout: 0.12 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 14.5 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)
- open http://ntfy.sh

## Log (last 200 lines)
```
droid: start io.heckel.ntfy density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/NtfyRepository: Created io.heckel.ntfy.db.Repository@651aed93
D/NtfyApplication: Skipping initial onAvailable for pre-existing default network (100)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/FloatingActionButton: Setting a custom background is not supported.
D/NtfyMainActivity: Create io.heckel.ntfy.ui.MainActivity@5adb0db3
D/NtfyMainActivity: Poll worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Poll worker: Scheduling period work every 60 minutes
D/NtfyMainActivity: ServiceStartWorker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: ServiceStartWorker: Scheduling period work every 180 minutes
D/NtfyMainActivity: Delete worker version DOES NOT MATCH: choosing REPLACE as existing work policy
D/NtfyMainActivity: Delete worker: Scheduling period work every 480 minutes
D/NtfyMainActivity: Battery: ignoring optimizations = true (we want this to be true); instant subscriptions = false; remind time reached = true; banner = false
D/NtfyMainActivity: wsReconnectRemindTimeReached: true, usingWebSockets: false, canScheduleExactAlarms: true
D/WM-SystemJobScheduler: Scheduling work ID 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1Job ID 0
D/WM-GreedyScheduler: Starting tracking for 66871ba0-f218-4520-bc9b-3dbc3a6f6bb1

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
