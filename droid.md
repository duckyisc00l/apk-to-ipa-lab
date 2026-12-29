# Android-lite: wEVMap

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 5 dex files -> 23287 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2427 shared return tails copied onto their paths in 1847 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 731 new arrays given a slot of their own
ctorfix: 8 constructors put back in 8 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 23274 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; threads given Android's stack size: 1; native methods with no stand-in: 643
compat: 30 missing methods rewritten, 7 without helper, 45 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.5% (97967 of 98477 framework uses), 70 missing classes, 200 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (12)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.Presentation (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.location.GpsStatus (4)
- android.media.ApplicationMediaCapabilities$Builder (4)
- android.media.browse.MediaBrowser$MediaItem (4)
- android.service.media.MediaBrowserService$Result (4)
- android.text.BidiFormatter (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:www.goingelectric.de</string><string>applinks:openchargemap.org</string><string>applinks:map.openchargemap.io</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 164534 app methods have code the JVM cannot map
autostub: 92 classes generated (90 overrides inherited from the runtime), 201 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 3 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'EVMap' -> nothing changed
- tap 'Welcome to EVMap' -> nothing changed
- tap 'Find electric vehicle chargers' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 50 views measured
- one-view relayout: 0.21 ms, 15 views measured

## Speed on the bench (taps)
- tap response: median 0.7 ms, worst 61.8 ms over 3 taps
- frame rate after taps: 60.0 fps (0 of 270 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start net.vonforst.evmap density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ACRA: ACRA is enabled for net.vonforst.evmap, initializing...
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/WM-SystemJobScheduler: Scheduling work ID 1635018e-28f2-49f6-b664-f5db2f0dd772Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1635018e-28f2-49f6-b664-f5db2f0dd772}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID f331c2c2-4ac1-4712-a3c5-3d77c954d678Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 1635018e-28f2-49f6-b664-f5db2f0dd772}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: f331c2c2-4ac1-4712-a3c5-3d77c954d678}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
E/Mbgl-FontUtils: Couldn't load fonts from Typeface
java.lang.NoSuchFieldException: sSystemFontMap
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at org.maplibre.android.utils.FontUtils.getDeviceFonts(Unknown Source)
	at org.maplibre.android.utils.FontUtils.extractValidFont(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.localIdeographFontFamily(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.createFromAttributes(Unknown Source)
	at org.maplibre.android.maps.MapLibreMapOptions.createFromAttributes(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
