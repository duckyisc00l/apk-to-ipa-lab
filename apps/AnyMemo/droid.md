# Android-lite: AnyMemo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 18028 classes
ctorfix: 24 interface-method calls fixed in 24 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 6 constructors put back in 6 classes
app classes: 18021 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 50 missing methods rewritten, 26 without helper, 83 classes absent from the rt
java resources: 97 files from the APK added to app.jar
coverage: 98.4% (82846 of 84221 framework uses), 130 missing classes, 446 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (47)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (26)
- android.app.ActivityOptions (23)
- android.widget.TabHost (22)
- android.transition.TransitionSet (19)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.content.Loader (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.media.MediaRecorder (10)
- android.preference.PreferenceActivity (10)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.util.AtomicFile (8)
autostub: 194 classes generated (204 overrides inherited from the runtime), 416 members added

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
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.7 ms, 101 views measured
- one-view relayout: 0.24 ms, 17 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.liberty.android.fantastischmemo density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for first time for db: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
droid-missing: android.view.View.invalidateOutline()
V/AnyMemoDBOpenHelper: Old version2 new version: 5
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Call get AnyMemoDBOpenHelper for /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db again, return existing helper.
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 2
I/AnyMemoDBOpenHelperManager: Release AnyMemoDBOpenHelper: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db Ref count: 1
I/AnyMemoDBOpenHelperManager: All connection released. Close helper. DB: /tmp/wide/AnyMemo/out/headless/data/external/files/anymemo/french-body-parts.db
D/ProfileInstaller: Installing profile for org.liberty.android.fantastischmemo
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.invalidateOutline() (2)
