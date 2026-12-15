SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- dalvik.system.ZipPathValidator.clearCallback()

## Exploring (taps on the app's screens)
- tap 'KeyStore' -> opened a dialog
- tap 'Show password' -> opened a dialog
- tap '"The following is the App Mana' -> opened a dialog
- tap 'password. Please store it in a' -> opened a dialog
- tap 'KeyStore. "This message will n' -> opened a dialog
- tap 'again.' -> opened a dialog
- tap 'eVJRCFM30CYv78nn' -> opened a dialog
- tap '2zQsQJ4QIRaX4z' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 52 views measured
- one-view relayout: 0.14 ms, 40 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/KSManager: Using keystore BKS
I/CompatUtil: Loading local protection key
I/CompatUtil: Generating AES key with keystore
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.github.muntashirakon.AppManager
```
