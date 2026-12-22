# Android-lite: SDMaidSE

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 14 files in the APK, 0 under names that start with a dot
own APK kept for native code: 13M
dex2jar: 2 dex files -> 11559 classes
ctorfix: 1076 interface-method calls fixed in 122 classes
ctorfix: static initialiser taken out of 1 annotation types (3 reads of their fields redirected)
ctorfix: 1760 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 14931 shared return tails copied onto their paths in 2040 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 657 with too small a max stack, 682 new arrays given a slot of their own
ctorfix: 1764 constructors put back in 1755 classes
app classes: 11692 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 40 missing methods rewritten, 5 without helper, 1 classes absent from the rt
java resources: 141 files from the APK added to app.jar
coverage: 97.8% (22461 of 22960 framework uses), 73 missing classes, 86 missing members
type limit: already in MobiVM's compiler
sootcheck: 12336 classes, 51683 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.Gainmap (30)
- android.media.metrics.MediaItemInfo$Builder (28)
- android.accessibilityservice.AccessibilityService (23)
- android.media.metrics.EditingEndedEvent$Builder (23)
- android.accessibilityservice.AccessibilityServiceInfo (20)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ApplicationExitInfo (11)
- android.content.pm.SharedLibraryInfo (11)
- android.widget.Magnifier (10)
- android.media.MediaMuxer (9)
- android.app.RemoteAction (8)
- android.icu.text.MeasureFormat$FormatWidth (7)
- android.icu.util.MeasureUnit (7)
- android.widget.Magnifier$Builder (7)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.app.UiAutomation (5)
- android.graphics.pdf.PdfRenderer$Page (5)
verify: 0 of 51683 app methods have code the JVM cannot map
lx: translated and assembled on Linux (488K for both iPhone and Simulator)
autostub: 101 classes generated (91 overrides inherited from the runtime), 93 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## Exploring (taps on the app's screens)
- tap 'Welcome' -> nothing changed
- tap 'SD Maid SE manages files, apps' -> nothing changed
- tap 'Gain storage space by cleaning' -> nothing changed
- tap 'Continue' -> the screen changed
- tap 'SD Maid has no ads and does no' -> nothing changed
- tap 'data.' -> nothing changed
- tap 'let you know if a newer versio' -> the screen changed
- tap 'available.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.09 ms, 6 views measured

## Speed on the bench (taps)
- tap response: median 16.4 ms, worst 85.8 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/WM-SystemJobScheduler: Scheduling work ID ce01deb4-7452-462e-ab65-7dfa5414ba81Job ID 0
D/WM-GreedyScheduler: Starting work for ce01deb4-7452-462e-ab65-7dfa5414ba81
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=ce01deb4-7452-462e-ab65-7dfa5414ba81, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 4fd23cd5-b43f-4779-8daa-2a9781c77a1aJob ID 1
D/WM-GreedyScheduler: Starting work for 4fd23cd5-b43f-4779-8daa-2a9781c77a1a
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=4fd23cd5-b43f-4779-8daa-2a9781c77a1a, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID a6d4df9f-f6dd-4fe1-a82a-7bd50ec59f60Job ID 2
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
D/WM-SystemJobScheduler: Scheduling work ID 17c42776-3a8c-4dc5-a596-31540f239540Job ID 3
D/WM-GreedyScheduler: Starting work for 17c42776-3a8c-4dc5-a596-31540f239540
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=17c42776-3a8c-4dc5-a596-31540f239540, generation=0)
D/WM-SystemJobScheduler: Scheduling work ID 6c711db5-362f-41a1-8853-caa298402904Job ID 4
D/WM-GreedyScheduler: Starting work for 6c711db5-362f-41a1-8853-caa298402904
D/WM-Processor: Processor: processing WorkGenerationalId(workSpecId=6c711db5-362f-41a1-8853-caa298402904, generation=0)

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
