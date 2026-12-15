# Android-lite: AnyMemo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: 3 dex files -> 18028 classes
ctorfix: 24 interface-method calls fixed in 24 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 18020 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 70 missing methods rewritten, 8 without helper, 18 classes absent from the rt
java resources: 97 files from the APK added to app.jar
coverage: 99.2% (83581 of 84220 framework uses), 82 missing classes, 195 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (47)
- android.transition.TransitionSet (19)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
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
- android.text.PrecomputedText (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.view.ContentInfo (6)
- android.view.inspector.PropertyMapper (6)
verify: 0 of 124851 app methods have code the JVM cannot map
autostub: 114 classes generated (89 overrides inherited from the runtime), 197 members added, 0 filled in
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
- full relayout: 1.1 ms, 101 views measured
- one-view relayout: 0.39 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.gesture.GestureOverlayView.<init>
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
droid-missing: android.gesture.GestureOverlayView.addOnGesturePerformedListener()
V/LoaderManager: initLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{59fc684e #0 : SettingLoader{5ae81e1}}
V/LoaderManager: restartLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
V/LoaderManager:   Created new loader LoaderInfo{54709809 #1 : CardTTSUtilLoader{2a2da905}}
V/LoaderManager: initLoader in LoaderManager{1b0a7baf in StudyActivity{770d4269}}: args=null
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.

## Not covered yet: Android parts the app called while running (calls)
- android.gesture.GestureOverlayView.addOnGesturePerformedListener() (2)
- android.gesture.GestureOverlayView.<init> (2)
