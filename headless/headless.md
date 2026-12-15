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
- full relayout: 0.3 ms, 44 views measured
- one-view relayout: 0.09 ms, 12 views measured

## Notes (system actions)
- open https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html

## Log (last 200 lines)
```
droid: start com.fengchengxiuyu.xapk.extractor.gp density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/LicenseClient: Local install check failed due to wrong installer.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/GASS: Clearcut logging disabled
I/Ads: Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("414404FF61E259D9A3793C9402DCC009")) to get test ads on this device.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/Ads: Not retrying to fetch app settings
W/ServiceBindIntentUtils: Dynamic intent resolution failed: android.os.RemoteException: Failed to acquire ContentProviderClient
W/ServiceBindIntentUtils: Dynamic lookup for intent failed for action: com.google.android.gms.appset.service.START
droid-missing: dalvik.system.BaseDexClassLoader.<init>
droid-missing: dalvik.system.DexClassLoader.<init>
D/zzbcg: File /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/headless/data/cache/1762298034389.dex not found. No need for deletion
D/GASS: Clearcut logging disabled
droid-missing: android.content.pm.PackageManager.requestChecksums()
I/Ads: Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/Ads: Invoke Firebase method getInstance error.
W/Ads: The Google Mobile Ads SDK will not integrate with Firebase. Admob/Firebase integration requires the latest Firebase SDK jar, but Firebase SDK is either missing or out of date
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/Ads: Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("414404FF61E259D9A3793C9402DCC009")) to get test ads on this device.
I/Ads: Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
D/LicenseClient: Connecting to the main licensing service...
droid-gms: bind com.android.vending.licensing.ILicensingService (com.android.vending): not available
droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending
droid-gms: Play services API 116 (com.google.android.gms.gass.START): not available on iPhone, the app's call fails cleanly
droid-gms: Play services API 300 (com.google.android.gms.appset.service.START): not available on iPhone, the app's call fails cleanly
D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
W/Ads: Not retrying to fetch app settings
W/Ads: Not retrying to fetch app settings
W/GooglePlayServicesUtil: Google Play services out of date for com.fengchengxiuyu.xapk.extractor.gp.  Requires 254730000 but found 250632035
W/GooglePlayServicesUtil: Google Play services out of date for com.fengchengxiuyu.xapk.extractor.gp.  Requires 254730000 but found 250632035
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-gms: advertising ID asked for: none on iPhone, answered as a deleted one (zeros, tracking limited)
droid-missing: WebView web page (shown as its address)
headless: open https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html
D/LicenseClient: Connecting to the main licensing service...
D/LicenseClient: Retry #2. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
D/LicenseClient: Connecting to the main licensing service...
D/LicenseClient: Retry #3. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
D/LicenseClient: Connecting to the main licensing service...
E/LicenseClient: Error while checking license: com.pairip.licensecheck.LicenseCheckException: Could not bind with the licensing service: com.android.vending.licensing.ILicensingService
	at com.pairip.licensecheck.LicenseClient.bindToLicensingService(Unknown Source)
	at com.pairip.licensecheck.LicenseClient.lambda$retryOrThrow$1(Unknown Source)
	at com.pairip.licensecheck.LicenseClient.$r8$lambda$x_INbtAE1cLJhbPOU3l3uRiKDN8(Unknown Source)
	at com.pairip.licensecheck.LicenseClient$$ExternalSyntheticLambda12.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:53)

I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/Ads: Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList("414404FF61E259D9A3793C9402DCC009")) to get test ads on this device.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
I/Ads: Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.
W/Ads: Not retrying to fetch app settings
W/GooglePlayServicesUtil: Google Play services out of date for com.fengchengxiuyu.xapk.extractor.gp.  Requires 254730000 but found 250632035
droid-missing: framework drawable @android:drawable/stat_notify_sync
```
