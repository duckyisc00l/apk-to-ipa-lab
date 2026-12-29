SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- framework drawable @android:drawable/menuitem_background

## Exploring (taps on the app's screens)
- tap 'Dictionaries on device' -> nothing changed
- tap 'Show' -> the screen changed
- tap 'Hide' -> the screen changed
- tap 'English' -> nothing changed
- tap '245.2MB' -> the screen changed
- tap 'EN: 1,405,968 words; 247.0MB' -> nothing changed
- tap 'French' -> nothing changed
- tap '261.2MB' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 20 views measured
- one-view relayout: 0.03 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 1.4 ms, worst 158.7 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.reimardoeffinger.quickdic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/QuickDic: Application: onCreate
D/QuickDic: onCreate:com.hughes.android.dictionary.DictionaryManagerActivity@3b0090a4
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: framework drawable @android:drawable/menuitem_background
D/QuickDic: prefs changed: showLocal
D/ProfileInstaller: Installing profile for de.reimardoeffinger.quickdic
D/QuickDic: prefs changed: showLocal
D/QuickDic: prefs changed: showLocal
D/QuickDic: Downloading to: EN.quickdic.v007.zip
W/QuickDic: Download started: EN.quickdic.v007.zip
W/QuickDic: checkStuckDownload: id=1, status=2, reason=0
D/QuickDic: Downloading to: FR.quickdic.v007.zip
W/QuickDic: Download started: FR.quickdic.v007.zip
```
