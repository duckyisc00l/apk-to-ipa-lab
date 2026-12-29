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
- android.media.AudioManager.getActivePlaybackConfigurations()
- android.media.AudioManager$AudioPlaybackCallback.<init>
- android.media.AudioManager.unregisterAudioPlaybackCallback()

## Exploring (taps on the app's screens)
- tap 'The accessibility service need' -> opened a dialog
- tap 'turned on for your key maps to' -> nothing changed
- tap 'Fix' -> opened a dialog
- tap 'New group' -> the screen changed; keyboard came up, typed text showed
- tap 'New constraint' -> nothing changed
- tap 'Home' -> nothing changed
- tap 'Untitled group' -> nothing changed
- tap 'New subgroup' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.8 ms, 20 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 1.8 ms, worst 15.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.sds100.keymapper density 3.0 screen 1170x2289
I/MultiDex: VM with version 17.0.21.1+2 has multidex support
I/MultiDex: Installing application
I/MultiDex: VM has multidex support, MultiDex support library is disabled.
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/m20: KeyMapperApp: OnCreate
I/m20: KeyMapperApp: Init
droid-missing: android.media.AudioManager.getActivePlaybackConfigurations()
droid-missing: android.media.AudioManager$AudioPlaybackCallback.<init>
droid-missing: android.media.AudioManager.unregisterAudioPlaybackCallback()
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.github.sds100.keymapper
bench: keyboard up for pf (input type 0x8001, action 6)
bench: keyboard up for pf (input type 0x8001, action 6)
```
