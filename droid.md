# Android-lite: BinaryEyeLife

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3161 classes
ctorfix: 713 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1165 shared return tails copied onto their paths in 312 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 664 new arrays given a slot of their own
ctorfix: 713 constructors put back in 683 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 3272 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 14
compat: 9 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.4% (28289 of 28474 framework uses), 25 missing classes, 50 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3916 classes, 23044 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.wifi.WifiConfiguration (45)
- android.net.wifi.WifiEnterpriseConfig (11)
- android.media.ToneGenerator (8)
- android.net.wifi.WifiNetworkSuggestion$Builder (8)
- android.graphics.BitmapRegionDecoder (5)
- android.media.ImageWriter (5)
- android.bluetooth.BluetoothDevice (4)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.TileService (4)
- android.bluetooth.BluetoothSocket (3)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.net.wifi.WifiNetworkSuggestion (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.AppComponentFactory (1)
- android.content.Intent$ShortcutIconResource (1)
- android.graphics.text.TextRunShaper (1)
- android.view.PixelCopy (1)
verify: 0 of 23044 app methods have code the JVM cannot map
lx: translated and assembled on Linux (3.4M for both iPhone and Simulator)
autostub: 38 classes generated (38 overrides inherited from the runtime), 48 members added, 0 filled in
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
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.23 ms, 25 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.binaryeye density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),x86 (3 files),x86_64 (3 files)
download sha1 ef6666b497fe53b415a5e4fc2593d9a3bcb4bc25, sha256 70869c78dc91580790b2e838a6efd8e13a24b0fbdc0378905757f0f71d787d9f
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: 48:7B:A7:FD:C9:EF:D0:03:06:D5:8C:EA:54:FF:1D:1A:B1:B5:A4:AE
signer SHA256: 9E:CD:BF:06:77:DD:50:60:9C:76:C2:BA:05:DB:E3:62:23:23:27:B1:0A:1C:37:CD:58:72:29:93:D9:FE:5D:57
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 38 classes generated (38 overrides inherited from the runtime), 48 members added, 0 filled in
app: Binary Eye 1.77.4 (189), orientation any
icon: lab-appicon.png, with an asset catalog (written without Xcode)
iPhone extensions: share
reach: 24213 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated image_processing_util_jni surface_util_jni zxingcpp_android for MobiVM (4 archives per target)
    libimage_processing_util_jni.so: code 25 KB, data 18 KB, 52 pointers, 6 exports, ADRP re-aimed 107, canary loads 0, thread pointer stubs 11, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 5
    libsurface_util_jni.so: code 2 KB, data 2 KB, 11 pointers, 1 exports, ADRP re-aimed 11, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libzxingcpp_android.so: code 1303 KB, data 59 KB, 1227 pointers, 7 exports, ADRP re-aimed 618, canary loads 0, thread pointer stubs 380, unwind table fixes 19
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 2
    imports: 86 bound (58 shim), 0 missing
tree shaker: off (native code looks Java up by name)
compiled-class cache: the runtime's classes changed shape, so every class is compiled anew
MobiVM heap: 9589m
classes unchanged since the last arm64-simulator build: 0 of 2750 (no earlier build here)
Simulator build: exit 0 in 257 s
appex: swiftc failed: <unknown>:0: error: unable to load standard library for target 'x86_64-apple-ios14.0-simulator'

