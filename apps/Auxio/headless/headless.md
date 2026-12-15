SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.content.Context.registerDeviceIdChangeListener()
- android.service.media.MediaBrowserService.setSessionToken()
- android.service.media.MediaBrowserService.notifyChildrenChanged()

## Exploring (taps on the app's screens)
- tap 'Auxio' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Songs' -> the screen changed
- tap 'Albums' -> the screen changed
- tap 'Artists' -> the screen changed
- tap 'Genres' -> the screen changed
- tap 'Playlists' -> the screen changed
- tap 'Play or pause' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 4.3 ms, 167 views measured
- one-view relayout: 0.52 ms, 21 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.oxycblt.auxio density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: android.service.media.MediaBrowserService.<init>
I/ExoPlayerImpl: Init 51a06cbe [AndroidXMedia3/1.9.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/Musikr: Indexing took 355ms
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
D/ProfileInstaller: Installing profile for org.oxycblt.auxio
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
droid: focus com.google.android.material.textfield.TextInputEditText{15fdd1f2 id 7f0a02db}
droid: focus com.google.android.material.textfield.TextInputEditText{15fdd1f2 id 7f0a02db}
droid: focus com.google.android.material.textfield.TextInputEditText{15fdd1f2 id 7f0a02db}
```
