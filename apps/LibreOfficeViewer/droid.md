# Android-lite: LibreOfficeViewer

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 88 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.0M
dex2jar: 2 dex files -> 10958 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 898 shared return tails copied onto their paths in 690 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 264 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
app classes: 10958 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 23; native methods with no stand-in: 54
compat: 19 missing methods rewritten, 0 without helper, 3 classes absent from the rt
java resources: 61 files from the APK added to app.jar
coverage: 99.5% (72293 of 72660 framework uses), 55 missing classes, 162 missing members
type limit: already in MobiVM's compiler
sootcheck: 11602 classes, 68210 methods read, 0 MobiVM can't read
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
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)
- android.icu.number.UnlocalizedNumberFormatter (3)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.app.GrammaticalInflectionManager (2)
- android.content.res.loader.ResourcesLoader (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
verify: 0 of 68210 app methods have code the JVM cannot map
lx: translated and assembled on Linux (436M for both iPhone and Simulator)
autostub: 75 classes generated (57 overrides inherited from the runtime), 159 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 1 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- ContentResolver.query null://null
- ContentResolver.query file://

## Exploring (taps on the app's screens)
- tap 'LibreOffice Viewer' -> nothing changed
- tap 'All files' -> nothing changed
- tap 'SELECT FILE TO OPEN' -> opened LibreOfficeMainActivity; error: droid-crash: start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- tap 'Recent files' -> nothing changed
- errors after taps: 5

## Errors after taps (first line of each)
- droid-crash: start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: layout: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null
- droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null
- droid-crash: Handler (again, x2): java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null
- droid-crash: frame: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 32 views measured
- one-view relayout: 0.22 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 1.0 ms over 4 taps
- frame rate after taps: 59.5 fps (3 of 360 frames dropped)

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
V/LibreOfficeMainActivity: Success copying unpack/program/offapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/offapi.rdb bytes: 684087
V/LibreOfficeMainActivity: Success copying unpack/program/oovbaapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/oovbaapi.rdb bytes: 355439
V/LibreOfficeMainActivity: Success copying unpack/program/sofficerc to /tmp/wide/LibreOfficeViewer/out/headless/data/program/sofficerc bytes: 147
V/LibreOfficeMainActivity: Success copying unpack/program/udkapi.rdb to /tmp/wide/LibreOfficeViewer/out/headless/data/program/udkapi.rdb bytes: 57693

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.query null://null (1)
- ContentResolver.query file:// (1)

## Errors the runtime caught (the app kept going)
- start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- layout: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null (2)
- frame: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null (2)
- Handler: java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null (2)
- Handler (again, x2): java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null (2)
