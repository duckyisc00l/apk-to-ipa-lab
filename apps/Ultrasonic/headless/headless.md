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
