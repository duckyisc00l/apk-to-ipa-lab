# Android-lite: OpenVPN

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11042 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 7 constructors put back in 7 classes
app classes: 11033 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 549
compat: 24 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 71 files from the APK added to app.jar
coverage: 99.2% (80815 of 81440 framework uses), 82 missing classes, 228 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.VpnService (59)
- android.net.VpnService$Builder (23)
- android.location.GnssStatus (15)
- android.net.LocalSocket (12)
- android.app.Notification$ProgressStyle (11)
- android.security.KeyChain (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (9)
- android.view.inspector.PropertyReader (8)
- android.icu.text.DateFormat$HourCycle (7)
- android.security.KeyChainException (6)
- android.view.accessibility.AccessibilityNodeInfo$StructuredDataInfo (6)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.view.accessibility.AccessibilityNodeInfo$Selection (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.Notification$ProgressStyle$Point (4)
- android.app.Notification$ProgressStyle$Segment (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 93052 app methods have code the JVM cannot map
autostub: 111 classes generated (99 overrides inherited from the runtime), 228 members added, 0 filled in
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
- full relayout: 0.4 ms, 53 views measured
- one-view relayout: 0.16 ms, 15 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.blinkt.openvpn density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
W/TabLayout: MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for de.blinkt.openvpn
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (6 files),armeabi-v7a (6 files),x86 (6 files),x86_64 (6 files)
autostub: 111 classes generated (100 overrides inherited from the runtime), 228 members added, 0 filled in
app: OpenVPN for Android 0.7.69 (225), orientation any
icon: lab-appicon.png, with an asset catalog
lx.s:331616:3: error: instruction requires: sve or sme
  mov z14.s, w9
  ^
native libraries: translation failed, the app is built without them
Simulator build: exit 0 in 1111 s
iPhone build: exit 0 in 1175 s
total 88864
drwxr-xr-x   5 runner  staff       160 Dec 16 01:40 .
drwxr-xr-x  11 runner  staff       352 Dec 16 01:20 ..
drwxrwxrwx  17 runner  staff       544 Dec 16 01:40 OpenVPN.app
drwxrwxrwx   3 runner  staff        96 Dec 16 01:39 OpenVPN.app.dSYM
-rw-rw-rw-   1 runner  staff  44525002 Dec 16 01:40 OpenVPN.ipa
