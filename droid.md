# Android-lite: PackageManager

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 4 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 18778 classes
ctorfix: 92 interface-method calls fixed in 56 classes
ctorfix: 11 super calls on indirect superinterfaces routed through a direct one in 9 classes
ctorfix: 1 super calls that named their own class pointed at the superclass
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 27 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3 methods with mixed-up value kinds repaired, 1304 with too small a max stack, 526 new arrays given a slot of their own
ctorfix: 33 constructors put back in 32 classes
app classes: 18774 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0; native methods with no stand-in: 1
compat: 33 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 94 files from the APK added to app.jar
coverage: 99.1% (77060 of 77736 framework uses), 108 missing classes, 237 missing members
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
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |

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
verify: 0 of 111581 app methods have code the JVM cannot map
autostub: 163 classes generated (132 overrides inherited from the runtime), 238 members added, 0 filled in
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
- dalvik.system.BaseDexClassLoader.<init>
- dalvik.system.DexClassLoader.<init>
- android.content.pm.PackageManager.requestChecksums()
- bindService com.android.vending.licensing.ILicensingService com.android.vending
- WebView web page (shown as its address)
- app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
- framework drawable @android:drawable/stat_notify_sync

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 44 views measured
- one-view relayout: 0.07 ms, 12 views measured

## Notes (system actions)
- open https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html

## Log (last 200 lines)
```
droid: start com.fengchengxiuyu.xapk.extractor.gp density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/LicenseClient: Local install check failed due to wrong installer.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/GASS: Clearcut logging disabled
I/Ads: Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("C0FE875BD918808F8DCDCDF80EB75D86")) to get test ads on this device.
W/Ads: Not retrying to fetch app settings
W/ServiceBindIntentUtils: Dynamic intent resolution failed: android.os.RemoteException: Failed to acquire ContentProviderClient
W/ServiceBindIntentUtils: Dynamic lookup for intent failed for action: com.google.android.gms.appset.service.START
droid-missing: dalvik.system.BaseDexClassLoader.<init>
droid-missing: dalvik.system.DexClassLoader.<init>
D/zzbcg: File /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/1762298034389.dex not found. No need for deletion
droid-missing: android.content.pm.PackageManager.requestChecksums()
D/GASS: Clearcut logging disabled
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/Ads: Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.
W/Ads: Invoke Firebase method getInstance error.
W/Ads: The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date
D/LicenseClient: Connecting to the main licensing service...
droid-gms: bind com.android.vending.licensing.ILicensingService (com.android.vending): not available
droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-gms: Play services API 116 (com.google.android.gms.gass.START): not available on iPhone, the app's call fails cleanly
droid-gms: Play services API 300 (com.google.android.gms.appset.service.START): not available on iPhone, the app's call fails cleanly
I/Ads: Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("C0FE875BD918808F8DCDCDF80EB75D86")) to get test ads on this device.
D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.DexClassLoader.<init> (2)
- dalvik.system.BaseDexClassLoader.<init> (2)
- bindService com.android.vending.licensing.ILicensingService com.android.vending (2)
- android.content.pm.PackageManager.requestChecksums() (2)
- framework drawable @android:drawable/stat_notify_sync (1)
- app picture #0x7f080017 (not in this download: its screen-size split APK is missing) (1)
- WebView web page (shown as its address) (1)
missing parts: 7 Android parts called but not translated; 99.1% of Android uses covered
autostub: 163 classes generated (132 overrides inherited from the runtime), 238 members added, 0 filled in
app: Package Manager 1.2.6 (126), orientation any
icon: lab-appicon.png, with an asset catalog
reach: 15893 of 19418 classes (81%), 100349 of 119368 methods (84%) can run; 3386 kept by name
MobiVM heap: 4300m
MobiVM sim build: still going after 6000 s, stopped (see robovm-slow-sim.txt)
Simulator build: exit 143 in 6001 s
MobiVM ipa build: still going after 6000 s, stopped (see robovm-slow-ipa.txt)
iPhone build: exit 143 in 6000 s
total 0
drwxr-xr-x   2 runner  staff   64 Dec 16 07:01 .
drwxr-xr-x  19 runner  staff  608 Dec 16 08:41 ..
missing parts: 7 Android parts called but not translated; 99.1% of Android uses covered; IPA build failed
