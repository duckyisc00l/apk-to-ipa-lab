# Android-lite: PFNotes

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 9666 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9666 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 10 missing methods rewritten, 6 without helper, 19 classes absent from the rt
java resources: 79 files from the APK added to app.jar
coverage: 98.4% (73285 of 74473 framework uses), 111 missing classes, 438 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (24)
- android.transition.TransitionSet (22)
- android.widget.TabHost (19)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.app.ActivityOptions (13)
- android.app.DatePickerDialog (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.widget.TimePicker (12)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.widget.DatePicker (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.media.MediaRecorder (9)
- android.view.FrameMetrics (9)
autostub: 172 classes generated (166 overrides inherited from the runtime), 359 members added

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

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 25 views measured
- one-view relayout: 0.14 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.secuso.privacyfriendlynotes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
