# Android-lite: TimeTracker

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 12731 classes
ctorfix: 47 interface-method calls fixed in 27 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 19 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3392 shared return tails copied onto their paths in 1299 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 186 with too small a max stack, 168 new arrays given a slot of their own
ctorfix: 21 constructors put back in 20 classes
app classes: 12730 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 21 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 86 files from the APK added to app.jar
coverage: 99.8% (51831 of 51931 framework uses), 13 missing classes, 73 missing members
type limit: already in MobiVM's compiler
sootcheck: 13374 classes, 70526 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.icu.text.DateTimePatternGenerator (4)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.database.AbstractWindowedCursor (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.icu.text.DateFormatSymbols (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.MediaDrm (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.view.textclassifier.TextClassificationManager (1)
- android.view.textclassifier.TextClassifier (1)

## Missing methods and fields in classes the runtime has (uses)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.view.ViewParent.requestSendAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z (2)
- android.view.inputmethod.EditorInfo.contentMimeTypes:[Ljava/lang/String; (2)
- android.widget.LinearLayout.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (2)
verify: 0 of 70526 app methods have code the JVM cannot map
autostub: 19 classes generated (44 overrides inherited from the runtime), 71 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (javax.inject.Provider)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Timers' -> nothing changed
- tap 'Statistics' -> the screen changed
- tap 'Settings' -> the screen changed
- tap 'Pomodoro' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 5.4 ms, 362 views measured
- one-view relayout: 0.65 ms, 26 views measured

## Speed on the bench (taps)
- tap response: median 6.2 ms, worst 33.8 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.razeeman.util.simpletimetracker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid: 5 widget provider(s) drawing their iPhone widgets
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-large drawn 1092x1146 px, 0 place(s) to tap, in 73 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-small drawn 510x510 px, 1 place(s) to tap, in 7 ms
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-medium drawn 1092x510 px, 0 place(s) to tap, in 17 ms
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 15 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-medium drawn 1092x510 px, 2 place(s) to tap, in 14 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-small drawn 510x510 px, 2 place(s) to tap, in 9 ms
droid: widget com_example_util_simpletimetracker_feature_widget_statistics_WidgetStatisticsChartProvider-large drawn 1092x1146 px, 2 place(s) to tap, in 45 ms
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-small drawn 510x510 px, 1 place(s) to tap, in 14 ms
droid: widget com_example_util_simpletimetracker_feature_widget_universal_WidgetUniversalProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 40 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-small drawn 510x510 px, 1 place(s) to tap, in 11 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 12 ms
droid: widget com_example_util_simpletimetracker_feature_widget_single_WidgetSingleProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 28 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget com_example_util_simpletimetracker_feature_widget_quickSettings_WidgetQuickSettingsProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 29 ms
droid: widget com_example_util_simpletimetracker_feature_widget_grid_WidgetGridProvider-small drawn 510x510 px, 0 place(s) to tap, in 7 ms
D/ProfileInstaller: Installing profile for com.razeeman.util.simpletimetracker
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
