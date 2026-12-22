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
D/ProfileInstaller: Installing profile for org.moire.ultrasonic
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
W/Chip: Do not set the background; Chip manages its own background drawable.
```
