SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service download

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 21 views measured
- one-view relayout: 0.16 ms, 16 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.reimardoeffinger.quickdic density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/QuickDic: Application: onCreate
D/QuickDic: onCreate:com.hughes.android.dictionary.DictionaryManagerActivity@49fc609f
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: system service download
droid-crash: start com.hughes.android.dictionary.DictionaryManagerActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null
	at com.hughes.android.dictionary.DictionaryManagerActivity.u(Unknown Source)
	at mc.getView(Unknown Source)
	at android.widget.AbsListView.lab$fillItems(AbsListView.java:102)
	at android.widget.AbsListView.lab$rebuild(AbsListView.java:93)
	at android.widget.ListView.lab$rebuild(ListView.java:84)
	at android.widget.AbsListView.setAdapter(AbsListView.java:64)
	at com.hughes.android.dictionary.DictionaryManagerActivity.w(Unknown Source)
	at zc.onCheckedChanged(Unknown Source)
	at android.widget.CompoundButton.setChecked(CompoundButton.java:58)
	at android.widget.ToggleButton.setChecked(ToggleButton.java:21)
	at com.hughes.android.dictionary.DictionaryManagerActivity.onResume(Unknown Source)
	at android.app.Activity.performResume(Activity.java:99)
	at android.app.Activity.performCreate(Activity.java:86)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for de.reimardoeffinger.quickdic
```
