# Android-lite: BinaryEye

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3041 classes
ctorfix: 671 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 677 new arrays given a slot of their own
ctorfix: 671 constructors put back in 640 classes
app classes: 3147 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.3% (26639 of 26825 framework uses), 24 missing classes, 49 missing members
sootcheck: 3791 classes, 22446 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.wifi.WifiConfiguration (45)
- android.net.wifi.WifiEnterpriseConfig (17)
- android.media.ToneGenerator (8)
- android.net.wifi.WifiNetworkSuggestion$Builder (7)
- android.media.ImageWriter (5)
- android.bluetooth.BluetoothDevice (4)
- android.bluetooth.BluetoothSocket (4)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.TileService (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.net.wifi.WifiNetworkSuggestion (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.AppComponentFactory (1)
- android.graphics.text.TextRunShaper (1)
- android.text.method.MetaKeyKeyListener (1)
- android.view.PixelCopy (1)
- android.view.RoundedCorner (1)
verify: 0 of 22446 app methods have code the JVM cannot map
autostub: 38 classes generated (35 overrides inherited from the runtime), 47 members added, 0 filled in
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
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.15 ms, 25 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.markusfisch.android.binaryeye density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.markusfisch.android.binaryeye
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),x86 (3 files),x86_64 (3 files)
autostub: 38 classes generated (35 overrides inherited from the runtime), 47 members added, 0 filled in
app: Binary Eye 1.76.1 (184), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 23598 methods, under 60000: every class is kept
lx: translated image_processing_util_jni surface_util_jni zxingcpp_android for MobiVM (4 archives per target)
    libimage_processing_util_jni.so: code 25 KB, data 18 KB, 52 pointers, 6 exports, ADRP re-aimed 107, canary loads 0, thread pointer stubs 11, unwind table fixes 0
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 4
    libsurface_util_jni.so: code 2 KB, data 2 KB, 11 pointers, 1 exports, ADRP re-aimed 11, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libzxingcpp_android.so: code 1435 KB, data 68 KB, 1856 pointers, 7 exports, ADRP re-aimed 1285, canary loads 0, thread pointer stubs 370, unwind table fixes 14
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 2
    imports: 105 bound (62 shim), 0 missing
Simulator build: exit 0 in 302 s
iPhone build: exit 0 in 362 s
total 62624
drwxr-xr-x   5 runner  staff       160 Dec 16 06:02 .
drwxr-xr-x  11 runner  staff       352 Dec 16 05:56 ..
drwxrwxrwx  17 runner  staff       544 Dec 16 06:02 BinaryEye.app
drwxrwxrwx   3 runner  staff        96 Dec 16 06:02 BinaryEye.app.dSYM
-rw-rw-rw-   1 runner  staff  32009487 Dec 16 06:02 BinaryEye.ipa
