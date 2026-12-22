# Android-lite: UEPong

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
own APK kept for native code: 732K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3927 classes
ctorfix: 2586 shared return tails copied onto their paths in 1043 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 121 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
ads: the app uses Google's ads (MobileAds, AdView, InterstitialAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
app classes: 3922 (dropped 5 that the runtime provides)
ads: 16 classes of Google's Android ads engine left out (never run with the iPhone kit); 390 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 30
compat: 3 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.8% (35926 of 36010 framework uses), 8 missing classes, 46 missing members
sootcheck: 4343 classes, 22074 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaPlayer$TrackInfo (12)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.webkit.WebStorage$QuotaUpdater (4)
- android.renderscript.Allocation (3)
- android.net.http.SslError (2)
- android.app.SharedElementCallback (1)
- android.renderscript.Element (1)
- android.renderscript.RenderScript (1)

## Missing methods and fields in classes the runtime has (uses)
- android.database.CursorWindow.putLong(JII)Z (3)
- android.database.CursorWindow.setNumColumns(I)Z (3)
- android.media.MediaPlayer.getTrackInfo()[Landroid/media/MediaPlayer$TrackInfo; (3)
- android.database.CursorWindow.allocRow()Z (2)
- android.database.CursorWindow.getLong(II)J (2)
- android.database.CursorWindow.putDouble(DII)Z (2)
- android.view.View.getDrawingCache()Landroid/graphics/Bitmap; (2)
- android.app.Activity.setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Activity.setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Fragment.dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V (1)
- android.app.Fragment.getRetainInstance()Z (1)
- android.app.Fragment.getTargetFragment()Landroid/app/Fragment; (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |
| Nearby | not available | Multipeer Connectivity |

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
verify: 0 of 22074 app methods have code the JVM cannot map
lx: translated and assembled on Linux (234M for both iPhone and Simulator)
autostub: 12 classes generated (7 overrides inherited from the runtime), 50 members added, 0 filled in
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
- droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start br.com.nfsindustries.Pong density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
	at lab.droid.Droid$10.run(Droid.java:165)
	at lab.droid.Droid.guard(Droid.java:322)
	at lab.droid.Droid.create(Droid.java:162)
	at lab.droid.Droid$9.run(Droid.java:156)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.UnsatisfiedLinkError: no gnustl_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at com.epicgames.ue4.GameActivity.<clinit>(Unknown Source)
	at java.base/java.lang.Class.forName0(Native Method)
	at java.base/java.lang.Class.forName(Class.java:377)
	at lab.droid.Droid$10.run(Droid.java:164)
	... 5 more

droid-crash: start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- the app closed its first screen 8 times in a row at launch; not restarting it again (3)
- start com.epicgames.ue4.GameActivity: java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
- start com.epicgames.ue4.GameActivity (again, x3): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
- start com.epicgames.ue4.GameActivity (again, x2): java.lang.RuntimeException: can't create activity com.epicgames.ue4.GameActivity (3)
native code folders in the APK: arm64-v8a (2 files)
download sha1 51639da32aea9492a64d66f206507eb15dc61665, sha256 53b68381d0f637e702bc626ed10462a1941b9680b3c6eadec6b62c7279ec55b0
signer Owner: CN=Natan Silva, OU=nfsindustries, O=SimplePong, L=Porto Alegre, ST=RS, C=BR
signer SHA1: 0E:90:6C:9C:14:84:BC:13:B1:17:73:48:89:1A:D5:51:9F:2B:14:57
signer SHA256: D7:A1:3C:40:F6:A0:27:4C:ED:19:AE:48:02:21:BB:E4:00:B6:0E:BF:E1:BE:CE:5B:17:D5:85:5F:00:50:A7:55
abc limit: already in MobiVM's compiler
autostub: 12 classes generated (7 overrides inherited from the runtime), 50 members added, 0 filled in
app: Pong 1.6 (9), orientation landscape
icon: lab-appicon.png, with an asset catalog
reach: 25058 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated gnustl_shared UE4 for MobiVM (3 archives per target)
    libgnustl_shared.so: code 1038 KB, data 111 KB, 2623 pointers, 4130 exports, ADRP re-aimed 2565, canary loads 0, thread pointer stubs 0, unwind table fixes 112
      note: x18 (cleared by Apple's kernel): 7 instructions moved to stubs that keep it per thread
    libUE4.so: code 80635 KB, data 5764 KB, 328458 pointers, 191220 exports, ADRP re-aimed 207013, canary loads 0, thread pointer stubs 0, unwind table fixes 2
      note: x18 (cleared by Apple's kernel): 24718 instructions moved to stubs that keep it per thread
      note: Java functions called the Android way (stack arguments in 8-byte slots, small return values widened): 1
    imports: 451 bound (293 shim), 2 missing: gethostbyaddr wprintf
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
MobiVM heap: 3225m
Simulator build: exit 0 in 361 s
iPhone build: exit 0 in 346 s
total 121592
drwxr-xr-x   5 runner  staff       160 Dec 22 04:59 .
drwxr-xr-x  16 runner  staff       512 Dec 22 04:53 ..
drwxrwxrwx  18 runner  staff       576 Dec 22 04:58 UEPong.app
drwxrwxrwx   3 runner  staff        96 Dec 22 04:58 UEPong.app.dSYM
-rw-rw-rw-   1 runner  staff  61676668 Dec 22 04:59 UEPong.ipa
