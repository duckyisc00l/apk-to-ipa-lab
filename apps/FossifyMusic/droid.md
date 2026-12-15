# Android-lite: FossifyMusic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.1M
dex2jar: 2 dex files -> 7403 classes
ctorfix: 88 interface-method calls fixed in 59 classes
ctorfix: 1280 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 274 with too small a max stack
ctorfix: 1286 constructors put back in 1238 classes
app classes: 7547 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 25 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 607 files from the APK added to app.jar
coverage: 99.2% (56850 of 57299 framework uses), 77 missing classes, 122 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (20)
- android.graphics.Gainmap (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.widget.Magnifier$Builder (7)
- android.media.LoudnessCodecController (6)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.graphics.drawable.AnimatedImageDrawable (4)
- android.media.AudioDescriptor (4)
verify: 0 of 46705 app methods have code the JVM cannot map
autostub: 116 classes generated (124 overrides inherited from the runtime), 125 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()
- audio effects (Equalizer): settings kept, the sound is not changed

## Exploring (taps on the app's screens)
- tap 'Search' -> the screen changed
- tap 'Sort by' -> opened a dialog
- tap 'Equalizer' -> opened EqualizerActivity
- tap 'No items found.' -> nothing changed
- tap 'handleImage' -> nothing changed
- tap 'Playlists' -> the screen changed
- tap 'Folders' -> the screen changed
- tap 'Artists' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 143 views measured
- one-view relayout: 0.62 ms, 61 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.musicplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 34e9fd99 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 62230c58 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init 4f32a3ad [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: audio effects (Equalizer): settings kept, the sound is not changed
I/MediaController: Init 73302995 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-toast: No items found.
D/ProfileInstaller: Installing profile for org.fossify.musicplayer
droid: focus gm{1e1d3956 id 7f09040b}
droid: focus gm{1e1d3956 id 7f09040b}
droid: focus gm{1e1d3956 id 7f09040b}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Equalizer): settings kept, the sound is not changed (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
