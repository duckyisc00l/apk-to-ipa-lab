SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.content.ContentResolver.requestSync()
- android.text.util.Rfc822Tokenizer.<init>
- android.text.util.Rfc822Tokenizer.tokenize()

## Exploring (taps on the app's screens)
- tap 'Today' -> nothing changed
- tap 'December 2026' -> opened a dialog
- tap 'New event' -> opened EditEventActivity
- tap '13' -> nothing changed
- tap 'Sun' -> nothing changed
- tap '14' -> nothing changed
- tap 'Mon' -> nothing changed
- tap '15' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 51 views measured
- one-view relayout: 0.13 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start ws.xsoh.etar density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ExtensionsFactory: No custom extensions.
D/ExtensionsFactory: AllInOneMenuExtensions not found in properties file.
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.content.ContentResolver.requestSync()
D/ProfileInstaller: Installing profile for ws.xsoh.etar
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
I/TextInputLayout: EditText added is not a TextInputEditText. Please switch to using that class instead.
droid-missing: android.text.util.Rfc822Tokenizer.<init>
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: focus com.google.android.material.textfield.TextInputEditText{320494b6 id 7f0902ee}
droid-missing: android.text.util.Rfc822Tokenizer.tokenize()
```
