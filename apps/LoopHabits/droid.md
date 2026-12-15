# Android-lite: LoopHabits

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
dex2jar: 1 dex files -> 6153 classes
ctorfix: 7 interface-method calls fixed in 5 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 152 with too small a max stack
ctorfix: 1 constructors put back in 1 classes
app classes: 6150 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 26 missing methods rewritten, 0 without helper, 11 classes absent from the rt
java resources: 237 files from the APK added to app.jar
coverage: 99.6% (36517 of 36675 framework uses), 16 missing classes, 77 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (20)
- android.transition.TransitionSet (17)
- android.app.AppComponentFactory (6)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.transition.Transition$EpicenterCallback (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.TransitionManager (1)
- android.view.RoundedCorner (1)
- android.view.SoundEffectConstants (1)
- android.widget.RemoteViewsService (1)

## Missing methods and fields in classes the runtime has (uses)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)
- android.widget.RemoteViews.<init>(Landroid/widget/RemoteViews;Landroid/widget/RemoteViews;)V (3)
- android.app.Activity.requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions; (2)
- android.content.pm.ResolveInfo.specificIndex:I (2)
verify: 0 of 47695 app methods have code the JVM cannot map
autostub: 29 classes generated (46 overrides inherited from the runtime), 77 members added, 0 filled in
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
- full relayout: 1.6 ms, 26 views measured
- one-view relayout: 0.86 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/IntentScheduler: timestamp=1797379200000 now=1797348666876
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/MidnightTimer: Scheduling refresh for 30533943 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /tmp/wide/LoopHabits/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-15 153107.db
I/MidnightTimer: Pausing timer
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
D/ProfileInstaller: Installing profile for org.isoron.uhabits
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBaseFragm: Slide Welcome has been deselected.
D/Log: AppIntroBaseFragm: Slide Create some new habits has been selected.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
D/Log: AppIntroBase: Change request will be allowed.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
