# Android-lite: Wikipedia

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 12 files in the APK, 0 under names that start with a dot
own APK kept for native code: 28M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 13245 classes
ctorfix: 269 interface-method calls fixed in 146 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 2319 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6605 shared return tails copied onto their paths in 1587 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 366 with too small a max stack, 647 new arrays given a slot of their own
ctorfix: 2324 constructors put back in 2262 classes
app classes: 13453 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 891
compat: 43 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 99.3% (75870 of 76416 framework uses), 90 missing classes, 168 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 14097 classes, 68214 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.text.Annotation (13)
- android.graphics.Movie (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.Notification$ProgressStyle (11)
- android.widget.Magnifier (10)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.icu.text.RelativeDateTimeFormatter (5)
- android.view.FrameMetrics (5)
- android.view.RoundedCorner (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.Notification$ProgressStyle$Point (4)
- android.app.Notification$ProgressStyle$Segment (4)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 68214 app methods have code the JVM cannot map
lx: translated and assembled on Linux (46M for both iPhone and Simulator)
autostub: 127 classes generated (150 overrides inherited from the runtime), 172 members added, 0 filled in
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
- `explore 8` -> 6 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen()
- WebView web page (shown as its address)
- WebView JavaScript

## Exploring (taps on the app's screens)
- tap 'All the world's knowledge' -> nothing changed
- tap 'Wikipedia is a free online enc' -> nothing changed
- tap 'million articles collaborative' -> nothing changed
- tap 'maintained in more than 300 la' -> nothing changed
- tap 'community of volunteers.' -> nothing changed
- tap 'Learn more about Wikipedia' -> opened PageActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.10 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.0 ms, worst 192.0 ms over 6 taps
- frame rate after taps: 59.0 fps (9 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.wikipedia density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> MainActivity.HOME.show
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, talkOfflineCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, categoriesTableCleanupTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, generateRecommendedReadingListTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
W/org.wikipedia: Configuration is missing, enqueued events are not sent.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/org.wikipedia: >>> InitialOnboardingActivity.show
D/org.wikipedia: Successfully deleted Category data older than 2 years

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadiusDimen() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
- WebView web page (shown as its address) (1)
- WebView JavaScript (1)
