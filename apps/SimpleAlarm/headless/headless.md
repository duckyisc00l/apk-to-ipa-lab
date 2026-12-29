SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- intent android.intent.action.RINGTONE_PICKER null

## Exploring (taps on the app's screens)
- tap '8:30' -> nothing changed
- tap 'AM' -> opened a dialog
- tap 'Mon, Tue, Wed, Thu, Fri' -> the screen changed
- tap 'Repeat' -> opened a dialog
- tap 'Ringtone' -> nothing changed
- tap 'Default' -> nothing changed
- tap 'Gentle pre-alarm' -> the screen changed
- tap 'OK' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 81 views measured
- one-view relayout: 0.12 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 17.4 ms, worst 48.4 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.better.alarm density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for com.better.alarm, initializing...
D/DataStoreAlarmsRepository: [main] - create() took 26ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Store took 2ms

W/Alarms: [main] - migrateDatabase() found 0 alarms in SQLite database...

D/Alarms: [main] - insertDefaultAlarms() adding default alarms ...

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - added 0 [ ] 0:0 _______ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Store took 13ms

D/Alarms: [main] - [Alarm 0] entering [RootState, DisabledState]

D/Alarms: [main] - [Alarm 0] event Change(value=0 [ ] 8:30 mtwtf__ ) -> (DisabledState > RootState)

D/Alarms: [main] - [Alarm 1] entering [RootState, DisabledState]

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - changed 0 [ ] 0:0 _______  => 0 [ ] 8:30 mtwtf__ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Logging took 0ms

D/Alarms: [main] - [Alarm 1] event Change(value=1 [ ] 9:0 _____ss ) -> (DisabledState > RootState)

D/Alarms: [main] - Started alarms, SDK is 34

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Store took 2ms

D/Alarms: [main] - 0 [ ] 8:30 mtwtf__ 

D/Alarms: [main] - 1 [ ] 9:0 _____ss 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - added 1 [ ] 9:0 _____ss 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-2] - Store took 2ms

D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.better.alarm
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/AlarmDetailsFragment: [main] - Performing modification because of Repeat dialog

droid-missing: intent android.intent.action.RINGTONE_PICKER null
D/AlarmDetailsFragment: [main] - Performing modification because of Pre-alarm

D/Alarms: [main] - [Alarm 0] event Change(value=0 [x] 8:30 mtwtf__ ) -> (DisabledState > RootState)

D/Alarms: [main] - 0 [x] 8:30 mtwtf__ 

D/Alarms: [main] - [Alarm 0] transition [DisabledState] => [EnableTransition]

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - changed 0 [ ] 8:30 mtwtf__  => 0 [x] 8:30 mtwtf__ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - Logging took 0ms

D/Alarms: [main] - [Alarm 0] transition [EnableTransition] => [EnabledState, SetState, PreAlarmSetState]

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - Store took 1ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - changed 0 [x] 8:30 mtwtf__  => 0 [x] 8:30 mtwtf__ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-3] - Store took 1ms

D/AlarmSetter: [main] - Set 0 (PREALARM) on 30-12-26 08:00:00

D/AlarmSetter: [main] - setInexactAlarm id: 0 on 30-12-26 07:30:00

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - changed 0 [x] 8:30 mtwtf__  => 0 [x] 8:30 mtwtf__ 

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Logging took 0ms

D/DataStoreAlarmsRepository: [DefaultDispatcher-worker-1] - Store took 3ms

```
