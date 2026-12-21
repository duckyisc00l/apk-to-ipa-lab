# Android-lite: OpenVPN

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.5M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 11042 classes
ctorfix: 1 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack, 537 new arrays given a slot of their own
ctorfix: 7 constructors put back in 7 classes
app classes: 11033 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 4; native methods with no stand-in: 549
compat: 24 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 71 files from the APK added to app.jar
coverage: 99.2% (80815 of 81440 framework uses), 82 missing classes, 228 missing members
sootcheck: 11677 classes, 93052 methods read, 0 MobiVM can't read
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
autostub: 111 classes generated (100 overrides inherited from the runtime), 228 members added, 0 filled in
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
- one-view relayout: 0.17 ms, 15 views measured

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
download sha1 5efaa61c407cc5205ad2c7d41ca2670bb297bf33, sha256 6d2d6dc8b84bd3c6628427d8dee5139eb48bd729d4a97442b441187e9899f698
signer Owner: CN=FDroid, OU=FDroid, O=fdroid.org, L=ORG, ST=ORG, C=UK
signer SHA1: A4:6F:D6:D2:7B:A0:C4:4F:E5:E1:31:67:0B:CA:BC:E5:11:02:79:68
signer SHA256: 4C:D3:30:FE:65:93:E2:E6:4B:1E:1F:A3:83:F0:C6:D7:38:92:18:4F:C1:CD:1A:90:9E:71:D5:58:D8:62:E2:12
