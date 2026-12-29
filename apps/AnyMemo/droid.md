# Android-lite: AnyMemo

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 18028 classes
ctorfix: 24 interface-method calls fixed in 24 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1805 shared return tails copied onto their paths in 1443 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 418 new arrays given a slot of their own
ctorfix: 6 constructors put back in 6 classes
app classes: 18019 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 70 missing methods rewritten, 8 without helper, 18 classes absent from the rt
java resources: 97 files from the APK added to app.jar
coverage: 99.5% (83756 of 84216 framework uses), 59 missing classes, 170 missing members
type limit: already in MobiVM's compiler
sootcheck: 18663 classes, 124801 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.content.Loader (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.content.AsyncTaskLoader (7)
- android.graphics.pdf.PdfDocument (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.location.GpsStatus (4)
verify: 0 of 124850 app methods have code the JVM cannot map
autostub: 81 classes generated (72 overrides inherited from the runtime), 172 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 2 (javax.inject.Provider, java.util.stream.Stream)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 4 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.gesture.GestureOverlayView.<init>
- android.gesture.GestureOverlayView.addOnGesturePerformedListener()

## Exploring (taps on the app's screens)
- tap 'AnyMemo' -> opened a dialog
- tap 'french-body-parts.db' -> opened StudyActivity
- tap 'Total:28 New:28 Rev:0' -> opened StudyActivity
- tap 'MORE' -> opened a dialog
- tap 'Recent' -> nothing changed
- tap 'Open' -> the screen changed
- tap '..' -> the screen changed
- tap 'Misc' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 101 views measured
- one-view relayout: 0.27 ms, 17 views measured

## Speed on the bench (taps)
- tap response: median 8.2 ms, worst 42.2 ms over 8 taps
- frame rate after taps: 59.8 fps (2 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.liberty.android.fantastischmemo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: 1 widget provider(s) drawing their iPhone widgets
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 58 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 25 ms
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid: widget org_liberty_android_fantastischmemo_widget_AnyMemoWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo

## Not covered yet: Android parts the app called while running (calls)
- android.gesture.GestureOverlayView.addOnGesturePerformedListener() (1)
- android.gesture.GestureOverlayView.<init> (1)
- android. (1)
