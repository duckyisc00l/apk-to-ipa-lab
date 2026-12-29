SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Service' -> opened a dialog
- tap 'Enable' -> opened a dialog
- tap 'WaveUp modes' -> opened a dialog
- tap 'Wave mode' -> opened a dialog
- tap 'Pocket mode' -> opened a dialog
- tap 'Lock screen' -> opened a dialog
- tap 'Lock in landscape mode' -> opened a dialog
- tap 'Cover time before locking' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 117 views measured
- one-view relayout: 0.22 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 2.9 ms, worst 19.2 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.jarsilio.android.waveup density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/PreferenceGroup: Found duplicated key: "prefs_general". This can cause unintended behaviour, please use unique keys for every preference.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ProfileInstaller: Installing profile for com.jarsilio.android.waveup
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
W/ListPreference: Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
