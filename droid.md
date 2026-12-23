# Android-lite: UEHorseB

android.jar: /tmp/android-34.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 35M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 14 dex files -> 7514 classes
ctorfix: 10 interface-method calls fixed in 7 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix:   com.google.android.gms.internal.drive.zzbr implements [com/google/android/gms/drive/zzj]
ctorfix:   com.google.android.gms.internal.drive.zzeb implements [com/google/android/gms/drive/zzl]
ctorfix:   com.google.android.gms.internal.drive.zzf implements [com/google/android/gms/drive/events/zzm]
ctorfix: 3 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 2407 shared return tails copied onto their paths in 1334 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 312 with too small a max stack, 118 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 7514 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 83
compat: 32 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 98.7% (42521 of 43085 framework uses), 68 missing classes, 181 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES31 (32)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.media.MediaPlayer$TrackInfo (12)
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
stack sizes recomputed in 3 classes; verify: 0 of 50875 app methods have code the JVM cannot map
autostub: 87 classes generated (61 overrides inherited from the runtime), 178 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Hung: where the main thread was stuck
    droid-watch: step 'wait 60000' running 39 s, heap 56 of 2048 MB; main thread TIMED_WAITING
    	at java.base@17.0.21.1/java.lang.Thread.sleep(Native Method)
    	at lab.droid.headless.HeadlessBackend.runReal(HeadlessBackend.java:160)
    	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:130)
    	at lab.droid.headless.Main.main(Main.java:74)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 40000` -> ok
- `shot 01` -> saved 01.png
- `wait 60000` -> ok
- `shot 02` -> saved 02.png
- `tapxy 50% 50%` -> FAIL (nothing handles a tap there)

## The app's native code
native frames: 0 in SurfaceView 0x0, 0 colours on screen

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 21 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.vagabondtours.cardgame density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@37271612
D/UE: [GameActivity] Found ProjectName = CardGame
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../CardGame/CardGame.uproject"
headless: GL context ES 2
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.CHANGE_WIFI_MULTICAST_STATE has granted
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreateBody(), activityContext = com.epicgames.unreal.GameActivity@37271612
D/UE: [GameActivity] Target SDK is 34.  This may cause issues if permissions are denied by the user.
E/PermissionHelper: GVRTransition2DActivity.getActivity() failed. Trying to get GameActivity.
D/PermissionHelper: checkPermission: android.permission.WRITE_EXTERNAL_STORAGE has granted
D/UE: [GameActivity] Vulkan version: 1.2.0
D/UE: [GameActivity] Vulkan level: 1
D/UE: [GameActivity] Found DepthBufferPreference = 0
D/UE: [GameActivity] Found PropagateAlpha = 0
D/UE: [GameActivity] Found bPackageDataInsideApk = 1
D/UE: [GameActivity] Found bHasOBBFiles = 1
D/UE: [GameActivity] Found bVerifyOBBOnStartUp = false

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
