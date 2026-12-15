# Android-lite: EVMap

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 2 files in the APK, 0 under names that start with a dot
own APK kept for native code: 2.9M
dex2jar: 5 dex files -> 23287 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 3 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 8 constructors put back in 8 classes
app classes: 23275 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 643
compat: 30 missing methods rewritten, 7 without helper, 45 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.3% (97824 of 98555 framework uses), 91 missing classes, 244 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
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
- android.text.PrecomputedText (7)
- android.view.accessibility.AccessibilityNodeInfo$SelectionPosition (7)
- android.view.ContentInfo (6)
- android.view.inspector.PropertyMapper (6)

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
verify: 0 of 164535 app methods have code the JVM cannot map
autostub: 120 classes generated (110 overrides inherited from the runtime), 245 members added, 0 filled in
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
- `explore 8` -> 1 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running

## Exploring (taps on the app's screens)
- tap 'EVMap' -> opened a dialog
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 33 views measured
- one-view relayout: 0.09 ms, 9 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID a7530a03-781c-4cff-9571-0ded86321959Job ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: a7530a03-781c-4cff-9571-0ded86321959}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID 481b3b50-d14e-4205-9e97-9f63c4bb9f38Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: a7530a03-781c-4cff-9571-0ded86321959}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: 481b3b50-d14e-4205-9e97-9f63c4bb9f38}. Requires device idle.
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

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "logcat": an iPhone app can't start other programs (2)
- Cannot run program "dumpsys": an iPhone app can't start other programs (2)

## Errors the runtime caught (the app kept going)
- the app asked to quit (System.exit(10)); an iPhone app can't quit itself, so it keeps running (3)
- start net.vonforst.evmap.MapsActivity: java.lang.UnsatisfiedLinkError: no maplibre-opengl in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
