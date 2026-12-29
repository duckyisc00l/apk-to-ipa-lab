SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Stations' -> nothing changed
- tap 'Search' -> the screen changed
- tap 'Sleep timer' -> opened a dialog
- tap 'Local' -> the screen changed
- tap 'Top Click' -> the screen changed
- tap 'Top Vote' -> the screen changed
- tap 'Changed Lately' -> the screen changed
- tap 'Playing' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 98 views measured
- one-view relayout: 0.27 ms, 20 views measured

## Speed on the bench (taps)
- tap response: median 10.3 ms, worst 16.6 ms over 8 taps
- frame rate after taps: 59.1 fps (11 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.programmierecke.radiodroid2 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HLP: Google helper not installed because compiled as FREE version.
W/SAVE: Load() no stations to load
W/SAVE: Load() no stations to load
W/ALARM: empty load() string
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/RadioDroid: FilesDir: /tmp/wide/RadioDroid/out/headless/data/files
D/RadioDroid: CacheDir: /tmp/wide/RadioDroid/out/headless/data/cache
W/BottomSheetBehavior: BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.
E/MAIN: countrycode length != 2
I/MediaRouter: Found default route: MediaRouter.RouteInfo{ uniqueId=android/androidx.mediarouter.media.SystemMediaRouteProvider:DEFAULT_ROUTE, name=Phone, description=null, iconUri=null, enabled=true, connectionState=0, canDisconnect=false, playbackType=0, playbackStream=3, deviceType=2, volumeHandling=1, volume=10, volumeMax=15, presentationDisplayId=-1, extras=null, settingsIntent=null, providerPackageName=android }
I/MediaRouter: Unselecting the current route because it is no longer selectable: null
D/STATIONS: onCreateView()
D/DNS: doDnsServerListing()
D/STATIONS: onCreateView()
I/DNS: Found: /91.98.4.78 -> de1.api.radio-browser.info
I/DNS: Added entry: 'de1.api.radio-browser.info'
I/DNS: Found: /5.222.54.53 -> fi1.api.radio-browser.info
I/DNS: Added entry: 'fi1.api.radio-browser.info'
I/DNS: Found: /2a01:4f8:1c1d:699:0:0:0:1 -> de1.api.radio-browser.info
I/DNS: Added entry: 'de1.api.radio-browser.info'
D/DNS: doDnsServerListing() Found servers: 3
D/SRV: Selected new default server: de1.api.radio-browser.info
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/bycountryexact/internet?order=clickcount&reverse=true
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/bycountryexact/internet?order=clickcount&reverse=true (not cached)
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topclick/100
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topclick/100 (not cached)
E/MAIN: countrycode length != 2
E/UTIL: downloadFeed() java.io.InterruptedIOException
I/DOWN: Url=https://fi1.api.radio-browser.info/json/stations/topclick/100
I/DOWN: Url=https://fi1.api.radio-browser.info/json/stations/topclick/100 (not cached)
D/STATIONS: onCreateView()
D/STATIONS: onCreateView()
E/UTIL: downloadFeed() java.io.InterruptedIOException: interrupted
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/bycountryexact/internet?order=clickcount&reverse=true
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topclick/100
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topclick/100 (not cached)
D/STATIONS: onCreateView()
D/STATIONS: do queued search for:  style=ByName
D/FILTER: forced refetch
D/STATIONS: query =  searchStyle=ByName
D/STATIONS: query a = 
D/FILTER: Changed search style:ByName
D/FILTER: performFiltering() 
D/FILTER: performFiltering() 2 
I/DOWN: Url=https://de1.api.radio-browser.info/json/languages
I/DOWN: Url=https://de1.api.radio-browser.info/json/languages (not cached)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/STATIONS: onCreateView()
D/STATIONS: onCreateView()
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topvote/100
D/STATIONS: onCreateView()
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/topvote/100 (not cached)
D/STATIONS: onCreateView()
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/lastchange/100
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/lastchange/100 (not cached)
D/STATIONS: onCreateView()
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/lastclick/100
I/DOWN: Url=https://de1.api.radio-browser.info/json/stations/lastclick/100 (not cached)
I/DOWN: Url=https://de1.api.radio-browser.info/json/tags
I/DOWN: Url=https://de1.api.radio-browser.info/json/tags (not cached)
```
