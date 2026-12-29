# Android-lite: AdsCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 15879 classes
ctorfix: 65 interface-method calls fixed in 41 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 3851 shared return tails copied onto their paths in 2106 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 775 with too small a max stack, 418 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-3940256099942544~3347511713 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 15864 (dropped 15 that the runtime provides)
ads: 6546 classes of Google's Android ads engine left out (never run with the iPhone kit); 670 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 1
compat: 19 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 98.3% (23847 of 24249 framework uses), 64 missing classes, 144 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 9962 classes, 57954 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.location.GnssStatus (15)
- android.view.WindowInsetsAnimationController (10)
- android.adservices.adselection.AdSelectionConfig$Builder (9)
- android.adservices.customaudience.CustomAudience$Builder (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.adservices.topics.GetTopicsRequest$Builder (7)
- android.app.AppComponentFactory (7)
- android.database.AbstractWindowedCursor (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
- android.graphics.RegionIterator (5)
- android.webkit.TracingConfig$Builder (5)
- android.adservices.common.AdData$Builder (4)
- android.adservices.common.AdTechIdentifier (4)
- android.adservices.customaudience.LeaveCustomAudienceRequest$Builder (4)
- android.adservices.customaudience.TrustedBiddingData$Builder (4)
- android.location.GpsStatus (4)
- android.webkit.ServiceWorkerController (4)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |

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
verify: 0 of 57954 app methods have code the JVM cannot map
autostub: 86 classes generated (68 overrides inherited from the runtime), 146 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 2500` -> ok
- `shot 01-start` -> saved 01-start.png
- `dump 01-start` -> saved 01-start.tree.txt
- `expect text:Banner loaded` -> PASS
- `tap text:Interstitial` -> ok
- `wait 1200` -> ok
- `expect text:Interstitial closed` -> PASS
- `tap text:Rewarded` -> ok
- `wait 1200` -> ok
- `expect text:Coins: 10` -> PASS
- `shot 02-after` -> saved 02-after.png
- `tap text:Native` -> ok
- `wait 1500` -> ok
- `expect text:Native: Test Ad` -> PASS
- `expect text:Native impression` -> PASS
- `shot 03-native` -> saved 03-native.png
- `dump 03-native` -> saved 03-native.tree.txt

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 25 views measured
- one-view relayout: 0.05 ms, 12 views measured

## Notes (system actions)
- ads consent op 0
- ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
- ads banner 1 ca-app-pub-3940256099942544/2934735716 kind 0 320.0x50.0
- ads load interstitial 3 ca-app-pub-3940256099942544/4411468910
- ads load rewarded 4 ca-app-pub-3940256099942544/1712485313
- ads show 3
- ads load interstitial 5 ca-app-pub-3940256099942544/4411468910
- ads show 4
- ads load rewarded 6 ca-app-pub-3940256099942544/1712485313
- ads native load 7 ca-app-pub-3940256099942544/3986624511 x1 (media 0, AdChoices 1, muted true)
- ads native show 16777216:
- ads native show 16777216:
- ads native show 16777216: headline 302x19 call to action 87x48 icon 40x40 body 342x15 media 342x120

## Log (last 200 lines)
```
droid: start lab.adscheck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
headless: ads consent op 0
I/adscheck: consent status 1, can request ads true
droid-gms: ads: no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)
droid-ads: starting Google's iPhone ads kit (app ca-app-pub-3940256099942544~1458002511)
headless: ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
droid-ads: iPhone ads kit started
I/adscheck: ads ready: [com.google.android.gms.ads.MobileAds]
droid-ads: banner ca-app-pub-3940256099942544/6300978111 -> ca-app-pub-3940256099942544/2934735716 (320x50_mb, 320.0x50.0)
headless: ads banner 1 ca-app-pub-3940256099942544/2934735716 kind 0 320.0x50.0
droid-ads: interstitial ca-app-pub-3940256099942544/1033173712 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 3 ca-app-pub-3940256099942544/4411468910

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 98.3% of Android uses covered
