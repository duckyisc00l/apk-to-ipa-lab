# Android-lite: LibreOfficeViewer

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 10958 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 10958 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 23; native methods with no stand-in: 54
compat: 11 missing methods rewritten, 5 without helper, 17 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 98.4% (71518 of 72662 framework uses), 95 missing classes, 464 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (42)
- android.app.SearchableInfo (31)
- android.widget.TabHost (28)
- android.transition.TransitionSet (22)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.app.ActivityOptions (14)
- android.view.ContentInfo$Builder (14)
- android.provider.DocumentsContract (13)
- android.text.util.Linkify (10)
- android.view.WindowInsetsAnimationController (10)
- android.widget.TabHost$TabSpec (10)
- android.app.RemoteAction (9)
- android.graphics.RegionIterator (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.util.AtomicFile (8)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.text.PrecomputedText (7)
- android.view.inputmethod.InputConnectionWrapper (7)
autostub: 139 classes generated (101 overrides inherited from the runtime), 349 members added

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
- ContentResolver.query null://null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.0 ms, 32 views measured
- one-view relayout: 0.50 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.documentfoundation.libreoffice density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: ContentResolver.query null://null
D/LibreOfficeUIActivity: onResume
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
D/ProfileInstaller: Installing profile for org.documentfoundation.libreoffice
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query null://null (2)
