SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.service.media.MediaBrowserService.<init>
- android.service.media.MediaBrowserService.setSessionToken()

## Exploring (taps on the app's screens)
- tap 'Vinyl Music Player' -> nothing changed
- tap 'Playing queue' -> nothing changed
- tap 'Welcome to Vinyl Music Player,' -> nothing changed
- tap 'lightweight music player for A' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 21 views measured
- one-view relayout: 0.19 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.2 ms, worst 0.6 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.poupa.vinylmusicplayer density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.service.media.MediaBrowserService.<init>
droid-missing: android.service.media.MediaBrowserService.setSessionToken()
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
droid-toast: Imported 0 playlists
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 4 widget provider(s) drawing their iPhone widgets
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-small drawn 510x510 px, 4 place(s) to tap, in 62 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-medium drawn 1092x510 px, 4 place(s) to tap, in 35 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetBig-large drawn 1092x1146 px, 4 place(s) to tap, in 46 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-medium drawn 1092x510 px, 4 place(s) to tap, in 22 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetClassic-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-small drawn 510x510 px, 4 place(s) to tap, in 16 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-medium drawn 1092x510 px, 4 place(s) to tap, in 21 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetSmall-large drawn 1092x1146 px, 4 place(s) to tap, in 44 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-small drawn 510x510 px, 4 place(s) to tap, in 11 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-medium drawn 1092x510 px, 4 place(s) to tap, in 23 ms
droid: widget com_poupa_vinylmusicplayer_appwidgets_AppWidgetCard-large drawn 1092x1146 px, 4 place(s) to tap, in 43 ms
D/ProfileInstaller: Installing profile for com.poupa.vinylmusicplayer
```
