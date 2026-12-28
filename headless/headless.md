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
- one-view relayout: 0.06 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: offline (the converter's setting): no network, as in airplane mode
droid: start com.fengchengxiuyu.xapk.extractor.gp density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: ads: the converter's offline setting is on, so no ads load (as on a phone with no network)
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
I/LicenseClient: Local install check failed due to wrong installer.
droid-ads: appopen failed: Network error (offline)
D/AppOpenAdManager: App open ad failed to load with error: Network error (offline)
D/LicenseClient: Connecting to the main licensing service...
droid-gms: bind com.android.vending.licensing.ILicensingService (com.android.vending): not available
droid-missing: bindService com.android.vending.licensing.ILicensingService com.android.vending
droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
droid-ads: interstitial failed: Network error (offline)
D/showAdmobBanner: onAdFailedToLoad.
droid-missing: framework drawable @android:drawable/stat_notify_sync
D/LicenseClient: Retry #1. License check failed with error 'Could not bind with the licensing service: com.android.vending.licensing.ILicensingService'. Next try in 1s...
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
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:74)

```
