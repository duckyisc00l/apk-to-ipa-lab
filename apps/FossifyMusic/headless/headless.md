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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
