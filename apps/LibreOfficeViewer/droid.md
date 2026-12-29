# Android-lite: LibreOfficeViewer

android.jar: /tmp/android-34.jar
assets: 80 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.3M
dex2jar: 2 dex files -> 10962 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 898 shared return tails copied onto their paths in 690 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 266 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 10962 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 23; native methods with no stand-in: 54
compat: 19 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 99.5% (72324 of 72674 framework uses), 48 missing classes, 158 missing members
type limit: already in MobiVM's compiler
sootcheck: 11606 classes, 68216 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.graphics.RegionIterator (9)
- android.location.GpsSatellite (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.AppComponentFactory (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.print.PrintDocumentInfo$Builder (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.icu.text.DateTimePatternGenerator (2)
verify: 0 of 68216 app methods have code the JVM cannot map
lx: translated and assembled on Linux (452M for both iPhone and Simulator)
autostub: 65 classes generated (52 overrides inherited from the runtime), 155 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 137
timed out: the main thread's stack at 150 s
[13.369s] Safepoint "ICBufferFull", Time since last: 318229452 ns, Reaching safepoint: 3985 ns, Cleanup: 52106 ns, At safepoint: 1712 ns, Total: 57803 ns
[14.416s] Safepoint "Cleanup", Time since last: 1047758560 ns, Reaching safepoint: 6360 ns, Cleanup: 32193 ns, At safepoint: 2441 ns, Total: 40994 ns
[15.417s] Safepoint "Cleanup", Time since last: 1000114060 ns, Reaching safepoint: 6256 ns, Cleanup: 36802 ns, At safepoint: 2728 ns, Total: 45786 ns
[16.417s] Safepoint "Cleanup", Time since last: 1000108261 ns, Reaching safepoint: 5801 ns, Cleanup: 11512 ns, At safepoint: 2192 ns, Total: 19505 ns
[17.417s] Safepoint "Cleanup", Time since last: 1000107181 ns, Reaching safepoint: 6769 ns, Cleanup: 9672 ns, At safepoint: 3264 ns, Total: 19705 ns
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.query null://null
- ContentResolver.query file://

## Exploring (taps on the app's screens)
- tap 'LibreOffice Viewer' -> nothing changed
- tap 'All files' -> nothing changed
- tap 'SELECT FILE TO OPEN' -> opened LibreOfficeMainActivity
- tap 'Recent files' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 32 views measured
- one-view relayout: 0.27 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 1.1 ms, worst 1.4 ms over 4 taps
- frame rate after taps: 58.3 fps (10 of 360 frames dropped)

## Notes (system actions)
- Files picker [application/vnd.oasis.opendocument.text, application/vnd.oasis.opendocument.graphics, application/vnd.oasis.opendocument.presentation, application/vnd.oasis.opendocument.spreadsheet, application/vnd.oasis.opendocument.text-flat-xml, application/vnd.oasis.opendocument.graphics-flat-xml, application/vnd.oasis.opendocument.presentation-flat-xml, application/vnd.oasis.opendocument.spreadsheet-flat-xml, application/vnd.oasis.opendocument.text-template, application/vnd.oasis.opendocument.spreadsheet-template, application/vnd.oasis.opendocument.graphics-template, application/vnd.oasis.opendocument.presentation-template, application/rtf, text/rtf, application/msword, application/vnd.ms-powerpoint, application/vnd.ms-excel, application/vnd.visio, application/vnd.visio2013, application/vnd.visio.xml, application/x-mspublisher, application/vnd.openxmlformats-officedocument.spreadsheetml.sheet, application/vnd.openxmlformats-officedocument.presentationml.presentation, application/vnd.openxmlformats-officedocument.presentationml.slideshow, application/vnd.openxmlformats-officedocument.wordprocessingml.document, application/vnd.openxmlformats-officedocument.wordprocessingml.template, application/vnd.openxmlformats-officedocument.spreadsheetml.template, application/vnd.openxmlformats-officedocument.presentationml.template, text/csv, text/comma-separated-values, application/vnd.ms-works, application/vnd.apple.keynote, application/x-abiword, application/x-pagemaker, image/x-emf, image/x-svm, image/x-wmf, image/svg+xml]: picked test.txt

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
headless: Files picker [application/vnd.oasis.opendocument.text, application/vnd.oasis.opendocument.graphics, application/vnd.oasis.opendocument.presentation, application/vnd.oasis.opendocument.spreadsheet, application/vnd.oasis.opendocument.text-flat-xml, application/vnd.oasis.opendocument.graphics-flat-xml, application/vnd.oasis.opendocument.presentation-flat-xml, application/vnd.oasis.opendocument.spreadsheet-flat-xml, application/vnd.oasis.opendocument.text-template, application/vnd.oasis.opendocument.spreadsheet-template, application/vnd.oasis.opendocument.graphics-template, application/vnd.oasis.opendocument.presentation-template, application/rtf, text/rtf, application/msword, application/vnd.ms-powerpoint, application/vnd.ms-excel, application/vnd.visio, application/vnd.visio2013, application/vnd.visio.xml, application/x-mspublisher, application/vnd.openxmlformats-officedocument.spreadsheetml.sheet, application/vnd.openxmlformats-officedocument.presentationml.presentation, application/vnd.openxmlformats-officedocument.presentationml.slideshow, application/vnd.openxmlformats-officedocument.wordprocessingml.document, application/vnd.openxmlformats-officedocument.wordprocessingml.template, application/vnd.openxmlformats-officedocument.spreadsheetml.template, application/vnd.openxmlformats-officedocument.presentationml.template, text/csv, text/comma-separated-values, application/vnd.ms-works, application/vnd.apple.keynote, application/x-abiword, application/x-pagemaker, image/x-emf, image/x-svm, image/x-wmf, image/svg+xml]: picked test.txt
droid-missing: ContentResolver.query file://
W/LibreOfficeMainActivity: onCreate..
V/LibreOfficeMainActivity: Success copying unpack/etc/fonts/fonts.conf to /tmp/wide/LibreOfficeViewer/out/headless/data/etc/fonts/fonts.conf bytes: 1868
V/LibreOfficeMainActivity: Success copying unpack/program/offapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/offapi.rdb bytes: 683824
V/LibreOfficeMainActivity: Success copying unpack/program/oovbaapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/oovbaapi.rdb bytes: 355439
V/LibreOfficeMainActivity: Success copying unpack/program/sofficerc to /tmp/wide/LibreOfficeViewer/out/headless/data/program/sofficerc bytes: 147
V/LibreOfficeMainActivity: Success copying unpack/program/udkapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/udkapi.rdb bytes: 57693
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Bold.ttf bytes: 58892
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-BoldItalic.ttf bytes: 61828
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Italic.ttf bytes: 61860
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Regular.ttf bytes: 58964

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query null://null (1)
- ContentResolver.query file:// (1)
