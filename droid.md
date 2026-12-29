# Android-lite: OpenCameraLife

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 5 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 5544 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 589 shared return tails copied onto their paths in 544 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 233 new arrays given a slot of their own
ctorfix: 9 constructors put back in 9 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 5536 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 16 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 98.8% (42413 of 42935 framework uses), 77 missing classes, 150 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 6180 classes, 44773 methods read, 0 MobiVM can't read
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
verify: 0 of 44773 app methods have code the JVM cannot map
autostub: 108 classes generated (64 overrides inherited from the runtime), 147 members added, 0 filled in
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 30 views measured
- one-view relayout: 0.08 ms, 7 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.sourceforge.opencamera density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep.ogg
audio: player /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/res/raw/mybeep_hi.ogg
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
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-small drawn 510x510 px, 1 place(s) to tap, in 54 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-medium drawn 1092x510 px, 1 place(s) to tap, in 17 ms
droid: widget net_sourceforge_opencamera_MyWidgetProviderTakePhoto-large drawn 1092x1146 px, 1 place(s) to tap, in 38 ms
av: surface 0 showed 30 frames
D/ProfileInstaller: Installing profile for net.sourceforge.opencamera
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: none
download sha1 a5ee55ac3cca20791e9e83de65a819b7925a115e, sha256 79bbd9019ffd54be883841447e46ceea916e4e4ece982add5ddb81b4fb34cb56
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 5B:8C:B3:05:3F:E0:41:6E:F9:85:0D:B5:E8:B8:B2:E5:8A:E2:12:FF
signer SHA256: 43:89:91:C9:68:E8:D3:08:CA:34:07:8D:37:51:1C:90:C5:02:D5:96:BA:F9:F0:D0:C5:FB:D1:C9:BF:67:DF:6D
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 108 classes generated (64 overrides inherited from the runtime), 147 members added, 0 filled in
app: Open Camera 1.57.1 (98), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: widgets
reach: 47171 methods, under 60000: every class is kept
case fix: no class names that differ only in case
MobiVM heap: 9420m
classes unchanged since the last arm64-simulator build: 0 of 2820 (no earlier build here)
Simulator build: exit 0 in 173 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

