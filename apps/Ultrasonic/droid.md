# Android-lite: Ultrasonic

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 21 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 7835 classes
ctorfix: 40 interface-method calls fixed in 8 classes
ctorfix: 629 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 445 with too small a max stack
ctorfix: 633 constructors put back in 596 classes
app classes: 7957 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 31 missing methods rewritten, 20 without helper, 0 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.4% (47970 of 48256 framework uses), 47 missing classes, 77 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (22)
- android.media.MediaDrm (20)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.transition.TransitionSet (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.service.media.MediaBrowserService (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.text.PrecomputedText$Params (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 53333 app methods have code the JVM cannot map
autostub: 75 classes generated (77 overrides inherited from the runtime), 83 members added, 0 filled in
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
- audio effects (Equalizer): settings kept, the sound is not changed
- ContentResolver.query content://androidx.car.app.connection

## Exploring (taps on the app's screens)
- tap 'Media Library' -> opened a dialog
- tap 'Open navigation drawer' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.5 ms, 114 views measured
- one-view relayout: 0.26 ms, 13 views measured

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
I/MediaController: Init 58bf8650 [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init 7957dc72 [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: audio effects (Equalizer): settings kept, the sound is not changed
I/MediaSessionImpl: Init 6134ac4a [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
I/MediaController: Init 3163987e [AndroidXMedia3/1.9.2] [iphone, iPhone, Apple, 34]
droid-missing: ContentResolver.query content://androidx.car.app.connection
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
D/ProfileInstaller: Installing profile for org.moire.ultrasonic
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
W/Chip: Do not set the background; Chip manages its own background drawable.
```

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Equalizer): settings kept, the sound is not changed (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- ContentResolver.query content://androidx.car.app.connection (2)
