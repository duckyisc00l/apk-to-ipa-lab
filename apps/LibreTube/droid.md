# Android-lite: LibreTube

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 6900 classes
ctorfix: 24 interface-method calls fixed in 10 classes
ctorfix: 965 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 509 with too small a max stack
ctorfix: 969 constructors put back in 915 classes
app classes: 7064 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 54 missing methods rewritten, 14 without helper, 10 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 99.5% (61114 of 61449 framework uses), 57 missing classes, 96 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.app.PictureInPictureUiState (3)
- android.app.RemoteAction (3)
- android.icu.text.RelativeDateTimeFormatter$RelativeUnit (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
verify: 0 of 47319 app methods have code the JVM cannot map
autostub: 85 classes generated (79 overrides inherited from the runtime), 101 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'LibreTube' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Collapse' -> nothing changed
- tap 'Home' -> the screen changed
- tap 'Library' -> the screen changed
- tap 'WATCH HISTORY' -> the screen changed
- tap 'Continue watching' -> the screen changed
- tap 'Finished' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 50 views measured
- one-view relayout: 0.64 ms, 13 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.libretube density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/PreferenceHelper: Performing migration from 0 to 1
I/PreferenceHelper: Performing migration from 1 to 2
I/PreferenceHelper: Performing migration from 2 to 3
I/PreferenceHelper: Performing migration from 3 to 4
I/PreferenceHelper: Performing migration from 4 to 5
I/PreferenceHelper: Performing migration from 5 to 6
I/PreferenceHelper: Performing migration from 6 to 7
I/PreferenceHelper: Performing migration from 7 to 8
I/PreferenceHelper: Performing migration from 8 to 9
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-SystemJobScheduler: Scheduling work ID bcb400f7-533b-4069-83f3-aa487c414e77Job ID 0
D/WM-GreedyScheduler: Starting tracking for bcb400f7-533b-4069-83f3-aa487c414e77
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=bcb400f7-533b-4069-83f3-aa487c414e77, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=bcb400f7-533b-4069-83f3-aa487c414e77, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
