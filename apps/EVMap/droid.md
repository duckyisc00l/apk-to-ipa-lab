# Android-lite: EVMap

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 5 dex files -> 23287 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 2 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 8 constructors put back in 8 classes
app classes: 23276 (dropped 11 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 643
compat: 15 missing methods rewritten, 19 without helper, 73 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 98.5% (97122 of 98558 framework uses), 124 missing classes, 553 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (44)
- android.app.SearchableInfo (31)
- android.app.ActivityOptions (26)
- android.transition.TransitionSet (22)
- android.media.browse.MediaBrowser (19)
- android.widget.TabHost (19)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.provider.DocumentsContract (13)
- android.media.RemoteControlClient (12)
- android.service.media.MediaBrowserService (11)
- android.text.util.Linkify (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.Notification$ProgressStyle (9)
- android.app.RemoteAction (9)
- android.hardware.display.DisplayManager (9)
- android.location.GpsSatellite (9)
- android.system.Os (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)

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
autostub: 163 classes generated (159 overrides inherited from the runtime), 431 members added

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
- android.view.View.invalidateOutline()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.8 ms, 43 views measured
- one-view relayout: 0.49 ms, 13 views measured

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
D/WM-SystemJobScheduler: Scheduling work ID a8b8dee4-a9cd-4110-9f7c-9ed408b50ceaJob ID 0
D/WM-GreedyScheduler: Ignoring {WorkSpec: a8b8dee4-a9cd-4110-9f7c-9ed408b50cea}. Requires device idle.
D/WM-SystemJobScheduler: Scheduling work ID e42e509d-4cdd-4ab8-97ac-048412c762f6Job ID 1
D/WM-GreedyScheduler: Ignoring {WorkSpec: a8b8dee4-a9cd-4110-9f7c-9ed408b50cea}. Requires device idle.
D/WM-GreedyScheduler: Ignoring {WorkSpec: e42e509d-4cdd-4ab8-97ac-048412c762f6}. Requires device idle.
D/WM-PackageManagerHelper: androidx.work.impl.background.systemalarm.RescheduleReceiver enabled
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
I/FloatingActionButton: Setting a custom background is not supported.
droid-crash: start net.vonforst.evmap.MapsActivity: android.view.InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:224)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:122)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$include(LayoutInflater.java:164)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:119)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:124)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:103)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:86)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:72)
	at net.vonforst.evmap.databinding.FragmentMapBinding.inflate(Unknown Source)
	at net.vonforst.evmap.fragment.MapFragment.onCreateView(Unknown Source)
	at androidx.fragment.app.Fragment.performCreateView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.createView(Unknown Source)
	at androidx.fragment.app.FragmentStateManager.moveToExpectedState(Unknown Source)
	at androidx.fragment.app.FragmentManager.executeOpsTogether(Unknown Source)
	at androidx.fragment.app.FragmentManager.removeRedundantOperationsAndExecute(Unknown Source)
	at androidx.fragment.app.FragmentManager.execPendingActions(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchStateChange(Unknown Source)
	at androidx.fragment.app.FragmentManager.dispatchViewCreated(Unknown Source)
	at androidx.fragment.app.Fragment.performViewCreated(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.view.View.invalidateOutline() (1)

## Errors the runtime caught (the app kept going)
- start net.vonforst.evmap.MapsActivity: android.view.InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML f (2)
- Handler: android.view.InflateException: Error inflating class ImageView: android.content.res.Resources$NotFoundException: xml color/logo_tint_night is not a bundled XML file (1)
