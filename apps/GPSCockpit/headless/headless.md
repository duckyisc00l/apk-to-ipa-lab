SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.location.GnssStatus$Callback.<init>
- android.location.LocationManager.registerGnssStatusCallback()
- android.location.LocationManager.addNmeaListener()
- android.location.LocationManager.unregisterGnssStatusCallback()
- android.location.LocationManager.removeNmeaListener()

## Exploring (taps on the app's screens)
- tap '--' -> opened a dialog
- tap 'Map' -> nothing changed
- tap 'Copy' -> opened a menu or pop-up
- tap '51.50073' -> nothing changed
- tap '-0.12463' -> nothing changed
- tap '8 m' -> nothing changed
- tap '00:00' -> nothing changed
- tap '0.00 km' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 74 views measured
- one-view relayout: 0.08 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 3.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- location updates started (accuracy 0 m, every 2000 ms)
- location updates stopped
- location updates started (accuracy 0 m, every 2000 ms)
- open https://maps.apple.com/?ll=51.50073,-0.12463

## Log (last 200 lines)
```
droid: start org.woheller69.gpscockpit density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: location updates started (accuracy 0 m, every 2000 ms)
droid-missing: android.location.GnssStatus$Callback.<init>
droid-missing: android.location.LocationManager.registerGnssStatusCallback()
droid-missing: android.location.LocationManager.addNmeaListener()
headless: location updates stopped
droid-missing: android.location.LocationManager.unregisterGnssStatusCallback()
droid-missing: android.location.LocationManager.removeNmeaListener()
headless: location updates started (accuracy 0 m, every 2000 ms)
headless: open https://maps.apple.com/?ll=51.50073,-0.12463
droid-toast: Copied
```
