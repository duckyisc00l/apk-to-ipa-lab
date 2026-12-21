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
- one-view relayout: 0.03 ms, 8 views measured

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
I/AppCompatViewInflater: app:theme is now deprecated. Please move to using android:theme instead.
droid-missing: app picture #0x7f080017 (not in this download: its screen-size split APK is missing)
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-ads: banner ca-app-pub-9692336508752320/5614888326 -> ca-app-pub-3940256099942544/2934735716 (320x50_mb, 320.0x50.0)
headless: ads banner 3 ca-app-pub-3940256099942544/2934735716 kind 0 320.0x50.0
droid-missing: framework drawable @android:drawable/stat_notify_sync
droid-ads: banner loaded (320x50)
D/showAdmobBanner: onAdLoaded.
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

```
