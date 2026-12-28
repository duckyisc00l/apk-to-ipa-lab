# Android-lite: 6APKPure

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 18778 classes
ctorfix: 92 interface-method calls fixed in 56 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1 super calls that named their own class pointed at the superclass
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 27 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5158 shared return tails copied onto their paths in 2967 methods
ctorfix: 3 methods with mixed-up value kinds repaired, 1304 with too small a max stack, 526 new arrays given a slot of their own
ctorfix: 33 constructors put back in 32 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd, RewardedAd, AppOpenAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is @string/admob_app_id (not used on iPhone)
ads: the app asks for consent itself (Google's consent kit): that goes to the iPhone consent kit too
app classes: 18749 (dropped 32 that the runtime provides)
ads: 110 classes of Google's Android ads engine left out (never run with the iPhone kit); 7181 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 1
compat: 33 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.2% (76662 of 77316 framework uses), 105 missing classes, 226 missing members
type limit: big methods are typed with Soot's older type assigner when it can
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.location.GnssStatus (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.view.WindowInsetsAnimationController (10)
- android.adservices.adselection.AdSelectionConfig$Builder (9)
- android.adservices.customaudience.CustomAudience$Builder (9)
- android.app.RemoteAction (9)
- android.view.FrameMetrics (9)
- android.location.GpsSatellite (8)
- android.webkit.ServiceWorkerWebSettings (8)
- android.graphics.pdf.PdfDocument (7)
- android.adservices.measurement.DeletionRequest$Builder (6)
- android.adservices.measurement.MeasurementManager (6)
- android.adservices.measurement.WebSourceRegistrationRequest$Builder (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.graphics.RegionIterator (5)
- android.print.PrintAttributes$MediaSize (5)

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
verify: 0 of 110875 app methods have code the JVM cannot map
autostub: 158 classes generated (125 overrides inherited from the runtime), 234 members added, 0 filled in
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
- bindService com.android.vending.licensing.ILicensingService com.android.vending
- app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
- framework drawable @android:drawable/stat_notify_sync

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.04 ms, 8 views measured

## Notes (system actions)
- ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
- ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
- ads load app open 2 ca-app-pub-3940256099942544/5575463023
- ads show 2
- ads banner 3 ca-app-pub-3940256099942544/2934735716 kind 0 320.0x50.0

## Log (last 200 lines)
```
droid: start com.fengchengxiuyu.xapk.extractor.gp density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: ads: no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)
droid-ads: starting Google's iPhone ads kit (app ca-app-pub-3940256099942544~1458002511)
headless: ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
I/LicenseClient: Local install check failed due to wrong installer.
D/LicenseClient: Connecting to the main licensing service...
droid-gms: bind com.android.vending.licensing.ILicensingService (com.android.vending): not available
droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending
D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
droid-ads: iPhone ads kit started
droid-ads: interstitial ca-app-pub-9692336508752320/6752760504 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 1 ca-app-pub-3940256099942544/4411468910
droid-ads: appopen ca-app-pub-9692336508752320/5439678833 -> ca-app-pub-3940256099942544/5575463023
headless: ads load app open 2 ca-app-pub-3940256099942544/5575463023
droid-ads: interstitial loaded
droid-ads: appopen loaded
D/AppOpenAdManager: App open ad loaded.
D/AppOpenAdManager: Will show ad.
headless: ads show 2
D/LicenseClient: Connecting to the main licensing service...
D/AppOpenAdManager: onAdDismissedFullScreenContent.
D/LicenseClient: Retry #2. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-ads: banner ca-app-pub-9692336508752320/5614888326 -> ca-app-pub-3940256099942544/2934735716 (320x50_mb, 320.0x50.0)
headless: ads banner 3 ca-app-pub-3940256099942544/2934735716 kind 0 320.0x50.0
droid-missing: framework drawable @android:drawable/stat_notify_sync
droid-ads: banner loaded (320x50)

## Not covered yet: Android parts the app called while running (calls)
- framework drawable @android:drawable/stat_notify_sync (2)
- bindService com.android.vending.licensing.ILicensingService com.android.vending (2)
- app picture #0x7f080017 (not in this download: its screen-size split APK is missing) (2)
missing parts: 3 Android parts called but not translated; 99.2% of Android uses covered
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
abc limit: methods too big for MobiVM's array-bounds analysis keep their bounds checks
type limit: big methods are typed with Soot's older type assigner when it can
autostub: 158 classes generated (125 overrides inherited from the runtime), 234 members added, 0 filled in
app: Package Manager 1.2.6 (126), orientation any
icon: lab-appicon.png, with an asset catalog
iPhone extensions: share
reach: 15804 of 19283 classes (81%), 99855 of 118573 methods (84%) can run; 3359 kept by name
case fix: 14 classes renamed so no two names differ only in case (a Mac's disk ignores case)
ads: Google's iPhone ads kit 13.13.0 ready ( 13M for the iPhone build)
ads: Google's iPhone ads kit 13.13.0 linked in
MobiVM heap: 8601m
classes unchanged since the last x86_64-simulator build: 0 of 2911 (no earlier build here)
Simulator build: exit 0 in 870 s
appex: share sheet entry com.duckyisc00l.6apkpure.share "XAPK Installer" added (176 MB, a copy of the app's program)
classes unchanged since the last arm64 build: 0 of 2911 (no earlier build here)
iPhone build: exit 0 in 845 s
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-q6g_hu0q/Payload/6APKPure.app/PlugIns/Share.appex: replacing existing signature
/var/folders/kl/lhh6k5f533nfshpqxfwsbm7r0000gn/T/appex-q6g_hu0q/Payload/6APKPure.app: replacing existing signature
appex: share sheet entry com.duckyisc00l.6apkpure.share "XAPK Installer" added (77 MB, a copy of the app's program)
IPA: debug symbols moved out to 6APKPure-symbols.zip (61.0 MB -> 44.1 MB)
total 123240
drwxr-xr-x   6 runner  staff       192 Dec 28 07:24 .
drwxr-xr-x  19 runner  staff       608 Dec 28 07:09 ..
-rw-r--r--   1 runner  staff  16975186 Dec 28 07:24 6APKPure-symbols.zip
drwxrwxrwx  18 runner  staff       576 Dec 28 07:23 6APKPure.app
drwxrwxrwx   3 runner  staff        96 Dec 28 07:23 6APKPure.app.dSYM
-rw-r--r--   1 runner  staff  44058498 Dec 28 07:24 6APKPure.ipa
missing parts: 3 Android parts called but not translated; 99.2% of Android uses covered; IPA built
