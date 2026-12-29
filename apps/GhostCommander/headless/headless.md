SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.net.UrlQuerySanitizer.<init>
- android.net.UrlQuerySanitizer.unescape()

## Exploring (taps on the app's screens)
- tap 'Favorites' -> opened a dialog
- tap 'Internal storage' -> the screen changed
- tap '..' -> the screen changed
- tap 'external' -> the screen changed
- tap 'DCIM' -> the screen changed
- tap 'Default location' -> the screen changed
- tap 'Dec 29 17:41' -> the screen changed
- tap '❔ HELP' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 56 views measured
- one-view relayout: 0.06 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 7.8 ms, worst 20.8 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.ghostsq.commander density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.net.UrlQuerySanitizer.<init>
droid-missing: android.net.UrlQuerySanitizer.unescape()
D/GhostCommanderActivity: Started 1.64.2b6
E/GhostCommanderActivity: onCreateDialog() is called when the activity is down
E/Dialogs: null
java.lang.NullPointerException: Cannot invoke "android.widget.TextView.setMovementMethod(android.text.method.MovementMethod)" because "<local12>" is null
	at com.ghostsq.commander.Dialogs.prepareDialog(Unknown Source)
	at com.ghostsq.commander.FileCommander.onPrepareDialog(Unknown Source)
	at android.app.Activity.onPrepareDialog(Activity.java:459)
	at android.app.Activity.showDialog(Activity.java:461)
	at android.app.Activity.showDialog(Activity.java:460)
	at com.ghostsq.commander.Dialogs.showDialog(Unknown Source)
	at com.ghostsq.commander.FileCommander.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$13.run(Droid.java:312)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Droid.create(Droid.java:296)
	at lab.droid.Droid$12.run(Droid.java:290)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

E/GhostCommanderActivity: No background work!
D/BackgroundWork: onBind
I/GhostCommanderActivity: Action: android.intent.action.MAIN
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
E/Panels: onItemClick. current=1, parent=2131099862
I/com.ghostsq.commander.adapters.HomeAdapter: prepareToDestroy()
I/com.ghostsq.commander.adapters.HomeAdapter: terminateOperation()
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
E/Panels: onItemClick. current=0, parent=2131099789
I/com.ghostsq.commander.adapters.HomeAdapter: prepareToDestroy()
I/com.ghostsq.commander.adapters.HomeAdapter: terminateOperation()
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
D/GhostCommanderActivity: invalidating...
E/Panels: onItemClick. current=1, parent=2131099862
I/com.ghostsq.commander.adapters.FavsAdapter: prepareToDestroy()
I/com.ghostsq.commander.adapters.FavsAdapter: terminateOperation()
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Handler was already set
D/GhostCommanderActivity: invalidating...
D/GhostCommanderActivity: invalidating...
W/com.ghostsq.commander.adapters.FSEngines$ListEngine: Engine thread is not alive
```
