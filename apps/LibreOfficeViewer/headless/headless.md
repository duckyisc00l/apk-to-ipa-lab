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
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Bold.ttf bytes: 58892
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-BoldItalic.ttf bytes: 61828
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Italic.ttf bytes: 61860
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Caladea-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Caladea-Regular.ttf bytes: 58964
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Bold.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Bold.ttf bytes: 690516
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-BoldItalic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-BoldItalic.ttf bytes: 816716
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Italic.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Italic.ttf bytes: 623416
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/Carlito-Regular.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/Carlito-Regular.ttf bytes: 635996
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBasB.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBasB.ttf bytes: 266840
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBasBI.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBasBI.ttf bytes: 245852
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBasI.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBasI.ttf bytes: 258680
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBasR.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBasR.ttf bytes: 264216
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBkBasB.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBkBasB.ttf bytes: 267024
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBkBasBI.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBkBasBI.ttf bytes: 245096
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBkBasI.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBkBasI.ttf bytes: 261328
V/LibreOfficeMainActivity: Success copying unpack/user/fonts/GenBkBasR.ttf to /tmp/wide/LibreOfficeViewer/out/headless/data/user/fonts/GenBkBasR.ttf bytes: 267604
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
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid-crash: start org.libreoffice.LibreOfficeMainActivity: java.lang.UnsatisfiedLinkError: no nspr4 in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.libreoffice.kit.NativeLibLoader.load(Unknown Source)
	at org.libreoffice.kit.LibreOfficeKit.<clinit>(Unknown Source)
	at org.libreoffice.TileProviderFactory.initialize(Unknown Source)
	at org.libreoffice.LOKitThread.<init>(Unknown Source)
	at org.libreoffice.LibreOfficeMainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:89)

W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
droid-crash: layout: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null
	at org.mozilla.gecko.gfx.LayerView.onLayout(Unknown Source)
	at android.view.View.layout(View.java:792)
	at android.widget.RelativeLayout.onLayout(RelativeLayout.java:159)
	at android.view.View.layout(View.java:792)
	at android.widget.RelativeLayout.onLayout(RelativeLayout.java:159)
	at android.view.View.layout(View.java:792)
	at android.widget.LinearLayout.onLayout(LinearLayout.java:216)
	at android.view.View.layout(View.java:792)
	at androidx.coordinatorlayout.widget.CoordinatorLayout.layoutChild(Unknown Source)
	at androidx.coordinatorlayout.widget.CoordinatorLayout.onLayoutChild(Unknown Source)
	at androidx.coordinatorlayout.widget.CoordinatorLayout.onLayout(Unknown Source)
	at android.view.View.layout(View.java:792)
	at androidx.drawerlayout.widget.DrawerLayout.onLayout(Unknown Source)
	at android.view.View.layout(View.java:792)
	at android.widget.FrameLayout.onLayout(FrameLayout.java:87)
	at android.view.View.layout(View.java:792)
	at android.widget.LinearLayout.onLayout(LinearLayout.java:216)
	at android.view.View.layout(View.java:792)
	at android.widget.FrameLayout.onLayout(FrameLayout.java:87)
	at android.view.View.layout(View.java:792)
	at android.widget.LinearLayout.onLayout(LinearLayout.java:216)
	at android.view.View.layout(View.java:792)
	at android.widget.FrameLayout.onLayout(FrameLayout.java:87)
	at android.view.View.layout(View.java:792)
	at android.widget.FrameLayout.onLayout(FrameLayout.java:87)
	at android.view.View.layout(View.java:792)
	at lab.droid.Droid.layoutNow0(Droid.java:344)
	at lab.droid.Droid.layoutNow(Droid.java:323)
	at lab.droid.Frames.frame(Frames.java:66)
	at lab.droid.Droid.create(Droid.java:218)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:89)

droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
droid-crash: Handler: java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null
	at org.libreoffice.LibreOfficeMainActivity$12.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:89)

droid-crash: Handler (again, x2): java.lang.NullPointerException: Cannot invoke "com.google.android.material.bottomsheet.BottomSheetBehavior.setState(int)" because "this.this$0.bottomToolbarSheetBehavior" is null
droid: SurfaceView 1170x2121 attached, 1 callbacks: surface created
droid-crash: frame: java.lang.NullPointerException: Cannot invoke "org.mozilla.gecko.gfx.GeckoLayerClient.setViewportSize(org.mozilla.gecko.gfx.FloatSize, boolean)" because "this.mLayerClient" is null
	at org.mozilla.gecko.gfx.LayerView.onSizeChanged(Unknown Source)
	at org.mozilla.gecko.gfx.LayerView._$$Nest$monSizeChanged(Unknown Source)
	at org.mozilla.gecko.gfx.LayerView$SurfaceListener.surfaceChanged(Unknown Source)
	at android.view.SurfaceView.lab$update(SurfaceView.java:79)
	at android.view.SurfaceView.access$200(SurfaceView.java:19)
	at android.view.SurfaceView$1.run(SurfaceView.java:73)
	at lab.droid.Frames.frame(Frames.java:58)
	at lab.droid.Frames$1.run(Frames.java:46)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.explore(Main.java:225)
	at lab.droid.headless.Main.main(Main.java:89)

D/LibreOfficeUIActivity: onResume
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
```
