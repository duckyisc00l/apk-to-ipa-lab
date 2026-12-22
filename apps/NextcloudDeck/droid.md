# Android-lite: NextcloudDeck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.5M
dex2jar: 7 dex files -> 36378 classes
ctorfix: 1895 interface-method calls fixed in 757 classes
ctorfix: 24 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2827 shared return tails copied onto their paths in 2093 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 869 with too small a max stack, 742 new arrays given a slot of their own
ctorfix: 9 constructors put back in 9 classes
app classes: 36367 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 17
compat: 78 missing methods rewritten, 4 without helper, 10 classes absent from the rt
java resources: 122 files from the APK added to app.jar
coverage: 99.1% (101306 of 102205 framework uses), 135 missing classes, 316 missing members
type limit: already in MobiVM's compiler
sootcheck: 37011 classes, 229509 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Gainmap (16)
- android.location.GnssStatus (15)
- android.media.ImageWriter (15)
- android.app.RemoteAction (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.view.SurfaceControl$Transaction (12)
- android.view.SurfaceControl$Builder (11)
- android.view.WindowInsetsAnimationController (11)
- android.widget.Magnifier (10)
- android.app.Notification$ProgressStyle (9)
- android.media.MediaMuxer (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.hardware.camera2.CameraExtensionCharacteristics (8)
- android.location.GpsSatellite (8)
- android.media.EncoderProfiles (8)
- android.service.quicksettings.TileService (8)
- android.view.inspector.PropertyReader (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.hardware.camera2.MultiResolutionImageReader (7)
- android.icu.text.DateFormat$HourCycle (7)
verify: 0 of 229509 app methods have code the JVM cannot map
lx: translated and assembled on Linux (568K for both iPhone and Simulator)
autostub: 175 classes generated (151 overrides inherited from the runtime), 321 members added, 0 filled in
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
- full relayout: 0.7 ms, 16 views measured
- one-view relayout: 0.75 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start it.niedermann.nextcloud.deck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 3 widget provider(s) drawing their iPhone widgets
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-medium drawn 1092x510 px, 0 place(s) to tap, in 58 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-large drawn 1092x1146 px, 0 place(s) to tap, in 34 ms
droid: widget it_niedermann_nextcloud_deck_ui_widget_upcoming_UpcomingWidget-small drawn 510x510 px, 0 place(s) to tap, in 9 ms
D/ProfileInstaller: Installing profile for it.niedermann.nextcloud.deck
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
