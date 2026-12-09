SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- include of @layout/imageview_appbar
- include of @layout/now_playing_layout
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 50 views measured
- one-view relayout: 0.31 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.gateshipone.odyssey density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: include of @layout/imageview_appbar
I/FloatingActionButton: Setting a custom background is not supported.
droid-missing: include of @layout/now_playing_layout
droid-crash: start org.gateshipone.odyssey.activities.OdysseyMainActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.setOnCreateContextMenuListener(android.view.View$OnCreateContextMenuListener)" because "<parameter1>" is null
	at android.app.Activity.registerForContextMenu(Activity.java:301)
	at org.gateshipone.odyssey.activities.OdysseyMainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-missing: android.view.View.invalidateOutline()
D/ProfileInstaller: Installing profile for org.gateshipone.odyssey
```
