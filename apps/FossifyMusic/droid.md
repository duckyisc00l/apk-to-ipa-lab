# Android-lite: FossifyMusic

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 7403 classes
ctorfix: 88 interface-method calls fixed in 59 classes
ctorfix: 1280 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 274 with too small a max stack
ctorfix: 1286 constructors put back in 1238 classes
app classes: 7547 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 20 missing methods rewritten, 3 without helper, 31 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 98.2% (56288 of 57299 framework uses), 107 missing classes, 313 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.provider.DocumentsContract (41)
- android.app.SearchableInfo (31)
- android.media.audiofx.Equalizer (23)
- android.media.MediaDrm (20)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.system.Os (11)
- android.system.OsConstants (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaExtractor (9)
- android.provider.ContactsContract$Data (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.Magnifier$Builder (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
autostub: 167 classes generated (136 overrides inherited from the runtime), 316 members added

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
- android.widget.TextView.setMarqueeRepeatLimit()
- ContentResolver.query content://media
- android.content.Context.registerDeviceIdChangeListener()
- system service media_metrics
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
- android.media.AudioAttributes$Builder.setHapticChannelsMuted()
- android.media.AudioAttributes$Builder.setSpatializationBehavior()
- android.media.AudioAttributes$Builder.setIsContentSpatialized()
- android.media.audiofx.AudioEffect.<init>
- android.media.audiofx.Equalizer.<init>
- android.media.audiofx.AudioEffect.getEnabled()
- android.media.audiofx.AudioEffect.setEnabled()
- android.media.audiofx.Equalizer.usePreset()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.4 ms, 157 views measured
- one-view relayout: 0.96 ms, 74 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.musicplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 6737fd8f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
droid-missing: android.widget.TextView.setMarqueeRepeatLimit()
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.query content://media
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
I/ExoPlayerImpl: Init 59e505b2 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: system service media_metrics
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 7dda48d9 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.media.AudioAttributes$Builder.setAllowedCapturePolicy()
droid-missing: android.media.AudioAttributes$Builder.setHapticChannelsMuted()
droid-missing: android.media.AudioAttributes$Builder.setSpatializationBehavior()
droid-missing: android.media.AudioAttributes$Builder.setIsContentSpatialized()
droid-missing: android.media.audiofx.AudioEffect.<init>
droid-missing: android.media.audiofx.Equalizer.<init>
droid-missing: android.media.audiofx.AudioEffect.getEnabled()
droid-missing: android.media.audiofx.AudioEffect.setEnabled()

## Not covered yet: Android parts the app called while running (calls)
- system service media_metrics (2)
- android.widget.TextView.setMarqueeRepeatLimit() (2)
- android.media.audiofx.Equalizer.usePreset() (2)
- android.media.audiofx.Equalizer.<init> (2)
- android.media.audiofx.AudioEffect.setEnabled() (2)
- android.media.audiofx.AudioEffect.getEnabled() (2)
- android.media.audiofx.AudioEffect.<init> (2)
- android.media.AudioAttributes$Builder.setSpatializationBehavior() (2)
- android.media.AudioAttributes$Builder.setIsContentSpatialized() (2)
- android.media.AudioAttributes$Builder.setHapticChannelsMuted() (2)
- android.media.AudioAttributes$Builder.setAllowedCapturePolicy() (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- ContentResolver.query content://media (2)
