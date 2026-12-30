# Android-lite: UEHorsePoker

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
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
java library: 35 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
app classes: 7513 (dropped 1 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 83
compat: 32 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 62 files from the APK added to app.jar
coverage: 99.0% (42624 of 43059 framework uses), 46 missing classes, 165 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8157 classes, 50867 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.opengl.GLES31 (32)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.location.GnssStatus (15)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.icu.text.DateFormat$HourCycle (10)
- android.view.WindowInsetsAnimationController (10)
- android.service.media.MediaBrowserService (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.os.ProfilingResult (8)
- android.app.AppComponentFactory (7)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.service.media.MediaBrowserService$Result (6)
- android.graphics.RegionIterator (5)
- android.database.AbstractWindowedCursor (4)
- android.location.GpsStatus (4)
- android.view.RoundedCorner (4)
- android.location.GnssMeasurementsEvent$Callback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)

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
stack sizes recomputed in 3 classes; verify: 0 of 50867 app methods have code the JVM cannot map
unreal: libUnreal.so: the engine reserved 48 x 1 GB of addresses at once, too much for an iPhone; now 48 x 64 MB = 3 GB (20 instructions in 9 functions)
lx: translated and assembled on Linux (496M for both iPhone and Simulator)
autostub: 63 classes generated (38 overrides inherited from the runtime), 164 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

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
- droid-crash: start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)
- GL context ES 2

## Log (last 200 lines)
```
droid: start com.vagabondtours.cardgame density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Available: 100
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
D/UE: [GameApp] java.lang.UnsatisfiedLinkError: no GPUCounters in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@2d2ffcb7
D/UE: [GameActivity] Found ProjectName = CardGame
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Development
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
D/UE: [GameActivity] Using APK commandline
D/UE: [GameActivity] Parsing commandline: -project="../../../CardGame/CardGame.uproject"
droid-crash: start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:33)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:107)
	at lab.droid.Droid$14.run(Droid.java:369)
	at lab.droid.Droid.guard(Droid.java:528)
	at lab.droid.Droid.create(Droid.java:352)
	at lab.droid.Droid$13.run(Droid.java:310)
	at lab.droid.headless.HeadlessBackend.run0(HeadlessBackend.java:140)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:127)
	at lab.droid.headless.Main.main(Main.java:70)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (6 files)
download sha1 f9260fd9b6ad8dc7e434aed2b76b76a4b1de4592, sha256 17464ea9e32866974246be1d3119b41da054f9dfd39af54e3000bcb96ed6d179
