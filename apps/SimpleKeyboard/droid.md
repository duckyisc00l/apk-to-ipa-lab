# Android-lite: SimpleKeyboard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 123 classes
ctorfix: 22 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 13 with too small a max stack
ctorfix: 22 constructors put back in 22 classes
app classes: 132 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 90.6% (2031 of 2241 framework uses), 16 missing classes, 17 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.inputmethodservice.InputMethodService (43)
- android.preference.PreferenceFragment (43)
- android.preference.Preference (39)
- android.preference.PreferenceGroup (17)
- android.preference.DialogPreference (10)
- android.view.inputmethod.InputMethodInfo (10)
- android.inputmethodservice.InputMethodService$Insets (6)
- android.util.PrintWriterPrinter (5)
- android.preference.PreferenceActivity (4)
- android.view.inputmethod.InputMethodSubtype (3)
- android.view.inputmethod.SurroundingText (3)
- android.preference.PreferenceCategory (2)
- android.preference.TwoStatePreference (2)
- android.app.ListActivity (1)
- android.content.RestrictionsManager (1)
- android.preference.SwitchPreference (1)

## Missing methods and fields in classes the runtime has (uses)
- android.widget.AbsSeekBar.getThumb()Landroid/graphics/drawable/Drawable; (3)
- android.view.inputmethod.InputMethodManager.shouldOfferSwitchingToNextInputMethod(Landroid/os/IBinder;)Z (2)
- android.preference.PreferenceManager.createPreferenceScreen(Landroid/content/Context;)Landroid/preference/PreferenceScreen; (1)
- android.preference.PreferenceManager.setStorageDeviceProtected()V (1)
autostub: 21 classes generated (41 overrides inherited from the runtime), 17 members added

## Linux test run (headless Android-lite)
exit 0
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

## Not covered yet: Android parts the app called while running (calls)
- android.preference.PreferenceActivity.<init> (2)
- android.app.ListActivity.getListView() (2)
- android.app.ListActivity.<init> (2)

## Errors the runtime caught (the app kept going)
- start rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity: java.lang.NullPointerException: Cannot invoke "android.view.View.getParent()" because the return value of "android.app.ListActivit (2)
