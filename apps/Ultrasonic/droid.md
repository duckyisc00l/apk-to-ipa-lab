# Android-lite: Ultrasonic

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 21 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 7835 classes
ctorfix: 40 interface-method calls fixed in 8 classes
ctorfix: 629 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1903 shared return tails copied onto their paths in 1030 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 442 with too small a max stack, 626 new arrays given a slot of their own
ctorfix: 633 constructors put back in 596 classes
app classes: 7957 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 31 missing methods rewritten, 20 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.5% (48032 of 48256 framework uses), 39 missing classes, 72 missing members
type limit: already in MobiVM's compiler
sootcheck: 8601 classes, 53333 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (20)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.media.MediaScannerConnection (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.media.browse.MediaBrowser$MediaItem (2)
verify: 0 of 53333 app methods have code the JVM cannot map
autostub: 65 classes generated (69 overrides inherited from the runtime), 78 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (java.lang.ClassValue, java.lang.BootstrapMethodError)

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

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
- ContentResolver.query content://androidx.car.app.connection
- ImageView.setImageURI null

## Exploring (taps on the app's screens)
- tap 'Media Library' -> opened a dialog
- tap 'Open navigation drawer' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.4 ms, 114 views measured
- one-view relayout: 0.25 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 40.1 ms, worst 40.1 ms over 2 taps
- frame rate after taps: 59.7 fps (1 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.ultrasonic density 3.0 screen 1170x2289
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
W/Chip: Do not set the background; Chip manages its own background drawable.
I/MediaController: Init 24bdb479 [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 1e53135d [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
I/MediaSessionImpl: Init 49298ce7 [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
I/MediaController: Init 7fae4d4a [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: ContentResolver.query content://androidx.car.app.connection
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
droid: 1 widget provider(s) drawing their iPhone widgets
droid-missing: ImageView.setImageURI null
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 56 ms
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-medium drawn 1092x510 px, 5 place(s) to tap, in 23 ms
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 32 ms

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- ImageView.setImageURI null (2)
- ContentResolver.query content://androidx.car.app.connection (2)
