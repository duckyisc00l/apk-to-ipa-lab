SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.1 ms, 25 views measured
- one-view relayout: 0.50 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language fr (867 texts; phone: [fr-FR])
droid: locale fr_FR
droid: start com.kunzisoft.keepass.libre density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/com.kunzisoft.keepass.activities.stylish.Stylish: Attaching to com.kunzisoft.keepass.libre
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/com.kunzisoft.keepass.utils.DexUtil: Failed to check for DeX mode; likely not Samsung device: java.lang.NoSuchFieldException: SEM_DESKTOP_MODE_ENABLED
D/com.kunzisoft.keepass.utils.MagikeyboardUtil: Setting service state: true
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/com.kunzisoft.keepass.viewmodels.DatabaseFilesViewModel: No default database to prepare
D/ProfileInstaller: Installing profile for com.kunzisoft.keepass.libre
```
