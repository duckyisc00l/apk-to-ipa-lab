# Android-lite: ReadYou

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.4M
dex2jar: 2 dex files -> 16338 classes
ctorfix: 302 interface-method calls fixed in 114 classes
ctorfix: 4 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 2763 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 440 with too small a max stack
ctorfix: 2766 constructors put back in 2727 classes
app classes: 16584 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 26 missing methods rewritten, 3 without helper, 1 classes absent from the rt
java resources: 164 files from the APK added to app.jar
coverage: 99.0% (33881 of 34206 framework uses), 50 missing classes, 126 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.widget.Magnifier (10)
- android.app.RemoteAction (7)
- android.widget.Magnifier$Builder (7)
- android.security.KeyChain (6)
- android.text.Annotation (6)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.textclassifier.TextClassifier (5)
- android.widget.RemoteViews$RemoteCollectionItems$Builder (5)
- android.media.MediaDrm (4)
- android.text.PrecomputedText$Params (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.DeleteRangeGesture (3)
- android.view.inputmethod.SelectRangeGesture (3)
- android.view.textclassifier.TextClassification$Request$Builder (3)
- android.view.textclassifier.TextClassificationManager (3)
- android.view.textclassifier.TextLanguage (3)
- android.view.textclassifier.TextSelection (3)
verify: 0 of 68554 app methods have code the JVM cannot map
autostub: 74 classes generated (81 overrides inherited from the runtime), 132 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start me.ash.reader density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-PackageManagerHelper: Skipping component enablement for androidx.work.impl.background.systemalarm.RescheduleReceiver
I/RLog: onCreate: androidx.profileinstaller.ProfileInstallerInitializer$Result@7bd69e82
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 6f2aa2bc-6030-4f38-8654-9dff62069b29Job ID 0
D/WM-GreedyScheduler: Starting work for 6f2aa2bc-6030-4f38-8654-9dff62069b29
D/WM-SystemJobScheduler: Scheduling work ID 7d1755cf-273d-4e66-b4b1-5a282163fc80Job ID 1
D/WM-GreedyScheduler: Starting work for 7d1755cf-273d-4e66-b4b1-5a282163fc80
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6f2aa2bc-6030-4f38-8654-9dff62069b29, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 2ef547c4-91e3-457c-bb37-ca721f296f8bJob ID 2
D/WM-SystemJobScheduler: Scheduling work ID 62c4fb96-0a2a-4cbb-9ee9-f0a78d290aa6Job ID 3
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=7d1755cf-273d-4e66-b4b1-5a282163fc80, generation=0)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/RLog: parseDynamicColor: none
E/RLog: parseDynamicColor: Index: 1, Size: 1
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: t90
I/RLog: parseDynamicColor: p50
I/RLog: parseDynamicColor: n80
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: s90
I/RLog: parseDynamicColor: #2F2E41
I/RLog: parseDynamicColor: #A0616A
I/RLog: parseDynamicColor: s50

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
