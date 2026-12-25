# Android-lite: JumpBall

android.jar: /tmp/android-34.jar
assets: 27 files in the APK, 0 under names that start with a dot
own APK kept for native code: 9.7M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 6791 classes
ctorfix: 942 shared return tails copied onto their paths in 559 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 238 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-6517994178251080~9178548803 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 6764 (dropped 27 that the runtime provides)
ads: 3787 classes of Google's Android ads engine left out (never run with the iPhone kit); 617 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 46
compat: 5 missing methods rewritten, 4 without helper, 0 classes absent from the rt
java resources: 39 files from the APK added to app.jar
coverage: 99.0% (20744 of 20964 framework uses), 31 missing classes, 72 missing members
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
verify: 0 of 19592 app methods have code the JVM cannot map
autostub: 41 classes generated (42 overrides inherited from the runtime), 77 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 20000` -> ok
- `shot 0-start` -> saved 0-start.png
- `tapxy 50% 61%` -> ok
- `wait 4000` -> ok
- `shot 1-menu` -> saved 1-menu.png
- `tapxy 50% 45%` -> ok
- `wait 2000` -> ok
- `tapxy 50% 45%` -> ok
- `wait 2000` -> ok
- `shot 2-playing` -> saved 2-playing.png
- `wait 3000` -> ok
- `shot 3-later` -> saved 3-later.png
- `shot 99-end` -> saved 99-end.png

## The app's native code
native frames: 245 in SurfaceView 1170x2289, 59 colours on screen

## Missing Android features hit
- android.media.AudioManager.startBluetoothSco()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.02 ms, 6 views measured

## Notes (system actions)
- ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
- ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
- ads load rewarded 2 ca-app-pub-3940256099942544/1712485313

## Log (last 200 lines)
```
droid: start fr.solodesign.jumpball density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: full screen on
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid-missing: android.media.AudioManager.startBluetoothSco()
audio: pcm stream 24000 Hz, 2 ch, buffer 2048 frames
audio: pcm peak 0.0 after 3 writes
audio: pcm peak 0.0 after 30 writes
droid-gms: ads: no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)
droid-ads: starting Google's iPhone ads kit (app ca-app-pub-3940256099942544~1458002511)
headless: ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
droid-ads: iPhone ads kit started
droid-ads: interstitial ca-app-pub-6517994178251080/2372633151 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
droid-ads: rewarded ca-app-pub-6517994178251080/9721807424 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 2 ca-app-pub-3940256099942544/1712485313
droid-ads: interstitial loaded
droid-ads: rewarded loaded
audio: pcm peak 0.08 after 300 writes
```

## Not covered yet: Android parts the app called while running (calls)
- android.media.AudioManager.startBluetoothSco() (2)
