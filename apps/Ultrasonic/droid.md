# Android-lite: Ultrasonic

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 8139 classes
ctorfix: 45 interface-method calls fixed in 13 classes
ctorfix: 645 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1996 shared return tails copied onto their paths in 1110 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 306 with too small a max stack, 504 new arrays given a slot of their own
ctorfix: 648 constructors put back in 609 classes
app classes: 8264 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 35 missing methods rewritten, 20 without helper, 0 classes absent from the rt
java resources: 108 files from the APK added to app.jar
coverage: 99.5% (47407 of 47626 framework uses), 37 missing classes, 68 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (22)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (7)
- android.media.browse.MediaBrowser (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.service.media.MediaBrowserService$Result (6)
- android.service.media.MediaBrowserService (5)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.media.MediaDrm$KeyRequest (3)
- android.media.VolumeProvider (3)
- android.view.RoundedCorner (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.media.AudioDescriptor (2)
- android.media.MediaDrm$MediaDrmStateException (2)
- android.media.MediaDrm$ProvisionRequest (2)
- android.media.MediaScannerConnection (2)
- android.media.browse.MediaBrowser$MediaItem (2)
verify: 0 of 55384 app methods have code the JVM cannot map
autostub: 59 classes generated (71 overrides inherited from the runtime), 73 members added, 0 filled in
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
- tap 'Ultrasonic' -> opened a dialog
- tap 'Open navigation drawer' -> opened a menu or pop-up
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 126 views measured
- one-view relayout: 0.23 ms, 13 views measured

## Speed on the bench (taps)
- tap response: median 60.3 ms, worst 60.3 ms over 2 taps
- frame rate after taps: 59.3 fps (2 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.moire.ultrasonic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MediaController: Init 35390ee3 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/Chip: Do not set the background; Chip manages its own background drawable.
I/ExoPlayerImpl: Init 710b30ef [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
I/MediaSessionImpl: Init 988246e [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/MediaController: Init 720653c2 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: ContentResolver.query content://androidx.car.app.connection
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
droid: 1 widget provider(s) drawing their iPhone widgets
droid-missing: ImageView.setImageURI null
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-small drawn 510x510 px, 4 place(s) to tap, in 74 ms
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-medium drawn 1092x510 px, 5 place(s) to tap, in 24 ms
droid: widget org_moire_ultrasonic_provider_UltrasonicAppWidgetProvider-large drawn 1092x1146 px, 4 place(s) to tap, in 49 ms
D/ProfileInstaller: Installing profile for org.moire.ultrasonic
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...

## Not covered yet: Android parts the app called while running (calls)
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet (2)
- android.content.Context.registerDeviceIdChangeListener() (2)
- ImageView.setImageURI null (2)
- ContentResolver.query content://androidx.car.app.connection (2)
