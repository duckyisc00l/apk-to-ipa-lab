# Android-lite: NextcloudNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.0M
dex2jar: 7 dex files -> 42008 classes
ctorfix: 1795 interface-method calls fixed in 724 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2344 shared return tails copied onto their paths in 2176 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 1332 with too small a max stack, 2525 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
app classes: 42001 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 105 missing methods rewritten, 7 without helper, 16 classes absent from the rt
java resources: 123 files from the APK added to app.jar
coverage: 99.1% (93093 of 93902 framework uses), 120 missing classes, 299 missing members
type limit: already in MobiVM's compiler
sootcheck: 42645 classes, 261374 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (16)
- android.view.textclassifier.TextClassification (16)
- android.app.RemoteAction (15)
- android.location.GnssStatus (15)
- android.app.Notification$ProgressStyle (11)
- android.view.WindowInsetsAnimationController (11)
- android.webkit.ClientCertRequest (10)
- android.widget.Magnifier (10)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
- android.graphics.drawable.AnimatedImageDrawable (8)
- android.location.GpsSatellite (8)
- android.view.inspector.PropertyReader (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.net.UrlQuerySanitizer (7)
- android.service.quicksettings.TileService (7)
- android.text.Annotation (7)
- android.widget.Magnifier$Builder (7)
- android.accessibilityservice.AccessibilityServiceInfo (6)
verify: 0 of 261354 app methods have code the JVM cannot map
lx: translated and assembled on Linux (360K for both iPhone and Simulator)
autostub: 158 classes generated (158 overrides inherited from the runtime), 301 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 19 views measured
- one-view relayout: 0.10 ms, 19 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.owncloud.notes density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/BrandingUtil: --- Read: shared_preference_theme_main
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/NotesRepository: Network connection established.
I/CapabilitiesWorker: Deregistering all workers with tag "capabilities"
I/CapabilitiesWorker: Registering capabilities worker running each 24 hours.
D/WM-SystemJobScheduler: Scheduling work ID 91c88dce-fb2f-41c4-9a10-c51ef709952d (it.niedermann.owncloud.notes.persistence.CapabilitiesWorker), Job ID 0
D/WM-GreedyScheduler: Starting tracking for 91c88dce-fb2f-41c4-9a10-c51ef709952d
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EcosystemManager: receive account started
D/EcosystemManager: received intent action is not matching
W/MainActivity: handleEcosystemIntent: Cannot complete action: received unexpected data
V/BrandingUtil: --- Read: shared_preference_theme_main
V/BrandingUtil: --- Read: shared_preference_theme_main
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
V/NotesDatabase: NotesDatabase created.
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
W/RecyclerView: No adapter attached; skipping layout
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=91c88dce-fb2f-41c4-9a10-c51ef709952d, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/NotesRepository: Network connection established with WiFi
D/NotesRepository: Network connection established.
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=91c88dce-fb2f-41c4-9a10-c51ef709952d, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=91c88dce-fb2f-41c4-9a10-c51ef709952d, generation=0)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
