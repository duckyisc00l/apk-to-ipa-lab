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
I/adscheck: interstitial showing
I/adscheck: Interstitial closed
droid-ads: interstitial ca-app-pub-3940256099942544/1033173712 -> ca-app-pub-3940256099942544/4411468910
headless: ads load interstitial 5 ca-app-pub-3940256099942544/4411468910
droid-ads: interstitial loaded
I/adscheck: interstitial loaded
headless: ads show 4
I/adscheck: reward 10 coins
I/adscheck: Rewarded closed
droid-ads: rewarded ca-app-pub-3940256099942544/5224354917 -> ca-app-pub-3940256099942544/1712485313
headless: ads load rewarded 6 ca-app-pub-3940256099942544/1712485313
droid-ads: rewarded loaded
I/adscheck: rewarded loaded
I/adscheck: Native loading
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
droid-ads: engine native ca-app-pub-3940256099942544/2247696110 -> ca-app-pub-3940256099942544/3986624511 (1)
headless: ads native load 7 ca-app-pub-3940256099942544/3986624511 x1 (media 0, AdChoices 1, muted true)
droid-ads: native ad loaded: Test Ad: Google Native Ad
E/DynamiteModule: Invalid GmsCore APK, remote loading disabled.
headless: ads native show 16777216:
headless: ads native show 16777216:
I/adscheck: Native: Test Ad: Google Native Ad
headless: ads native show 16777216: headline 302x19 call to action 87x48 icon 40x40 body 342x15 media 342x120
I/adscheck: native impression
```
