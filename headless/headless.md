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
- full relayout: 0.4 ms, 177 views measured
- one-view relayout: 0.10 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: language he (730 texts; phone: [he-IL])
droid: locale he_IL, screens right to left
droid: start org.fossify.math density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_math_helpers_MyWidgetProvider-small drawn 510x510 px, 23 place(s) to tap, in 56 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-medium drawn 1092x510 px, 23 place(s) to tap, in 39 ms
droid: widget org_fossify_math_helpers_MyWidgetProvider-large drawn 1092x1146 px, 23 place(s) to tap, in 50 ms
D/ProfileInstaller: Installing profile for org.fossify.math
```
