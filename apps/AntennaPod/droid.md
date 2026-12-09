# Android-lite: AntennaPod

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 8427 classes
ctorfix: 13 interface-method calls fixed in 6 classes
ctorfix: 1255 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 1261 constructors put back in 1211 classes
app classes: 8593 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 288
compat: 24 missing methods rewritten, 6 without helper, 14 classes absent from the rt
java resources: 89 files from the APK added to app.jar
coverage: 98.7% (67892 of 68770 framework uses), 81 missing classes, 316 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.media.MediaDrm (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.audiofx.AudioEffect (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (14)
- android.provider.DocumentsContract (13)
- android.view.TextureView (13)
- android.service.media.MediaBrowserService$Result (12)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.media.MediaExtractor (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.hardware.display.DisplayManager (8)
- android.media.audiofx.LoudnessEnhancer (8)
- android.system.OsConstants (8)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:antennapod.org</string></array>
</dict></plist>
```
autostub: 121 classes generated (135 overrides inherited from the runtime), 291 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 4000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `wait 8000` -> ok
- `shot 02-main` -> saved 02-main.png
- `dump 02-main` -> saved 02-main.tree.txt
- `wait 5000` -> ok
- `shot 03-later` -> saved 03-later.png
- `dump 03-later` -> saved 03-later.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 119 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.danoeh.antennapod density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/UserPreferences: Creating new instance of UserPreferences
D/UserPreferences: .nomedia file created
droid: Conscrypt replaced by the platform TLS
D/SleepTimerPreferences: Creating new instance of SleepTimerPreferences
D/UserPreferences: User data folder not writable or not set. Trying default.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 0eaa1c72-0e4c-4136-b400-d884d421656bJob ID 0
D/WM-GreedyScheduler: Starting tracking for 0eaa1c72-0e4c-4136-b400-d884d421656b
D/WM-ConstraintTracker: NetworkStateTracker24: initial state = NetworkState(isConnected=true, isValidated=true, isMetered=false, isNotRoaming=true)
D/WM-NetworkStateTracker: Registering network callback
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-GreedyScheduler: Constraints met: Scheduling work ID WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=0eaa1c72-0e4c-4136-b400-d884d421656b, generation=0)
D/NavDrawerFragment: saveLastNavFragment(tag: HomeFragment)
D/MainActivity: loadFragment(tag: HomeFragment, args: null)
D/WM-SystemJobScheduler: Scheduling work ID dff064aa-2eeb-4862-b627-119413562fe2Job ID 1
D/WM-SystemJobScheduler: Scheduling work ID 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2Job ID 2
D/WM-GreedyScheduler: Starting work for 33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=33a9ba3e-b47b-4f26-9ca6-45a96efd0cd2, generation=0)
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.
E/ConstraintLayout: layout_constraintWidth_default="wrap" is deprecated.
Use layout_width="WRAP_CONTENT" and layout_constrainedWidth="true" instead.

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
