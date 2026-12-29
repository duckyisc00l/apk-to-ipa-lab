# Android-lite: LoopHabits

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6153 classes
ctorfix: 7 interface-method calls fixed in 5 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 868 shared return tails copied onto their paths in 737 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 151 with too small a max stack, 126 new arrays given a slot of their own
ctorfix: 1 constructors put back in 1 classes
app classes: 6149 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 26 missing methods rewritten, 0 without helper, 11 classes absent from the rt
java resources: 237 files from the APK added to app.jar
coverage: 99.8% (36591 of 36675 framework uses), 7 missing classes, 61 missing members
type limit: already in MobiVM's compiler
sootcheck: 6793 classes, 47694 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.AppComponentFactory (6)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
- android.content.res.Resources.parseBundleExtra(Ljava/lang/String;Landroid/util/AttributeSet;Landroid/os/Bundle;)V (2)
- android.graphics.Paint.isElegantTextHeight()Z (2)
- android.view.KeyEvent.getKeyData(Landroid/view/KeyCharacterMap$KeyData;)Z (2)
- android.widget.TextView.getTextClassifier()Landroid/view/textclassifier/TextClassifier; (2)
- android.widget.TextView.setTextClassifier(Landroid/view/textclassifier/TextClassifier;)V (2)
- android.app.Activity.isLaunchedFromBubble()Z (1)
- android.app.Activity.onMultiWindowModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.onPictureInPictureModeChanged(ZLandroid/content/res/Configuration;)V (1)
- android.app.Activity.setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Activity.setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
verify: 0 of 47694 app methods have code the JVM cannot map
autostub: 15 classes generated (39 overrides inherited from the runtime), 61 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.widget.AdapterViewAnimator.<init>
- android.widget.StackView.<init>
- android.widget.AdapterViewAnimator.setAdapter()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'graphics' -> nothing changed
- tap 'Create some new habits' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Track your progress' -> nothing changed
- tap 'Loop Habit Tracker helps you c' -> nothing changed
- tap 'good habits.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 26 views measured
- one-view relayout: 0.50 ms, 10 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 4.2 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/IntentScheduler: timestamp=1798588800000 now=1798540814862
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MidnightTimer: Scheduling refresh for 47985964 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /tmp/wide/LoopHabits/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-29 104015.db
I/MidnightTimer: Pausing timer
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
droid-missing: android.widget.AdapterViewAnimator.<init>
droid-missing: android.widget.StackView.<init>
droid-missing: android.widget.AdapterViewAnimator.setAdapter()
droid: widget org_isoron_uhabits_widgets_CheckmarkWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 39 ms
droid: widget org_isoron_uhabits_widgets_ScoreWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_HistoryWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_StreakWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 12 ms
droid: widget org_isoron_uhabits_widgets_TargetWidgetProvider-small drawn 510x510 px, 0 place(s) to tap, in 10 ms

## Not covered yet: Android parts the app called while running (calls)
- android.widget.StackView.<init> (2)
- android.widget.AdapterViewAnimator.setAdapter() (2)
- android.widget.AdapterViewAnimator.<init> (2)
