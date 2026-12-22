SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.telephony.TelephonyCallback.<init>
- android.content.Context.registerDeviceIdChangeListener()
- android.media.AudioManager.getAvailableCommunicationDevices()
- android.media.AudioManager.getCommunicationDevice()

## Exploring (taps on the app's screens)
- tap 'Welcome to a simple and fast' -> nothing changed
- tap 'application' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 17.9 ms, worst 17.9 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.dimowner.audiorecorder density 3.0 screen 1170x2289
droid-missing: android.telephony.TelephonyCallback.<init>
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ExoPlayerImpl: Init 7ea9e1e2 [AndroidXMedia3/1.11.0] [iphone, iPhone, Apple, 34]
droid-missing: android.content.Context.registerDeviceIdChangeListener()
W/ExoPlayerImpl: MediaMetricsService unavailable.
D/TrashDataSource: queryLocal: SELECT * FROM trash ORDER BY added DESC
droid-missing: android.media.AudioManager.getAvailableCommunicationDevices()
droid-missing: android.media.AudioManager.getCommunicationDevice()
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget com_dimowner_audiorecorder_RecordingWidget-small drawn 510x510 px, 1 place(s) to tap, in 33 ms
droid: widget com_dimowner_audiorecorder_RecordingWidget-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget com_dimowner_audiorecorder_RecordingWidget-large drawn 1092x1146 px, 1 place(s) to tap, in 41 ms
D/ProfileInstaller: Installing profile for com.dimowner.audiorecorder
```
