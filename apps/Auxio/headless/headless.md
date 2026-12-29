SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- full relayout: 2.2 ms, 167 views measured
- one-view relayout: 0.30 ms, 21 views measured

## Speed on the bench (taps)
- tap response: median 1.5 ms, worst 46.4 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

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
I/ExoPlayerImpl: Init 2fa7ae9 [AndroidXMedia3/1.9.1] [iphone, iPhone, Apple, 34]
W/ExoPlayerImpl: MediaMetricsService unavailable.
droid-missing: android.content.Context.registerDeviceIdChangeListener()
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/Musikr: Indexing took 276ms
droid-missing: android.service.media.MediaBrowserService.notifyChildrenChanged()
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 46 ms
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
droid: widget org_oxycblt_auxio_widgets_WidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
D/ProfileInstaller: Installing profile for org.oxycblt.auxio
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
W/Chip: Do not set the background; Chip manages its own background drawable.
droid: focus com.google.android.material.textfield.TextInputEditText{3fae596 id 7f0a02db}
droid: focus com.google.android.material.textfield.TextInputEditText{3fae596 id 7f0a02db}
droid: focus com.google.android.material.textfield.TextInputEditText{3fae596 id 7f0a02db}
```
