# Android-lite: BinaryEye

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: 1 dex files -> 3041 classes
ctorfix: 671 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 671 constructors put back in 640 classes
app classes: 3147 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 13
compat: 7 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 80 files from the APK added to app.jar
coverage: 99.2% (26619 of 26825 framework uses), 28 missing classes, 52 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.wifi.WifiConfiguration (45)
- android.net.wifi.WifiEnterpriseConfig (17)
- android.media.ToneGenerator (8)
- android.net.wifi.WifiNetworkSuggestion$Builder (7)
- android.media.ImageWriter (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.bluetooth.BluetoothDevice (4)
- android.bluetooth.BluetoothSocket (4)
- android.drm.DrmManagerClient (4)
- android.media.MediaDrm (4)
- android.service.quicksettings.TileService (4)
- android.text.PrecomputedText$Params (4)
- android.hardware.camera2.params.DynamicRangeProfiles (3)
- android.net.wifi.WifiNetworkSuggestion (3)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.text.PositionedGlyphs (2)
- android.app.AppComponentFactory (1)
verify: 0 of 22446 app methods have code the JVM cannot map
autostub: 44 classes generated (42 overrides inherited from the runtime), 50 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Advanced' -> the app closed its screen; error: droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 12

## Errors after taps (first line of each)
- droid-crash: uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-9: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-10: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-11: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp
- droid-crash: uncaught on pool-3-thread-12: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.13 ms, 25 views measured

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
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/FloatingActionButton: Setting a custom background is not supported.
D/QuirkSettingsLoader: QuirkSettings$MetadataHolderService is not found.
D/CameraX: QuirkSettings from app metadata: null
D/CameraX: QuirkSettings by default: QuirkSettings{enabledWhenDeviceHasQuirk=true, forceEnabledQuirks=[], forceDisabledQuirks=[]}
D/DeviceQuirks: camera2 DeviceQuirks = 
av: video writer /tmp/probe.mp4 30 fps, turned 0
D/CameraRepository: Added camera: 0
D/CameraQuirks: camera2 CameraQuirks = 
I/Camera2CameraInfo: Device Level: INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED
D/CameraRepository: Added camera: 1
D/CameraQuirks: camera2 CameraQuirks = 

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on pool-3-thread-1: java.lang.UnsatisfiedLinkError: no zxingcpp_android in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- uncaught on pool-3-thread-9: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-8: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-7: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-6: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-5: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-4: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-3: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-2: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-12: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-11: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
- uncaught on pool-3-thread-10: java.lang.NoClassDefFoundError: Could not initialize class de.markusfisch.android.zxingcpp.ZxingCpp (2)
