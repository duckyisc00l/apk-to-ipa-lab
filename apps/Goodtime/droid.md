# Android-lite: Goodtime

android.jar: /tmp/android-34.jar
assets: 359 files in the APK, 0 under names that start with a dot
own APK kept for native code: 1.5M
dex2jar: 2 dex files -> 6620 classes
ctorfix: 180 interface-method calls fixed in 105 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1339 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 4966 shared return tails copied onto their paths in 1021 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 135 with too small a max stack, 223 new arrays given a slot of their own
ctorfix: 1342 constructors put back in 1334 classes
app classes: 6711 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 30 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 118 files from the APK added to app.jar
coverage: 98.1% (8998 of 9175 framework uses), 42 missing classes, 48 missing members
type limit: already in MobiVM's compiler
sootcheck: 7355 classes, 33968 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (12)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.widget.Magnifier$Builder (7)
- android.media.MediaDrm (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.icu.text.DateFormatSymbols (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.os.DropBoxManager$Entry (3)
- android.text.Annotation (3)
- android.view.RoundedCorner (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassifier (3)
- android.view.textclassifier.TextSelection (3)
- android.view.translation.ViewTranslationRequest$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.graphics.text.PositionedGlyphs (2)
- android.os.DropBoxManager (2)
- android.view.ScrollCaptureSession (2)
verify: 0 of 33968 app methods have code the JVM cannot map
lx: translated and assembled on Linux (508K for both iPhone and Simulator)
autostub: 51 classes generated (48 overrides inherited from the runtime), 49 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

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

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()
- android.app.PictureInPictureParams$Builder.setActions()
- android.app.PictureInPictureParams$Builder.setSourceRectHint()

## Exploring (taps on the app's screens)
- tap 'Stay Focused' -> nothing changed
- tap 'Boost productivity with timed' -> nothing changed
- tap 'Choose between a structured co' -> nothing changed
- tap 'flexible count-up timer.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.06 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 0.9 ms, worst 13.6 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.apps.adrcotfas.goodtime density 3.0 screen 1170x2289
I/e: ACRA is enabled for com.apps.adrcotfas.goodtime, initializing...
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/LocalAutoBackupManager: AutoBackupManager initialized
I/PurchaseManager: F-Droid build: enabling Pro (no billing backend)
I/TimerManager: new long break data: LongBreakData(streak=0, lastWorkEndTime=0)
I/TimerManager: new break budget: 0s
droid-missing: android.app.PictureInPictureParams$Builder.setAutoEnterEnabled()
droid-missing: android.app.PictureInPictureParams$Builder.setActions()
I/TimerManager: new timerProfile: DomainLabel(label=Label(name=PRODUCTIVITY_DEFAULT_LABEL, colorIndex=24, orderIndex=0, useDefaultTimeProfile=true, timerProfile=TimerProfile(name=null, isCountdown=true, workDuration=25, isBreakEnabled=true, breakDuration=5, isLongBreakEnabled=false, longBreakDuration=15, sessionsBeforeLongBreak=4, workBreakRatio=3), isArchived=false), profile=TimerProfile(name=null, isCountdown=true, workDuration=25, isBreakEnabled=true, breakDuration=5, isLongBreakEnabled=false, longBreakDuration=15, sessionsBeforeLongBreak=4, workBreakRatio=3))
droid-missing: android.app.PictureInPictureParams$Builder.setSourceRectHint()
I/LocalAutoBackupManager: Backup settings changed: autoBackupEnabled=false, path=
I/LocalAutoBackupManager: Auto backup canceled
I/LocalAutoBackupManager: Auto backup canceled
D/ProfileInstaller: Installing profile for com.apps.adrcotfas.goodtime
```

## Not covered yet: Android parts the app called while running (calls)
- android.app.PictureInPictureParams$Builder.setSourceRectHint() (2)
- android.app.PictureInPictureParams$Builder.setAutoEnterEnabled() (2)
- android.app.PictureInPictureParams$Builder.setActions() (2)
