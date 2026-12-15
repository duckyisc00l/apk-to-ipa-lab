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
- full relayout: 0.4 ms, 45 views measured
- one-view relayout: 0.24 ms, 18 views measured

## Notes (system actions)
- geocode 51.50073,-0.12463
- location updates started (accuracy 0 m, every 0 ms)
- location updates stopped
- geocode 51.50073,-0.12463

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
I/LocationHelper: [main] LocationHelper returned last known Location[gps 51.500730,-0.124630 hAcc=8.0 et=1188039886]

headless: geocode 51.50073,-0.12463
I/GeocoderThread: [Thread-1] Geocoder took 0 ms, for 51.50073/-0.12463 returned Address[addressLines=[Westminster, London, SW1A 0AA, United Kingdom],feature=Palace of Westminster,locality=London,countryCode=GB]

headless: location updates started (accuracy 0 m, every 0 ms)
I/NetworkPickerActivity: [main] cc=GB, admin=England, subAdmin=null, locality=London

headless: location updates stopped
I/LocationHelper: [main] LocationHelper took 217 ms, returned Location[gps 51.500730,-0.124630 hAcc=8.0 et=1405156301]

headless: geocode 51.50073,-0.12463
I/GeocoderThread: [Thread-2] Geocoder took 0 ms, for 51.50073/-0.12463 returned Address[addressLines=[Westminster, London, SW1A 0AA, United Kingdom],feature=Palace of Westminster,locality=London,countryCode=GB]

I/NetworkPickerActivity: [main] cc=GB, admin=England, subAdmin=null, locality=London

D/Application: [OkHttp https://oeffi.schildbach.de/...] --> GET https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations http/1.1

D/Application: [OkHttp https://oeffi.schildbach.de/...] <-- 200 OK https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations (179ms, 1924-byte body)

I/Downloader: [OkHttp https://oeffi.schildbach.de/...] Download 'https://oeffi.schildbach.de/messages/messages.txt?version=140012&sdk=34&task=stations' successful; 1924 content bytes read.

I/OeffiMainActivity: [main] Network change detected: null -> RT

```
