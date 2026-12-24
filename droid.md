# Android-lite: UEUSPSAMatchL

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 14 dex files -> 7516 classes
ctorfix: 10 interface-method calls fixed in 7 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix:   com.google.android.gms.internal.drive.zzbr implements [com/google/android/gms/drive/zzj]
ctorfix:   com.google.android.gms.internal.drive.zzeb implements [com/google/android/gms/drive/zzl]
ctorfix:   com.google.android.gms.internal.drive.zzf implements [com/google/android/gms/drive/events/zzm]
ctorfix: 3 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 2407 shared return tails copied onto their paths in 1334 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 312 with too small a max stack, 119 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 7516 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 83
compat: 32 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 98.7% (42536 of 43085 framework uses), 67 missing classes, 180 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES31 (32)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.app.RemoteAction (9)
- android.service.media.MediaBrowserService (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (6)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 50877 app methods have code the JVM cannot map
unreal: libUnreal.so: the engine reserved 48 x 1 GB of addresses at once, too much for an iPhone; now 48 x 64 MB = 3 GB (20 instructions in 9 functions)
autostub: 86 classes generated (60 overrides inherited from the runtime), 177 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 45000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 57%` -> ok
- `wait 5000` -> ok
- `shot 1-started` -> saved 1-started.png
- `tapxy 60% 40%` -> ok
- `wait 3000` -> ok
- `shot 2-fired` -> saved 2-fired.png
- `two 13% 73% 87% 73% 2500` -> ok
- `shot 3-two-sticks` -> saved 3-two-sticks.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 943 in SurfaceView 1408x720, 64 or more colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 7 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.vagabondtours.shooter3d density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@58ea606c
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] Found ProjectName = Shooter3D
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../Shooter3D/Shooter3D.uproject"
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.CHANGE_WIFI_MULTICAST_STATE has granted
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreateBody(), activityContext = com.epicgames.unreal.GameActivity@58ea606c
D/UE: [GameActivity] Target SDK is 34.  This may cause issues if permissions are denied by the user.
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.WRITE_EXTERNAL_STORAGE has granted
headless: GL context ES 2
D/UE: [GameActivity] Vulkan version: 1.2.0

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
