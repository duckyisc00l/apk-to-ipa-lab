# Android-lite: AdsCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 15876 classes
ctorfix: 65 interface-method calls fixed in 41 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 775 with too small a max stack, 418 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-3940256099942544~3347511713 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 15860 (dropped 16 that the runtime provides)
ads: 6584 classes of Google's Android ads engine left out (never run with the iPhone kit); 631 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 1
compat: 19 missing methods rewritten, 0 without helper, 7 classes absent from the rt
java resources: 54 files from the APK added to app.jar
coverage: 98.2% (23582 of 24003 framework uses), 66 missing classes, 153 missing members
sootcheck: 9920 classes, 57711 methods read, 0 MobiVM can't read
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
- android.content.pm.PermissionInfo (4)
- android.location.GpsStatus (4)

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
verify: 0 of 57711 app methods have code the JVM cannot map
autostub: 90 classes generated (75 overrides inherited from the runtime), 157 members added, 0 filled in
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

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 12 views measured
- one-view relayout: 0.05 ms, 6 views measured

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
droid-ads: rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 4 ca-app-pub-3940256099942544/1712485313
droid-ads: banner loaded (320x50)
I/adscheck: Banner loaded
droid-ads: interstitial loaded
I/adscheck: interstitial loaded
droid-ads: rewarded loaded
I/adscheck: rewarded loaded
I/adscheck: banner impression
headless: ads show 3

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 98.2% of Android uses covered
autostub: 90 classes generated (75 overrides inherited from the runtime), 157 members added, 0 filled in
app: Ads Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 5126 of 9920 classes (51%), 35062 of 62354 methods (56%) can run; 2320 kept by name
very large app: MobiVM's method-level tree shaker is off
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
MobiVM heap: 8601m
Simulator build: exit 0 in 248 s
iPhone build: exit 0 in 221 s
total 64048
drwxr-xr-x   5 runner  staff       160 Dec 21 18:00 .
drwxr-xr-x  18 runner  staff       576 Dec 21 17:56 ..
drwxrwxrwx  11 runner  staff       352 Dec 21 18:00 AdsCheck.app
drwxrwxrwx   3 runner  staff        96 Dec 21 18:00 AdsCheck.app.dSYM
-rw-rw-rw-   1 runner  staff  32292381 Dec 21 18:00 AdsCheck.ipa
missing parts: 0 Android parts called but not translated; 98.2% of Android uses covered; IPA built
