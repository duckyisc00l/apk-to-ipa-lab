# Android-lite: JumpBall

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 27 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6791 classes
ctorfix: 942 shared return tails copied onto their paths in 559 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 238 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 12 newer members added to java/util/Locale
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-6517994178251080~9178548803 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 6772 (dropped 19 that the runtime provides)
ads: 3787 classes of Google's Android ads engine left out (never run with the iPhone kit); 617 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 46
compat: 5 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 39 files from the APK added to app.jar
coverage: 98.9% (20730 of 20950 framework uses), 31 missing classes, 72 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3629 classes, 19604 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.print.PrintAttributes$Builder (17)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.database.AbstractWindowedCursor (7)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.content.pm.PermissionInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)
- android.telephony.mbms.ServiceInfo (3)
- android.graphics.drawable.DrawableContainer$DrawableContainerState (2)
- android.graphics.pdf.PdfDocument$PageInfo (2)
- android.print.PrintManager (2)
- android.text.method.SingleLineTransformationMethod (2)
- dalvik.system.DexFile (2)
- android.app.SharedElementCallback (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |
verify: 0 of 19604 app methods have code the JVM cannot map
lx: translated and assembled on Linux (72M for both iPhone and Simulator)
autostub: 41 classes generated (42 overrides inherited from the runtime), 76 members added, 0 filled in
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
- one-view relayout: 0.05 ms, 8 views measured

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
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 41 classes generated (42 overrides inherited from the runtime), 76 members added, 0 filled in
app: Jump Ball 1.0 (2), orientation portrait
icon: lab-appicon.png, with an asset catalog
reach: 22170 methods, under 60000: every class is kept
case fix: no class names that differ only in case
lx: translation and assembly done on Linux; compiled the shim here
lx: translated il2cpp main unity for MobiVM (4 archives per target)
    libil2cpp.so: code 13704 KB, data 3183 KB, 90567 pointers, 2195 exports, ADRP re-aimed 86733, canary loads 0, thread pointer stubs 353, unwind table fixes 1187
      note: x18 (cleared by Apple's kernel): 614 instructions moved to stubs that keep it per thread
    libmain.so: code 3 KB, data 4 KB, 20 pointers, 5 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
    libunity.so: code 14912 KB, data 1278 KB, 25681 pointers, 6 exports, ADRP re-aimed 30920, canary loads 0, thread pointer stubs 1959, unwind table fixes 1
      note: x18 (cleared by Apple's kernel): 11540 instructions moved to stubs that keep it per thread
    imports: 373 bound (214 shim), 2 missing: __system_property_read gethostbyaddr
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
tree shaker: off (native code looks Java up by name)
MobiVM heap: 3225m
Simulator build: exit 0 in 224 s
iPhone build: exit 0 in 277 s
IPA: debug symbols moved out to JumpBall-symbols.zip (58.8 MB -> 45.3 MB)
total 118720
drwxr-xr-x   6 runner  staff       192 Dec 23 01:46 .
drwxr-xr-x  16 runner  staff       512 Dec 23 01:41 ..
-rw-r--r--   1 runner  staff  13390008 Dec 23 01:46 JumpBall-symbols.zip
drwxrwxrwx  18 runner  staff       576 Dec 23 01:45 JumpBall.app
drwxrwxrwx   3 runner  staff        96 Dec 23 01:45 JumpBall.app.dSYM
-rw-r--r--   1 runner  staff  45319920 Dec 23 01:46 JumpBall.ipa
