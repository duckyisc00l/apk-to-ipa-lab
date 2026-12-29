# Android-lite: Voice

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.0M
dex2jar: 2 dex files -> 8819 classes
ctorfix: 214 interface-method calls fixed in 98 classes
ctorfix: 1370 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5675 shared return tails copied onto their paths in 1256 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 273 with too small a max stack, 702 new arrays given a slot of their own
ctorfix: 1374 constructors put back in 1350 classes
app classes: 8950 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 38 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 123 files from the APK added to app.jar
coverage: 98.6% (25279 of 25628 framework uses), 65 missing classes, 92 missing members
type limit: already in MobiVM's compiler
sootcheck: 9594 classes, 47409 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.widget.Magnifier (12)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.service.media.MediaBrowserService (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.icu.text.DateIntervalFormat (3)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.text.Annotation (3)
verify: 0 of 47409 app methods have code the JVM cannot map
lx: translated and assembled on Linux (508K for both iPhone and Simulator)
autostub: 98 classes generated (91 overrides inherited from the runtime), 99 members added, 0 filled in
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
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()

## Exploring (taps on the app's screens)
- tap 'Made for Your' -> nothing changed
- tap 'Audiobooks' -> nothing changed
- tap 'Voice plays the audiobooks on' -> nothing changed
- tap 'remembers your place in each o' -> nothing changed
- tap 'Let's go' -> the screen changed
- tap 'Your Library, Your' -> nothing changed
- tap 'Way' -> nothing changed
- tap 'Pick the folder with your audi' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 8 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 2.1 ms, worst 15.4 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.ph1b.audiobook density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 5ef5c734 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 6aecbb8d [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 107ed6fc [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 14151bc5 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/WM-SystemJobScheduler: Scheduling work ID 117cb807-7c9e-434e-8235-9f5378edef4e (androidx.glance.session.SessionWorker), Job ID 0
D/WM-GreedyScheduler: Starting work for 117cb807-7c9e-434e-8235-9f5378edef4e

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.registerDeviceIdChangeListener() (2)
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
