SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `tap text:Alarm` -> ok
- `wait 1500` -> ok
- `shot 02-alarm-tab` -> saved 02-alarm-tab.png
- `swipe 90% 40% 10% 40% 300` -> ok
- `wait 1500` -> ok
- `shot 03-swiped-to-stopwatch` -> saved 03-swiped-to-stopwatch.png
- `dump 03-swiped-to-stopwatch` -> saved 03-swiped-to-stopwatch.tree.txt
- `swipe 10% 40% 90% 40% 300` -> ok
- `wait 1500` -> ok
- `shot 04-swiped-back` -> saved 04-swiped-back.png
- `tap id:alarm_switch` -> ok
- `wait 1500` -> ok
- `shot 05-dialog` -> saved 05-dialog.png
- `dump 05-dialog` -> saved 05-dialog.tree.txt
- `trytap text:OK` -> ok
- `wait 1000` -> ok
- `shot 06-alarm-on` -> saved 06-alarm-on.png
- `dump 06-alarm-on` -> saved 06-alarm-on.tree.txt
- `tap text:Alarm` -> ok
- `wait 1500` -> ok
- `tap id:alarm_fab` -> ok
- `wait 1500` -> ok
- `shot 07-new-alarm` -> saved 07-new-alarm.png
- `dump 07-new-alarm` -> saved 07-new-alarm.tree.txt
- `back` -> ok
- `wait 1000` -> ok
- `tap text:7:00 am` -> ok
- `wait 1500` -> ok
- `shot 08-edit-alarm` -> saved 08-edit-alarm.png
- `dump 08-edit-alarm` -> saved 08-edit-alarm.tree.txt
- `back` -> ok
- `wait 1000` -> ok
- `tap id:sort` -> ok
- `wait 1500` -> ok
- `shot 09-sort-dialog` -> saved 09-sort-dialog.png
- `dump 09-sort-dialog` -> saved 09-sort-dialog.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 1 in 1 s (12 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.0 ms, 131 views measured
- one-view relayout: 0.49 ms, 17 views measured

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
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 47 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 16 ms
droid: widget org_fossify_clock_helpers_MyAnalogueTimeWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 39 ms
D/ProfileInstaller: Installing profile for org.fossify.clock
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
headless: feature alarm clock Sat Jan 02 09:00:00 UTC 2027
droid: alarm clock at Sat Jan 02 09:00:00 UTC 2027 (iPhone alarm)
droid-toast: Time remaining:
3 days, 9 hours, 33 minutes
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```
