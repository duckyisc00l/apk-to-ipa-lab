# Android-lite: UEMethopath

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 297M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 14 dex files -> 7778 classes
ctorfix: 10 interface-method calls fixed in 7 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix:   com.google.android.gms.internal.drive.zzbr implements [com/google/android/gms/drive/zzj]
ctorfix:   com.google.android.gms.internal.drive.zzeb implements [com/google/android/gms/drive/zzl]
ctorfix:   com.google.android.gms.internal.drive.zzf implements [com/google/android/gms/drive/events/zzm]
ctorfix: 3 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 2419 shared return tails copied onto their paths in 1346 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 307 with too small a max stack, 108 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
app classes: 7778 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 11; native methods with no stand-in: 81
compat: 33 missing methods rewritten, 1 without helper, 1 classes absent from the rt
java resources: 63 files from the APK added to app.jar
coverage: 98.6% (42454 of 43076 framework uses), 84 missing classes, 187 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8422 classes, 51711 methods read, 0 MobiVM can't read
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
- android.os.ProfilingResult (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.app.AppComponentFactory (7)
- android.net.LocalServerSocket (7)
- android.content.pm.PermissionInfo (6)
- android.media.browse.MediaBrowser$MediaItem (6)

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
stack sizes recomputed in 3 classes; verify: 0 of 51711 app methods have code the JVM cannot map
unreal: libUnreal.so: no 1 GB pools reserved at once
lx: translated and assembled on Linux (443M for both iPhone and Simulator)
autostub: 104 classes generated (64 overrides inherited from the runtime), 184 members added, 0 filled in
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
- android.net.LocalServerSocket.<init>
- android.net.LocalServerSocket.accept()
- android.net.LocalServerSocket.close()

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
droid: start com.jirattemple.walk density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE: [NetworkChangedManager] Network Blocked Status changed, Blocked: false
V/UE: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
W/ConnectionStatusConfig: Dynamic lookup for intent failed for action: com.google.android.gms.games.internal.connect.service.START
D/UE: [GameActivity] LIFECYCLE: GameActivity.onCreate() called!, this=com.epicgames.unreal.GameActivity@6a2f6f80
D/UE: [GameActivity] Found ProjectName = JiratTemple
D/UE: [GameActivity] Found AppType = 
D/UE: [GameActivity] UI hiding set to true
D/UE: [GameActivity] BuildConfiguration set to Shipping
D/UE: [GameActivity] UseExternalFilesDir set to true
D/UE: [GameActivity] SupportsVulkan set to true
headless: GL context ES 2
droid-crash: start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:28)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.LoadLibraries(Unknown Source)
	at com.epicgames.unreal.GameActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:226)
	at lab.droid.Droid.guard(Droid.java:372)
	at lab.droid.Droid.create(Droid.java:210)
	at lab.droid.Droid$10.run(Droid.java:204)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:66)

## Not covered yet: Android parts the app called while running (calls)
- android.net.LocalServerSocket.accept() (2)
- android.net.LocalServerSocket.<init> (2)
- android.net.LocalServerSocket.close() (1)

## Errors the runtime caught (the app kept going)
- start com.epicgames.unreal.GameActivity: java.lang.UnsatisfiedLinkError: no Unreal in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
native code folders in the APK: arm64-v8a (4 files)
download sha1 0bbe78834e88dbd31d6dfbdcc9aaee3a5460d964, sha256 3e6f7feca71498d44c264a607915a86d2642f30c8ae98cd192e68570379513fe
