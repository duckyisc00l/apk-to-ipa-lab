# Android-lite: Gotify

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
dex2jar: 2 dex files -> 9749 classes
ctorfix: 112 interface-method calls fixed in 46 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 313 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 9749 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 20 missing methods rewritten, 20 without helper, 40 classes absent from the rt
java resources: 83 files from the APK added to app.jar
coverage: 97.9% (68460 of 69902 framework uses), 102 missing classes, 467 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (107)
- android.view.inspector.PropertyMapper (103)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (23)
- android.transition.TransitionSet (22)
- android.widget.TabHost (19)
- android.print.PrintAttributes$Builder (17)
- android.view.inspector.InspectionCompanion$UninitializedPropertyMapException (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.app.ActivityOptions (14)
- android.view.ContentInfo$Builder (14)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.system.Os (9)
- android.view.FrameMetrics (9)
autostub: 147 classes generated (118 overrides inherited from the runtime), 354 members added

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
- full relayout: 1.2 ms, 21 views measured
- one-view relayout: 1.28 ms, 19 views measured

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
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
