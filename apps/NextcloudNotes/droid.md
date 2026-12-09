# Android-lite: NextcloudNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 7 dex files -> 44015 classes
ctorfix: 2181 interface-method calls fixed in 902 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 1413 with too small a max stack
ctorfix: 3 constructors put back in 3 classes
app classes: 44010 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 75 missing methods rewritten, 44 without helper, 87 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 98.0% (92153 of 93990 framework uses), 186 missing classes, 665 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.app.SearchableInfo (31)
- android.system.Os (27)
- android.transition.TransitionSet (22)
- android.app.ActivityOptions (20)
- android.widget.TabHost (19)
- android.graphics.Gainmap (16)
- android.transition.TransitionValues (16)
- android.view.textclassifier.TextClassification (16)
- android.app.RemoteAction (15)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.app.DatePickerDialog (13)
- android.provider.DocumentsContract (12)
- android.app.Notification$ProgressStyle (11)
- android.text.util.Linkify (11)
- android.view.WindowInsetsAnimationController (11)
- android.media.MediaExtractor (10)
- android.webkit.ClientCertRequest (10)
- android.widget.Magnifier (10)
- android.system.OsConstants (9)
- android.view.DisplayCutout$Builder (9)
autostub: 250 classes generated (242 overrides inherited from the runtime), 533 members added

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
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 19 views measured
- one-view relayout: 0.11 ms, 19 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.owncloud.notes density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/BrandingUtil: --- Read: shared_preference_theme_main
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/NotesRepository: Network connection established.
I/CapabilitiesWorker: Deregistering all workers with tag "capabilities"
I/CapabilitiesWorker: Registering capabilities worker running each 24 hours.
D/WM-SystemJobScheduler: Scheduling work ID 78518a14-a203-4ad0-aeea-64f9aa2cf59dJob ID 0
D/WM-GreedyScheduler: Starting tracking for 78518a14-a203-4ad0-aeea-64f9aa2cf59d
I/FloatingActionButton: Setting a custom background is not supported.
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EcosystemManager: receive account started
D/EcosystemManager: received intent action is not matching
W/MainActivity: handleEcosystemIntent: Cannot complete action: received unexpected data
V/BrandingUtil: --- Read: shared_preference_theme_main
V/BrandingUtil: --- Read: shared_preference_theme_main
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
V/NotesDatabase: NotesDatabase created.
D/DefaultSelectionTracker: Ignoring onDataSetChange. No active selection.
droid-missing: android.view.View.invalidateOutline()
W/RecyclerView: No adapter attached; skipping layout
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=78518a14-a203-4ad0-aeea-64f9aa2cf59d, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=78518a14-a203-4ad0-aeea-64f9aa2cf59d, generation=0)
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=78518a14-a203-4ad0-aeea-64f9aa2cf59d, generation=0)
D/WM-Processor: Work WorkGenerationalId(workSpecId=78518a14-a203-4ad0-aeea-64f9aa2cf59d, generation=0) is already enqueued for processing
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/NotesRepository: Network connection established with WiFi
D/NotesRepository: Network connection established.

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.invalidateOutline() (2)
