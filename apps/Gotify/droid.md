# Android-lite: Gotify

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 9749 classes
ctorfix: 112 interface-method calls fixed in 46 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 313 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9749 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 41 missing methods rewritten, 3 without helper, 15 classes absent from the rt
java resources: 83 files from the APK added to app.jar
coverage: 98.9% (69107 of 69898 framework uses), 70 missing classes, 183 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.transition.Transition (42)
- android.transition.TransitionSet (22)
- android.print.PrintAttributes$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.text.PrecomputedText (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.ContentInfo (6)
- android.graphics.RegionIterator (5)
verify: 0 of 73051 app methods have code the JVM cannot map
autostub: 95 classes generated (80 overrides inherited from the runtime), 184 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 3 (java.lang.management.ManagementFactory, java.lang.management.RuntimeMXBean, java.lang.ProcessHandle)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'LOGS' -> opened LogsActivity
- tap 'CHECK URL' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 21 views measured
- one-view relayout: 0.76 ms, 19 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.github.gotify density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/GotifyApplication: GotifyApplication: onCreate
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/InitializationActivity: Entering InitializationActivity
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/LoginActivity: Entering LoginActivity
D/ProfileInstaller: Installing profile for com.github.gotify
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/LogsActivity: Entering LogsActivity
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
