# Android-lite: Jellyfin

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 8208 classes
ctorfix: 1083 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1083 constructors put back in 1037 classes
app classes: 8390 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 17
compat: 9 missing methods rewritten, 3 without helper, 6 classes absent from the rt
java resources: 113 files from the APK added to app.jar
coverage: 97.7% (39045 of 39964 framework uses), 104 missing classes, 293 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.PopupMenu (29)
- android.media.MediaDrm (22)
- android.transition.Transition (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.TextureView (13)
- android.view.accessibility.CaptioningManager$CaptionStyle (11)
- android.graphics.SurfaceTexture (10)
- android.media.VolumeProvider (10)
- android.provider.DocumentsContract (10)
- android.widget.Magnifier (10)
- android.service.media.MediaBrowserService (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.app.RemoteAction (8)
- android.view.KeyCharacterMap (7)
- android.view.OrientationEventListener (7)
- android.widget.Magnifier$Builder (7)
- android.app.AppComponentFactory (6)
- android.hardware.display.DisplayManager (6)
- android.media.LoudnessCodecController (6)
autostub: 166 classes generated (139 overrides inherited from the runtime), 272 members added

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
- android.view.View.setScrollIndicators()
- android.view.OrientationEventListener.<init>
- android.view.OrientationEventListener.enable()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 29 views measured
- one-view relayout: 0.07 ms, 14 views measured

## Notes (system actions)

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
droid-missing: android.view.View.setScrollIndicators()
droid-missing: android.view.OrientationEventListener.<init>
droid-missing: android.view.OrientationEventListener.enable()
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ProfileInstaller: Installing profile for org.jellyfin.mobile
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.setScrollIndicators() (2)
- android.view.OrientationEventListener.enable() (2)
- android.view.OrientationEventListener.<init> (2)
