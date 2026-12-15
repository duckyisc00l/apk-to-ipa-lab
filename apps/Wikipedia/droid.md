# Android-lite: Wikipedia

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 12 files in the APK, 0 under names that start with a dot
own APK kept for native code: 28M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 13157 classes
ctorfix: 214 interface-method calls fixed in 126 classes
ctorfix: 20 super calls on indirect superinterfaces routed through a direct one in 13 classes
ctorfix: 2305 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 367 with too small a max stack
ctorfix: 2310 constructors put back in 2249 classes
app classes: 13370 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 886
compat: 43 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 136 files from the APK added to app.jar
coverage: 99.2% (77421 of 78042 framework uses), 96 missing classes, 201 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.text.Annotation (13)
- android.graphics.Movie (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.app.Notification$ProgressStyle (11)
- android.view.ContentInfo$Builder (10)
- android.widget.Magnifier (10)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.LoudnessCodecController (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.ContentInfo (6)
- android.icu.text.RelativeDateTimeFormatter (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.FrameMetrics (5)
- android.view.RoundedCorner (5)
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 68171 app methods have code the JVM cannot map
autostub: 139 classes generated (170 overrides inherited from the runtime), 205 members added, 0 filled in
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
D/org.wikipedia: Executing recurring task, remote-config-refresher. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Executing recurring task, dailyEventTask. Last execution was Thu Jan 01 00:00:00 UTC 1970.
D/org.wikipedia: Skipping recurring task, talkOfflineCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, categoriesTableCleanupTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: Skipping recurring task, generateRecommendedReadingListTask. Last execution was Tue Dec 15 15:37:04 UTC 2026.
D/org.wikipedia: 2 events sent successfully (202)
D/ProfileInstaller: Installing profile for org.wikipedia

## Not covered yet: Android parts the app called while running (calls)
- WebView web page (shown as its address) (1)
- WebView JavaScript (1)
