# Android-lite: Jellyfin

android.jar: /tmp/android-34.jar
assets: 10 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.9M
dex2jar: 2 dex files -> 8208 classes
ctorfix: 1083 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2254 shared return tails copied onto their paths in 791 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack, 690 new arrays given a slot of their own
ctorfix: 1083 constructors put back in 1037 classes
app classes: 8390 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 17
compat: 13 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 113 files from the APK added to app.jar
coverage: 99.1% (39582 of 39942 framework uses), 69 missing classes, 87 missing members
type limit: already in MobiVM's compiler
sootcheck: 8827 classes, 63565 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.media.VolumeProvider (10)
- android.widget.Magnifier (10)
- android.service.media.MediaBrowserService (9)
- android.app.RemoteAction (8)
- android.widget.Magnifier$Builder (7)
- android.app.AppComponentFactory (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.drm.DrmManagerClient (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.inputmethod.SelectGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection (4)
verify: 0 of 63565 app methods have code the JVM cannot map
lx: translated and assembled on Linux (38M for both iPhone and Simulator)
autostub: 104 classes generated (106 overrides inherited from the runtime), 89 members added, 0 filled in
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
- `explore 8` -> 2 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'WebView not supported' -> opened a dialog
- tap 'OPEN SETTINGS' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 29 views measured
- one-view relayout: 0.04 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 9.7 ms, worst 9.7 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)
- open Settings (this app's page)

## Log (last 200 lines)
```
droid: start org.jellyfin.mobile density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for org.jellyfin.mobile
headless: open Settings (this app's page)
droid-toast: Please reopen the app after changes are made
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
