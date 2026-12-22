SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Thunderbird' -> nothing changed
- tap 'Developed by a dedicated team' -> nothing changed
- tap 'Corporation and a global commu' -> nothing changed
- tap 'the Mozilla family.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.11 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 14.2 ms, worst 21.8 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.thunderbird.android density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget net_thunderbird_android_widget_provider_MessageListWidgetProvider-small drawn 510x510 px, 2 place(s) to tap, in 81 ms
droid: widget net_thunderbird_android_widget_provider_MessageListWidgetProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 26 ms
droid: widget net_thunderbird_android_widget_provider_MessageListWidgetProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 58 ms
droid: widget net_thunderbird_android_widget_provider_UnreadWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 23 ms
droid: widget net_thunderbird_android_widget_provider_UnreadWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 26 ms
droid: widget net_thunderbird_android_widget_provider_UnreadWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
D/ProfileInstaller: Installing profile for net.thunderbird.android
```
