# Android-lite: Solitaire

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 1279 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 1279 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 98.7% (46337 of 46939 framework uses), 37 missing classes, 75 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.preference.DialogPreference (114)
- android.preference.PreferenceFragment (105)
- android.preference.PreferenceActivity (75)
- android.preference.CheckBoxPreference (23)
- android.widget.TableRow (23)
- android.transition.TransitionSet (20)
- android.media.SoundPool (19)
- android.app.SearchableInfo (17)
- android.transition.Transition (16)
- android.support.v7.widget.at (9)
- android.widget.TableLayout (7)
- android.preference.ListPreference (6)
- android.preference.Preference (6)
- android.view.KeyCharacterMap$KeyData (6)
- android.support.v7.widget.SearchView$SearchAutoComplete (4)
- android.support.v7.widget.am (4)
- android.view.KeyCharacterMap (4)
- android.widget.TableRow$LayoutParams (4)
- android.media.SoundPool$Builder (3)
- android.support.v4.widget.NestedScrollView (3)
- android.support.v7.widget.ay (3)
- android.app.AppOpsManager (2)
autostub: 32 classes generated (57 overrides inherited from the runtime), 69 members added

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
- android.widget.TableLayout.<init>
- android.widget.TableRow.<init>
- android.widget.TableRow$LayoutParams.<init>
- drawing onto a bitmap decoded from an image

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 87 views measured
- one-view relayout: 0.06 ms, 24 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tobiasbielefeld.solitaire density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.widget.TableLayout.<init>
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: android.widget.TableRow.<init>
droid-missing: android.widget.TableRow$LayoutParams.<init>
droid-missing: drawing onto a bitmap decoded from an image
```

## Not covered yet: Android parts the app called while running (calls)
- drawing onto a bitmap decoded from an image (2)
- android.widget.TableRow.<init> (2)
- android.widget.TableRow$LayoutParams.<init> (2)
- android.widget.TableLayout.<init> (2)
