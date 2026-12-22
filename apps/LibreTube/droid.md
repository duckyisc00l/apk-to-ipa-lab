# Android-lite: LibreTube

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 6900 classes
ctorfix: 24 interface-method calls fixed in 10 classes
ctorfix: 965 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2760 shared return tails copied onto their paths in 890 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 506 with too small a max stack, 678 new arrays given a slot of their own
ctorfix: 969 constructors put back in 915 classes
app classes: 7064 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 54 missing methods rewritten, 14 without helper, 10 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 99.6% (61175 of 61449 framework uses), 49 missing classes, 92 missing members
type limit: already in MobiVM's compiler
sootcheck: 7708 classes, 47319 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.RoundedCorner (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.app.RemoteAction (3)
- android.icu.text.RelativeDateTimeFormatter$RelativeUnit (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
- android.window.SurfaceSyncGroup (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 47319 app methods have code the JVM cannot map
autostub: 75 classes generated (71 overrides inherited from the runtime), 97 members added, 0 filled in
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
- full relayout: 0.6 ms, 50 views measured
- one-view relayout: 0.47 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 12.9 ms, worst 29.8 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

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
D/WM-SystemJobScheduler: Scheduling work ID c7851f2f-d1fc-4c74-add6-6cee83bab1c6Job ID 0
D/WM-GreedyScheduler: Starting tracking for c7851f2f-d1fc-4c74-add6-6cee83bab1c6
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=c7851f2f-d1fc-4c74-add6-6cee83bab1c6, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
