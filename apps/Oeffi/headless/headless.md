SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Nearby' -> nothing changed
- tap 'Europe' -> the app closed its screen
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 45 views measured
- one-view relayout: 0.33 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 15.4 ms, worst 15.4 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 0 ms)
- location updates stopped
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 0 ms)
- location updates stopped

## Log (last 200 lines)
```
droid: start de.schildbach.oeffi density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/Application: [main] === Starting app version 14.0.12 (140012)

I/OsmDroid: Using tile source: Mapnik
I/OsmDroid: Tile cache increased from 0 to 9
I/ConnectivityBroadcastReceiver: [main] active network is up, type: WIFI, state: CONNECTED/CONNECTED

I/OsmDroid: Using tile source: Mapnik
I/OsmDroid: Tile cache increased from 0 to 9
I/LocationHelper: [main] LocationHelper returned last known Location[gps 51.500730,-0.124630 hAcc=8.0 et=1159073856]

headless: geocode 51.50073,-0.12463
headless: location updates started (accuracy 0 m, every 0 ms)
I/GeocoderThread: [Thread-1] Geocoder took 1 ms, for 51.50073/-0.12463 returned Address[addressLines=[Westminster, London, SW1A 0AA, United Kingdom],feature=Palace of Westminster,locality=London,countryCode=GB]

I/NetworkPickerActivity: [main] cc=GB, admin=England, subAdmin=null, locality=London

headless: location updates stopped
I/LocationHelper: [main] LocationHelper took 206 ms, returned Location[gps 51.500730,-0.124630 hAcc=8.0 et=1364190240]

headless: geocode 51.50073,-0.12463
I/GeocoderThread: [Thread-2] Geocoder took 0 ms, for 51.50073/-0.12463 returned Address[addressLines=[Westminster, London, SW1A 0AA, United Kingdom],feature=Palace of Westminster,locality=London,countryCode=GB]

I/NetworkPickerActivity: [main] cc=GB, admin=England, subAdmin=null, locality=London

droid: 1 widget provider(s) drawing their iPhone widgets
I/NearestFavoriteStationWidgetProvider: [main] got broadcast: android.appwidget.action.APPWIDGET_ENABLED

I/NearestFavoriteStationWidgetProvider: [main] got broadcast: android.appwidget.action.APPWIDGET_UPDATE

I/NearestFavoriteStationWidgetService: [main] Scheduled periodic job: android.app.job.JobInfo@2c95ac9e

I/NearestFavoriteStationWidgetService: [main] Job started: android.app.job.JobParameters@7a56812e

I/NearestFavoriteStationWidgetService: [pool-1-thread-1] Available location providers: [passive, gps, network, fused]

I/NearestFavoriteStationWidgetService: [pool-1-thread-1] Acquiring fused location

headless: location updates started (accuracy 0 m, every 0 ms)
droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 66 ms
D/Application: [OkHttp https://oeffi.schildbach.de/...] --> GET https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations http/1.1

droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 32 ms
droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 59 ms
headless: location updates stopped
I/NearestFavoriteStationWidgetService: [pool-1-thread-1] Widgets: [10, 11, 12], location: Location[fused 51.500730,-0.124630 hAcc=8.0 et=1895418404]

I/NearestFavoriteStationWidgetService: [pool-1-thread-1] Distributing 0 station favorites to 3 app widgets

I/NearestFavoriteStationWidgetService: [pool-1-thread-1] Job finished: android.app.job.JobParameters@7a56812e

D/Application: [OkHttp https://oeffi.schildbach.de/...] <-- 200 OK https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations (243ms, 1924-byte body)

I/Downloader: [OkHttp https://oeffi.schildbach.de/...] Download 'https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations' successful; 1924 content bytes read.

droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 57 ms
droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 27 ms
droid: widget de_schildbach_oeffi_stations_NearestFavoriteStationWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 17 ms
I/OeffiMainActivity: [main] Network change detected: null -> RT

```
