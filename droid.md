# Android-lite: PFDicer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 2159 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 2159 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 2 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 98.6% (34651 of 35134 framework uses), 28 missing classes, 274 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.location.Location (8)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.view.KeyCharacterMap (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.util.JsonReader (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputContentInfo (5)
- android.app.AppOpsManager (4)
- android.location.LocationManager (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.ContentInfo (3)
- android.app.ApplicationExitInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.system.Os (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.system.OsConstants (1)
- android.system.StructStat (1)
- android.text.method.MetaKeyKeyListener (1)
autostub: 65 classes generated (72 overrides inherited from the runtime), 246 members added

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
- android.widget.GridLayout.<init>
- android.widget.GridLayout.setColumnCount()
- android.widget.GridLayout.onLayout()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 15 views measured
- one-view relayout: 0.05 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlydicer density 3.0 screen 1170x2289
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/Saving setting: key: IsFirstTimeLaunch, value: false
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.GridLayout.<init>
droid-missing: android.widget.GridLayout.setColumnCount()
droid-missing: android.widget.GridLayout.onLayout()
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.GridLayout.setColumnCount() (2)
- android.widget.GridLayout.onLayout() (2)
- android.widget.GridLayout.<init> (2)
