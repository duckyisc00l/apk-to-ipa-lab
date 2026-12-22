# Android-lite: OpenCamera

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
dex2jar: 2 dex files -> 5525 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 753 shared return tails copied onto their paths in 571 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 227 new arrays given a slot of their own
ctorfix: 9 constructors put back in 9 classes
app classes: 5517 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 98.8% (42597 of 43128 framework uses), 79 missing classes, 154 missing members
type limit: already in MobiVM's compiler
sootcheck: 6161 classes, 44734 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.media.MediaMuxer (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.bluetooth.BluetoothGatt (7)
- android.bluetooth.BluetoothGattCharacteristic (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.view.inspector.PropertyMapper (6)
verify: 0 of 44734 app methods have code the JVM cannot map
autostub: 111 classes generated (64 overrides inherited from the runtime), 151 members added, 0 filled in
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
- `explore 8` -> 8 taps, 3 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- intent com.android.camera.action.REVIEW content://media/external/images/media

## Exploring (taps on the app's screens)
- tap 'Take Photo' -> opened a dialog
- tap 'Switch to video mode' -> the screen changed
- tap 'Switch to photo mode' -> the screen changed
- tap 'Gallery' -> nothing changed
- tap 'Settings' -> the screen changed
- tap 'Popup settings' -> nothing changed
- tap 'Timer' -> opened a dialog
- tap 'Off' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 30 views measured
- one-view relayout: 0.07 ms, 7 views measured

## Speed on the bench (taps)
- tap response: median 5.3 ms, worst 17.1 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /tmp/wide/OpenCamera/out/work/bundle/res/raw/mybeep.ogg
audio: player /tmp/wide/OpenCamera/out/work/bundle/res/raw/mybeep_hi.ogg
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
av: camera 0 opened (test pattern)
camera: camera 0 (test pattern) opened (old camera API)
av: video writer /tmp/probe.mp4 30 fps, turned 0
camera: preview 1440x1080 on screen
av: surface 0 shows 1440x1080
camera: preview 1440x1080 on screen
camera: preview 1440x1080 on screen
av: surface 0 showed 1 frames
droid: 1 widget provider(s) drawing their iPhone widgets
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 51 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 39 ms
av: surface 0 showed 30 frames

## Not covered yet: Android parts the app called while running (calls)
- intent com.android.camera.action.REVIEW content://media/external/images/media (2)
