# Android-lite: JumpBall

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 27 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6791 classes
ctorfix: 942 shared return tails copied onto their paths in 559 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 238 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 35 newer members added to dalvik/system/VMRuntime, java/net/NetworkInterface, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM thread limit: ios/arm64/libgc.a: 8192 threads (was 1024)
MobiVM thread limit: ios/arm64-simulator/libgc.a: 8192 threads (was 1024)
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-6517994178251080~9178548803 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 6772 (dropped 19 that the runtime provides)
ads: 3757 classes of Google's Android ads engine left out (never run with the iPhone kit); 648 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 46
compat: 5 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 39 files from the APK added to app.jar
coverage: 99.4% (20901 of 21022 framework uses), 16 missing classes, 67 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3659 classes, 19762 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.database.AbstractWindowedCursor (7)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.telephony.mbms.ServiceInfo (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.text.method.SingleLineTransformationMethod (2)
- dalvik.system.DexFile (2)
- android.app.SharedElementCallback (1)
- android.app.SharedElementCallback$OnSharedElementsReadyListener (1)
- android.content.Intent$ShortcutIconResource (1)
- android.os.NetworkOnMainThreadException (1)
- android.view.DragAndDropPermissions (1)
- android.view.PixelCopy (1)
- android.view.SoundEffectConstants (1)
- dalvik.system.DelegateLastClassLoader (1)

## Missing methods and fields in classes the runtime has (uses)
- android.graphics.Color.getModel()Landroid/graphics/ColorSpace$Model; (4)
- android.content.ClipData.newIntent(Ljava/lang/CharSequence;Landroid/content/Intent;)Landroid/content/ClipData; (3)
- android.text.TextPaint.isElegantTextHeight()Z (3)
- android.content.Context.checkCallingOrSelfUriPermission(Landroid/net/Uri;I)I (2)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |
verify: 0 of 19762 app methods have code the JVM cannot map
lx: translated and assembled on Linux (72M for both iPhone and Simulator)
autostub: 25 classes generated (25 overrides inherited from the runtime), 73 members added, 0 filled in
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
- full relayout: 0.1 ms, 16 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start fr.solodesign.jumpball density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
E/Unity: Failed to load 'libmain.so'

java.lang.UnsatisfiedLinkError: no main in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
E/Unity: Your hardware does not support this application.
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
native code folders in the APK: arm64-v8a (3 files),armeabi-v7a (3 files)
download sha1 403973172a98df81c051fa1ebb4ca33d51feda8c, sha256 9565b83ba649fd8c0afcee81d281119ec83b3a34a20b28b83909dc16e07e0a7d
signer Owner: CN=Android, OU=Android, O=Google Inc., L=Mountain View, ST=California, C=US
signer SHA1: 2F:63:41:B0:C8:A0:BC:70:8D:33:94:BB:A2:0F:A2:43:02:21:A3:CB
signer SHA256: 24:BD:2F:5A:B2:4C:4E:43:2B:17:23:F4:DC:E6:2A:CC:2E:FB:D4:76:D9:A7:D5:1D:6B:9B:A7:0D:C1:2D:E1:4E
