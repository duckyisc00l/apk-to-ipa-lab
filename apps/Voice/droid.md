# Android-lite: Voice

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 8439 classes
ctorfix: 200 interface-method calls fixed in 93 classes
ctorfix: 1418 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 methods with mixed-up value kinds repaired, 269 with too small a max stack
ctorfix: 1422 constructors put back in 1395 classes
app classes: 8579 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 28 missing methods rewritten, 10 without helper, 24 classes absent from the rt
java resources: 123 files from the APK added to app.jar
coverage: 96.5% (24936 of 25829 framework uses), 104 missing classes, 309 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (26)
- android.icu.util.Measure (19)
- android.icu.util.MeasureUnit (19)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (17)
- android.text.PrecomputedText$Params (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.view.TextureView (13)
- android.widget.Magnifier (12)
- android.icu.text.MeasureFormat (9)
- android.view.inputmethod.InputConnectionWrapper (9)
- android.view.inputmethod.InputContentInfo (9)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.app.AppOpsManager (5)
- android.icu.text.MeasureFormat$FormatWidth (5)
autostub: 148 classes generated (139 overrides inherited from the runtime), 313 members added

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
- android.content.ContentResolver.getPersistedUriPermissions()
- system service media_metrics
- android.content.Context.registerDeviceIdChangeListener()
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setHapticChannelsMuted()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioAttributes$Builder.setIsContentSpatialized()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.ph1b.audiobook density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 4dbb42b7 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
droid-missing: android.content.ContentResolver.getPersistedUriPermissions()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ExoPlayerImpl: Init 4940809c [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
I/MediaSessionImpl: Init 1fe8d51b [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setHapticChannelsMuted()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioAttributes$Builder.setIsContentSpatialized()
I/MediaController: Init 74a9c4b0 [AndroidXMedia3/1.10.1] [iphone, iPhone, Apple, 34]
D/ProfileInstaller: Installing profile for de.ph1b.audiobook
```

## Not covered yet: Android parts the app called while running (calls)
- system service media_metrics (2)
- android.media.AudioAttributes$Builder.setSpatializationBehavior() (2)
- android.media.AudioAttributes$Builder.setIsContentSpatialized() (2)
- android.media.AudioAttributes$Builder.setHapticChannelsMuted() (2)
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- android.content.ContentResolver.getPersistedUriPermissions() (2)
