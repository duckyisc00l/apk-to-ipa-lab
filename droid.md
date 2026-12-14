# Android-lite: Antimine

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4181 classes
libGDX natives: libgdx.so (iOS libraries 1.12.1 linked in the iPhone build)
ctorfix: 3 interface-method calls fixed in 2 classes
ctorfix: 292 constructors put back in 283 classes
app classes: 4181 (dropped 0 that the runtime provides)
compat: 11 missing methods rewritten, 1 without helper, 5 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 97.3% (47152 of 48478 framework uses), 96 missing classes, 384 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (184)
- android.widget.AutoCompleteTextView (86)
- android.view.accessibility.AccessibilityRecord (42)
- android.transition.Transition (39)
- android.app.SearchableInfo (31)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (26)
- android.text.TextDirectionHeuristics (25)
- android.text.Selection (20)
- android.transition.TransitionSet (18)
- android.widget.MultiAutoCompleteTextView (18)
- android.text.StaticLayout$Builder (17)
- android.transition.TransitionValues (16)
- android.graphics.fonts.Font$Builder (13)
- android.view.FocusFinder (13)
- android.hardware.SensorEvent (11)
- android.graphics.Typeface$CustomFallbackBuilder (9)
- android.graphics.fonts.FontFamily$Builder (8)
- android.hardware.SensorManager (8)
- android.location.Location (8)
- android.text.StaticLayout (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.widget.HeaderViewListAdapter (7)
verify: 0 of 27406 app methods have code the JVM cannot map
autostub: 149 classes generated (149 overrides inherited from the runtime), 339 members added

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

## Notes (system actions)

## Log (last 200 lines)
```
droid: start dev.lucanlm.antimine density 3.0 screen 1170x2289
I/a: ACRA is enabled for dev.lucanlm.antimine, initializing...
W/AppLocalesStorageHelper: Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for dev.lucanlm.antimine
```
