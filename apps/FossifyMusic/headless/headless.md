SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.registerDeviceIdChangeListener()
- audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet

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
- full relayout: 0.4 ms, 143 views measured
- one-view relayout: 0.32 ms, 61 views measured

## Speed on the bench (taps)
- tap response: median 1.7 ms, worst 19.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.musicplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/MediaController: Init 4b2bac3f [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/ExoPlayerImpl: Init d29f28 [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
W/ExoPlayerImpl: MediaMetricsService unavailable.
I/MediaSessionImpl: Init c05fddc [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: audio effects (Equalizer): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet
I/MediaController: Init 38b27cdc [AndroidXMedia3/1.11.1] [iphone, iPhone, Apple, 34]
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-toast: No items found.
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_musicplayer_helpers_MyWidgetProvider-small drawn 510x510 px, 5 place(s) to tap, in 51 ms
droid: widget org_fossify_musicplayer_helpers_MyWidgetProvider-medium drawn 1092x510 px, 5 place(s) to tap, in 20 ms
droid: widget org_fossify_musicplayer_helpers_MyWidgetProvider-large drawn 1092x1146 px, 5 place(s) to tap, in 39 ms
D/ProfileInstaller: Installing profile for org.fossify.musicplayer
droid: focus gm{36676c1a id 7f09040b}
droid: focus gm{36676c1a id 7f09040b}
droid: focus gm{36676c1a id 7f09040b}
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
