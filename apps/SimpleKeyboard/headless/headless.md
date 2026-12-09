SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.app.ListActivity.<init>
- android.preference.PreferenceActivity.<init>
- android.app.ListActivity.getListView()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.05 ms, 5 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start rkr.simplekeyboard.inputmethod density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.app.ListActivity.<init>
droid-missing: android.preference.PreferenceActivity.<init>
droid-missing: android.app.ListActivity.getListView()
droid-crash: start rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.getParent()" because the return value of "android.app.ListActivity.getListView()" is null
	at rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

```
