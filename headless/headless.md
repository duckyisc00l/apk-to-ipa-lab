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
D/UserMessagingPlatform: Action[write]: {"UMP_cdd":"ChQtMzk3ODEzNjAwMzgyMjc5NTk4ORIMCIn_zdkGEND7wKwC"}
D/UserMessagingPlatform: Writing to storage: [UMP_cdd] ChQtMzk3ODEzNjAwMzgyMjc5NTk4ORIMCIn_zdkGEND7wKwC
I/adscheck: consent status 1, can request ads true
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-gms: ads: no iPhone ad codes were given to the converter, so Google's test ads show (they earn nothing)
droid-ads: starting Google's iPhone ads kit (app ca-app-pub-3940256099942544~1458002511)
headless: ads start (test devices , child -1, under age -1, rating , consent false, tracking prompt false)
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: engine: ClientApi call 18 (an ad format the iPhone kit doesn't have here) answered with nothing
W/Ads: Could not get remote AdPreloaderCreator.
m2.c: Could not load creator class.
	at com.google.android.gms.internal.ads.dj.b(Unknown Source)
	at e1.k.b(Unknown Source)
	at e1.o.d(Unknown Source)
	at com.google.android.gms.internal.ads.dj.<init>(Unknown Source)
	at lab.adscheck.MainActivity.b(Unknown Source)
	at com.google.android.gms.internal.consent_sdk.j.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:75)
Caused by: java.lang.ClassNotFoundException: com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl
	at java.base/java.lang.ClassLoader.findClass(ClassLoader.java:723)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at dalvik.system.BaseDexClassLoader.loadClass(BaseDexClassLoader.java:15)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 9 more

E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/Ads: Could not get remote AdPreloaderCreator.
m2.c: Could not load creator class.
	at com.google.android.gms.internal.ads.dj.b(Unknown Source)
	at e1.k.b(Unknown Source)
	at e1.o.d(Unknown Source)
	at com.google.android.gms.internal.ads.dj.<init>(Unknown Source)
	at lab.adscheck.MainActivity.b(Unknown Source)
	at com.google.android.gms.internal.consent_sdk.j.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:75)
Caused by: java.lang.ClassNotFoundException: com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl
	at java.base/java.lang.ClassLoader.findClass(ClassLoader.java:723)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at dalvik.system.BaseDexClassLoader.loadClass(BaseDexClassLoader.java:15)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 9 more

E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
W/Ads: Could not get remote AdPreloaderCreator.
m2.c: Could not load creator class.
	at com.google.android.gms.internal.ads.dj.b(Unknown Source)
	at e1.k.b(Unknown Source)
	at e1.o.d(Unknown Source)
	at com.google.android.gms.internal.ads.dj.<init>(Unknown Source)
	at lab.adscheck.MainActivity.b(Unknown Source)
	at com.google.android.gms.internal.consent_sdk.j.run(Unknown Source)
	at android.os.Handler$Task.run(Handler.java:38)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:137)
	at lab.droid.headless.Main.main(Main.java:75)
Caused by: java.lang.ClassNotFoundException: com.google.android.gms.ads.AdPreloaderRemoteCreatorImpl
	at java.base/java.lang.ClassLoader.findClass(ClassLoader.java:723)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:592)
	at dalvik.system.BaseDexClassLoader.loadClass(BaseDexClassLoader.java:15)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 9 more

E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: iPhone ads kit started
I/adscheck: ads ready: [com.google.android.gms.ads.MobileAds]
droid-ads: engine banner ca-app-pub-3940256099942544/6300978111 -> ca-app-pub-3940256099942544/2934735716 (390.0x50.0, kind 0)
headless: ads banner 1 ca-app-pub-3940256099942544/2934735716 kind 0 390.0x50.0
droid-ads: engine interstitial ca-app-pub-3940256099942544/1033173712 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 2 ca-app-pub-3940256099942544/4411468910
droid-ads: engine rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 3 ca-app-pub-3940256099942544/1712485313
I/adscheck: Banner loaded
I/adscheck: interstitial loaded
I/adscheck: rewarded loaded
I/adscheck: banner impression
headless: ads show 2
I/adscheck: interstitial showing
I/adscheck: Interstitial closed
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: engine interstitial ca-app-pub-3940256099942544/1033173712 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 4 ca-app-pub-3940256099942544/4411468910
I/adscheck: interstitial loaded
headless: ads show 3
I/adscheck: reward 10 coins
I/adscheck: Rewarded closed
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: engine rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 5 ca-app-pub-3940256099942544/1712485313
I/adscheck: rewarded loaded
I/adscheck: Native loading
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: engine native ca-app-pub-3940256099942544/2247696110 -> ca-app-pub-3940256099942544/3986624511 (1)
headless: ads native load 6 ca-app-pub-3940256099942544/3986624511 x1 (media 0, AdChoices 1, muted true)
droid-ads: native ad loaded: Test Ad: Google Native Ad
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
headless: ads native show 16777216:
headless: ads native show 16777216:
I/adscheck: Native: Test Ad: Google Native Ad
headless: ads native show 16777216: headline 302x19 call to action 87x48 icon 40x40 body 342x15 media 342x120
I/adscheck: native impression
```
