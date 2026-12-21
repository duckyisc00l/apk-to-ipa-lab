# Android-lite: EVMap

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 5 dex files -> 23287 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 731 new arrays given a slot of their own
ctorfix: 8 constructors put back in 8 classes
app classes: 23274 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 643
compat: 30 missing methods rewritten, 7 without helper, 45 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.4% (97955 of 98555 framework uses), 79 missing classes, 240 missing members
sootcheck: 23918 classes, 164534 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (12)
- android.service.media.MediaBrowserService (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.Notification$ProgressStyle (9)
- android.app.RemoteAction (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.view.inspector.PropertyReader (8)
- android.app.Presentation (7)
- android.icu.text.DateFormat$HourCycle (7)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (7)
- android.view.inspector.PropertyMapper (6)
- android.graphics.RegionIterator (5)
- android.view.accessibility.AccessibilityNodeInfo$Selection (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.app.SharedElementCallback (4)
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)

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
autostub: 105 classes generated (99 overrides inherited from the runtime), 241 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 33 views measured
- one-view relayout: 0.08 ms, 9 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID 60a21b42-8981-4e8f-a989-996047b8022cJob ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: 60a21b42-8981-4e8f-a989-996047b8022c}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID fdfd0ba5-8efd-470c-8f29-3e6cfee7c08cJob ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: 60a21b42-8981-4e8f-a989-996047b8022c}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: fdfd0ba5-8efd-470c-8f29-3e6cfee7c08c}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
E/Mbgl-LibraryLoader: Failed to load native shared library.
java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.maplibre.android.module.loader.LibraryLoaderProviderImpl$MultiBackendLibraryLoader.load(Unknown Source)
	at org.maplibre.android.LibraryLoader.load(Unknown Source)
	at org.maplibre.android.net.NativeConnectivityListener.<clinit>(Unknown Source)
	at org.maplibre.android.net.ConnectivityReceiver.instance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at org.maplibre.android.MapLibre.getInstance(Unknown Source)
	at com.car2go.maps.maplibre.MapsConfiguration.initialize(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "logcat": an iPhone app can't start other programs (2)
- Cannot run program "dumpsys": an iPhone app can't start other programs (2)

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running (3)
- start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files),x86 (3 files),x86_64 (3 files)
autostub: 105 classes generated (99 overrides inherited from the runtime), 241 members added, 0 filled in
app: EVMap 2.1.5 (282), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 18590 of 23918 classes (77%), 139386 of 174686 methods (79%) can run; 3021 kept by name
lx: translated android_spatialite maplibre-opengl maplibre for MobiVM (4 archives per target)
    libandroid_spatialite.so: code 10538 KB, data 183 KB, 12872 pointers, 4262 exports, ADRP re-aimed 11056, canary loads 0, thread pointer stubs 2342, unwind table fixes 96
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmaplibre-opengl.so: code 10513 KB, data 333 KB, 27971 pointers, 9811 exports, ADRP re-aimed 25352, canary loads 0, thread pointer stubs 5324, unwind table fixes 62
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    libmaplibre.so: code 12412 KB, data 433 KB, 31610 pointers, 9810 exports, ADRP re-aimed 26790, canary loads 0, thread pointer stubs 5848, unwind table fixes 66
      note: x18 (cleared by Apple's kernel): 2 instructions moved to stubs that keep it per thread
    imports: 414 bound (267 shim), 0 missing
native libraries: in the iPhone build only (this Mac's Simulator is Intel)
MobiVM heap: 8601m
MobiVM sim build: still going after 2400 s, stopped (see robovm-slow-sim.txt)
Simulator build: exit 143 in 2483 s
MobiVM ipa build: still going after 2400 s, stopped (see robovm-slow-ipa.txt)
iPhone build: exit 143 in 2422 s
total 0
drwxr-xr-x   2 runner  staff   64 Dec 21 17:05 .
drwxr-xr-x  18 runner  staff  576 Dec 21 17:45 ..
