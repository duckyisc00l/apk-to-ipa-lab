# Android-lite: LoopHabits

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 6153 classes
ctorfix: 7 interface-method calls fixed in 5 classes
ctorfix: 1 methods with mixed-up value kinds repaired, 152 with too small a max stack
ctorfix: 1 constructors put back in 1 classes
app classes: 6150 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 6 without helper, 26 classes absent from the rt
java resources: 237 files from the APK added to app.jar
coverage: 98.8% (36234 of 36677 framework uses), 27 missing classes, 229 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (20)
- android.transition.TransitionSet (17)
- android.view.KeyCharacterMap (8)
- android.app.AppComponentFactory (6)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.InputConnectionWrapper (5)
- android.app.AppOpsManager (4)
- android.text.PrecomputedText$Params (4)
- android.text.format.Time (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.inputmethod.InputContentInfo (4)
- android.view.ContentInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.transition.Transition$EpicenterCallback (2)
- android.widget.TableRow$LayoutParams (2)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.Ringtone (1)
- android.media.RingtoneManager (1)
- android.text.method.MetaKeyKeyListener (1)
- android.transition.TransitionManager (1)
autostub: 43 classes generated (96 overrides inherited from the runtime), 229 members added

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
- android.content.Intent.parseIntent()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.3 ms, 26 views measured
- one-view relayout: 0.67 ms, 10 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.isoron.uhabits density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: android.content.Intent.parseIntent()
D/IntentScheduler: timestamp=1796860800000 now=1796841695527
D/ReminderScheduler: Scheduling all alarms
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/Log: AppIntroBaseFragm: Slide null has been selected.
I/MidnightTimer: Scheduling refresh for 19105283 ms from now
I/AutoBackup: Starting automatic backups...
I/DatabaseUtils: Writing: /tmp/wide/LoopHabits/out/headless/data/external/files/Backups/Loop Habits Backup 2026-12-09 184135.db
D/Log: AppIntroBaseFragm: Slide Welcome has been selected.
D/ProfileInstaller: Installing profile for org.isoron.uhabits
```

## Not covered yet: Android parts the app called while running (calls)
- android.content.Intent.parseIntent() (2)
