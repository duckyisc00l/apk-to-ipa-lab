SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.content.Context.moveSharedPreferencesFrom()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.<init>
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeIconResId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeNameResId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeId()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeLocale()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setLanguageTag()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeMode()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeExtraValue()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setIsAsciiCapable()
- android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.build()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.05 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start helium314.keyboard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/DeviceProtectedUtils: Device encrypted storage is empty, copying values from credential encrypted storage
droid-missing: android.content.Context.moveSharedPreferencesFrom()
I/FoldableUtils: foldable
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.<init>
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeIconResId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeNameResId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeId()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeLocale()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setLanguageTag()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeMode()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setSubtypeExtraValue()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.setIsAsciiCapable()
droid-missing: android.view.inputmethod.InputMethodSubtype$InputMethodSubtypeBuilder.build()
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local6>" is null
	at helium314.keyboard.latin.utils.KtxKt.getResourceSubtypes(Unknown Source)
	at helium314.keyboard.latin.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

I/InputAttributes: InputType.TYPE_NULL is specified
I/Settings: loadSettings
droid-crash: start helium314.keyboard.settings.SettingsActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local4>" is null
	at helium314.keyboard.latin.utils.SubtypeSettings.getDefaultEnabledSubtypes(Unknown Source)
	at helium314.keyboard.latin.utils.SubtypeSettings.getSelectedSubtype(Unknown Source)
	at helium314.keyboard.latin.settings.SettingsValues.<init>(Unknown Source)
	at helium314.keyboard.latin.settings.Settings.loadSettings(Unknown Source)
	at helium314.keyboard.settings.SettingsActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for helium314.keyboard
```
