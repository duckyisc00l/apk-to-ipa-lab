SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `tap text:Alarm` -> ok
- `wait 1500` -> ok
- `shot 02-alarm-tab` -> saved 02-alarm-tab.png
- `swipe 90% 40% 10% 40% 300` -> ok
- `wait 1500` -> ok
- `shot 03-alarm-swiped` -> saved 03-alarm-swiped.png
- `dump 03-alarm-swiped` -> saved 03-alarm-swiped.tree.txt
- `trytap text:OK` -> not there (fine)
- `wait 800` -> ok
- `tap id:alarm_switch` -> ok
- `wait 1500` -> ok
- `trytap text:OK` -> ok
- `wait 1000` -> ok
- `shot 04-alarm-on` -> saved 04-alarm-on.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 3.4 ms, 102 views measured
- one-view relayout: 0.88 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
W/RecyclerView: No adapter attached; skipping layout
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 83 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 40 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 69 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
