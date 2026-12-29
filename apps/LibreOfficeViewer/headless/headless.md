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
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Bold.ttf bytes: 690516
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-BoldItalic.ttf bytes: 816716
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Italic.ttf bytes: 623416
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Regular.ttf bytes: 635996
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationMono-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationMono-Bold.ttf bytes: 307996
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationMono-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationMono-BoldItalic.ttf bytes: 284068
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationMono-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationMono-Italic.ttf bytes: 281536
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationMono-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationMono-Regular.ttf bytes: 319508
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSans-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSans-Bold.ttf bytes: 414456
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSans-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSans-BoldItalic.ttf bytes: 408996
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSans-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSans-Italic.ttf bytes: 415816
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSans-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSans-Regular.ttf bytes: 410712
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSansNarrow-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSansNarrow-Bold.ttf bytes: 110260
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSansNarrow-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSansNarrow-BoldItalic.ttf bytes: 128476
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSansNarrow-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSansNarrow-Italic.ttf bytes: 132460
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSansNarrow-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSansNarrow-Regular.ttf bytes: 113036
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSerif-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSerif-Bold.ttf bytes: 370096
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSerif-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSerif-BoldItalic.ttf bytes: 376772
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSerif-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSerif-Italic.ttf bytes: 375632
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/LiberationSerif-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/LiberationSerif-Regular.ttf bytes: 393576
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/opens___.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/opens___.ttf bytes: 207992
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
E/org.mozilla.gecko.gfx.LayerView: ### Creating GL thread!
I/LibreOfficeKit: Initializing LibreOfficeKit, dataDir=/tmp/wide/LibreOfficeViewer/out/headless/data

I/LibreOfficeMainActivity: onStart..
I/LibreOfficeMainActivity: onResume..
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
I/LibreOfficeMainActivity: onPause..
I/LibreOfficeMainActivity: onStop..
I/LibreOfficeMainActivity: onDestroy..
droid: SurfaceView 1170x2121 not attached, 1 callbacks: surface not yet
D/LibreOfficeUIActivity: onResume
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid: SurfaceView surface held 2002 ms for the app's threads
droid: SurfaceView 1170x2121 not attached, 1 callbacks: surface not yet
```
