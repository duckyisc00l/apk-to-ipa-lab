# Android-lite: AdsCheckMin

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4332 classes
ctorfix: 47 interface-method calls fixed in 31 classes
ctorfix: 793 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 712 shared return tails copied onto their paths in 320 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 587 with too small a max stack, 346 new arrays given a slot of their own
ctorfix: 796 constructors put back in 777 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
ads: the app uses Google's ads, shrunk (R8) so most of its classes were renamed: its ads go through Google's own engine calls, answered with Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-3940256099942544~3347511713 (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit, renamed): its own message runs, and its answer goes to the iPhone kit
app classes: 4430 (dropped 4 that the runtime provides)
ads: 13 classes of Google's Android ads engine left out (never run with the iPhone kit); 2791 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 0
compat: 24 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 99.1% (18703 of 18871 framework uses), 33 missing classes, 54 missing members
type limit: big methods are typed with Soot's older type assigner when it can
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (16)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.adservices.topics.GetTopicsRequest$Builder (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.adservices.measurement.MeasurementManager (3)
- android.adservices.topics.Topic (3)
- android.renderscript.Allocation (3)
- android.content.pm.ApkChecksum (2)
- android.media.AudioDescriptor (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.webkit.WebStorage$QuotaUpdater (2)
- android.adservices.measurement.DeletionRequest$Builder (1)
- android.adservices.topics.GetTopicsResponse (1)
- android.adservices.topics.TopicsManager (1)
- android.app.ApplicationExitInfo (1)
- android.app.sdksandbox.sdkprovider.SdkSandboxController (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | not swapped: the app was shrunk (R8) and most of Google's ads classes were renamed, so its ads don't show | convert a build that keeps them: -keep class com.google.android.gms.ads.** { *; } in the app's ProGuard rules |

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
verify: 0 of 21181 app methods have code the JVM cannot map
autostub: 64 classes generated (46 overrides inherited from the runtime), 59 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `waitfor 10000 text:Banner loaded` -> ok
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
- full relayout: 0.2 ms, 26 views measured
- one-view relayout: 0.11 ms, 12 views measured

## Notes (system actions)
- ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
- ads banner 1 ca-app-pub-3940256099942544/2934735716 kind 0 390.0x50.0
- ads load interstitial 2 ca-app-pub-3940256099942544/4411468910
- ads load rewarded 3 ca-app-pub-3940256099942544/1712485313
- ads show 2
- ads load interstitial 4 ca-app-pub-3940256099942544/4411468910
- ads show 3
- ads load rewarded 5 ca-app-pub-3940256099942544/1712485313
- ads native load 6 ca-app-pub-3940256099942544/3986624511 x1 (media 0, AdChoices 1, muted true)
- ads native show 16777216:
- ads native show 16777216:
- ads native show 16777216: headline 302x19 call to action 87x48 icon 40x40 body 342x15 media 342x120

## Log (last 200 lines)
```
droid: start lab.adscheck density 3.0 screen 1170x2289
droid: provider com.google.android.gms.ads.MobileAdsInitProvider not created: java.lang.ClassNotFoundException: com.google.android.gms.ads.MobileAdsInitProvider
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/UserMessagingPlatform: Use new ConsentDebugSettings.Builder().addTestDeviceHashedId("831189BFC6775393F786FFD7CC6A39EB") to set this as a debug device.
D/UserMessagingPlatform: Stored info not exists: IABTCF_TCString
D/UserMessagingPlatform: Stored info not exists: IABGPP_HDR_GppString
D/UserMessagingPlatform: Stored info not exists: IABGPP_GppSID
D/UserMessagingPlatform: Stored info not exists: IABUSPrivacy_String
D/UserMessagingPlatform: Action[write]: {"UMP_eids":"95406012"}
D/UserMessagingPlatform: Writing to storage: [UMP_eids] 95406012
D/UserMessagingPlatform: Action[write]: {"IABTCF_gdprApplies":0,"UMP_consentModeValues":"4444","IABTCF_CmpSdkID":300}
D/UserMessagingPlatform: Writing to storage: [IABTCF_gdprApplies] 0
D/UserMessagingPlatform: Writing to storage: [UMP_consentModeValues] 4444
D/UserMessagingPlatform: Writing to storage: [IABTCF_CmpSdkID] 300

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
missing parts: 0 Android parts called but not translated; 99.1% of Android uses covered
abc limit: already in MobiVM's compiler
type limit: already in MobiVM's compiler
autostub: 64 classes generated (46 overrides inherited from the runtime), 59 members added, 0 filled in
app: Ads Check 1.0 (1), orientation any
icon: none (the app has no launcher icon this could draw)
reach: 23188 methods, under 60000: every class is kept
case fix: no class names that differ only in case
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
licences: notices for 4 parts in the app (licenses/THIRD-PARTY-NOTICES.txt)
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 2832 (no earlier build here)
Simulator build: exit 0 in 514 s
classes unchanged since the last arm64 build: 0 of 2832 (no earlier build here)
iPhone build: exit 0 in 430 s
IPA: debug symbols moved out to AdsCheckMin-symbols.zip (26.4 MB -> 15.7 MB)
total 54792
drwxr-xr-x   6 runner  staff       192 Dec 29 09:57 .
drwxr-xr-x  18 runner  staff       576 Dec 29 09:50 ..
-rw-r--r--   1 runner  staff  10669874 Dec 29 09:57 AdsCheckMin-symbols.zip
drwxrwxrwx  11 runner  staff       352 Dec 29 09:57 AdsCheckMin.app
drwxrwxrwx   3 runner  staff        96 Dec 29 09:57 AdsCheckMin.app.dSYM
-rw-r--r--   1 runner  staff  15680682 Dec 29 09:57 AdsCheckMin.ipa
missing parts: 0 Android parts called but not translated; 99.1% of Android uses covered; IPA built
