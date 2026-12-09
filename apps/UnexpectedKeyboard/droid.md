# Android-lite: UnexpectedKeyboard

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 448 classes
ctorfix: 88 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 88 constructors put back in 85 classes
app classes: 470 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 10
compat: 1 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 27 files from the APK added to app.jar
coverage: 90.9% (1688 of 1858 framework uses), 14 missing classes, 20 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.Preference (55)
- android.inputmethodservice.InputMethodService (31)
- android.preference.PreferenceActivity (12)
- android.view.inputmethod.InputMethodInfo (10)
- android.preference.PreferenceGroup (8)
- android.util.LogPrinter (8)
- android.view.inputmethod.InputMethodSubtype (7)
- android.preference.CheckBoxPreference (3)
- android.preference.DialogPreference (2)
- android.view.KeyCharacterMap (2)
- android.view.inputmethod.ExtractedTextRequest (2)
- android.view.inputmethod.SurroundingText (2)
- android.app.AppComponentFactory (1)
- android.preference.PreferenceCategory (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.inputmethod.InputConnection.setSelection(II)Z (3)
- android.preference.PreferenceManager.getSharedPreferences()Landroid/content/SharedPreferences; (2)
- android.text.TextUtils.CHAR_SEQUENCE_CREATOR:Landroid/os/Parcelable$Creator; (2)
- android.text.TextUtils.writeToParcel(Ljava/lang/CharSequence;Landroid/os/Parcel;I)V (2)
- android.view.inputmethod.InputMethodManager.getEnabledInputMethodSubtypeList(Landroid/view/inputmethod/InputMethodInfo;Z)Ljava/util/List; (2)
- android.view.KeyEvent.isModifierKey(I)Z (1)
autostub: 19 classes generated (33 overrides inherited from the runtime), 20 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 27 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start juloo.keyboard2 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ProfileInstaller: Installing profile for juloo.keyboard2
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
