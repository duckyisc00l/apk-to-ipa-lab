# Android-lite: LibreTube

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 6900 classes
ctorfix: 24 interface-method calls fixed in 10 classes
ctorfix: 965 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 509 with too small a max stack
ctorfix: 969 constructors put back in 915 classes
app classes: 7064 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 43 missing methods rewritten, 22 without helper, 41 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 98.7% (60627 of 61449 framework uses), 76 missing classes, 279 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.media.MediaDrm (22)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.widget.PopupMenu (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.TextureView (13)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.hardware.display.DisplayManager (9)
- android.view.accessibility.CaptioningManager (8)
- android.service.media.MediaBrowserService (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.KeyCharacterMap (6)
- android.app.AppOpsManager (5)
- android.text.PrecomputedText$Params$Builder (5)
autostub: 109 classes generated (103 overrides inherited from the runtime), 279 members added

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
- android.view.View.getRotationX()
- android.view.View.getRotationY()
- android.widget.PopupMenu.<init>
- android.widget.PopupMenu.getMenu()
- android.animation.ValueAnimator.registerDurationScaleChangeListener()
- android.animation.ValueAnimator.unregisterDurationScaleChangeListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.4 ms, 50 views measured
- one-view relayout: 1.04 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID ed911672-8c23-4c4b-9f52-27b061afd370Job ID 0
D/WM-GreedyScheduler: Starting tracking for ed911672-8c23-4c4b-9f52-27b061afd370
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController register shared callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.view.View.getRotationX()
droid-missing: android.view.View.getRotationY()
droid-missing: android.widget.PopupMenu.<init>
droid-missing: android.widget.PopupMenu.getMenu()
droid-missing: android.animation.ValueAnimator.registerDurationScaleChangeListener()
D/WM-SystemJobService: onStartJob for WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onCapabilitiesChanged callback
D/WM-WorkConstraintsTrack: Not dispatching constraint state yet: isBlocked=null, capabilitiesInitialized=true
D/WM-WorkConstraintsTrack: NetworkRequestConstraintController onBlockedStatusChanged callback false
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ed911672-8c23-4c4b-9f52-27b061afd370, generation=0)
droid-missing: android.animation.ValueAnimator.unregisterDurationScaleChangeListener()

## Not covered yet: Android parts the app called while running (calls)
- android.widget.PopupMenu.getMenu() (2)
- android.widget.PopupMenu.<init> (2)
- android.view.View.getRotationY() (2)
- android.view.View.getRotationX() (2)
- android.animation.ValueAnimator.unregisterDurationScaleChangeListener() (2)
- android.animation.ValueAnimator.registerDurationScaleChangeListener() (2)
