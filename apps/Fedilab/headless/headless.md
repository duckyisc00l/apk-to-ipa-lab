SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- BitmapShader
- drawing onto a bitmap decoded from an image

## Exploring (taps on the app's screens)
- tap 'More options' -> opened a menu or pop-up
- tap 'Continue' -> the screen changed
- tap 'JOIN THE FEDIVERSE' -> the screen changed
- tap 'JOIN MASTODON' -> the screen changed
- tap 'JOIN PEERTUBE' -> the screen changed
- tap 'General' -> opened a dialog
- tap 'Logo of the instance' -> the screen changed
- tap '[general] - 5.0.4' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 21 views measured
- one-view relayout: 0.67 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 17.1 ms, worst 29.4 ms over 8 taps
- frame rate after taps: 58.8 fps (15 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.gouv.etalab.mastodon density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid: Conscrypt replaced by the platform TLS
droid: Conscrypt replaced by the platform TLS
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
D/ProfileInstaller: Installing profile for fr.gouv.etalab.mastodon
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid-missing: BitmapShader
droid-missing: drawing onto a bitmap decoded from an image
```
