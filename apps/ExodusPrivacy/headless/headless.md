SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 1 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Apps' -> opened a dialog
- tap 'Search' -> opened a dialog
- tap 'Sort by' -> opened a dialog
- tap 'Application Logo' -> opened a dialog
- tap 'Refresh' -> opened a dialog
- tap 'Trackers' -> opened a dialog; error: droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread
- tap 'Open most frequent trackers page' -> opened a dialog
- tap 'About' -> opened a dialog
- errors after taps: 1

## Errors after taps (first line of each)
- droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 2.1 ms, 139 views measured
- one-view relayout: 0.18 ms, 18 views measured

## Speed on the bench (taps)
- tap response: median 2.7 ms, worst 479.2 ms over 8 taps
- frame rate after taps: 59.9 fps (1 of 720 frames dropped)

## Notes (system actions)
- open https://reports.exodus-privacy.eu.org/trackers/stats/

## Log (last 200 lines)
```
D/ExodusDatabaseRepository: Adding Tracker Tenjin to DB.
D/ExodusDatabaseRepository: Adding Tracker Tapstream to DB.
D/ExodusDatabaseRepository: Adding Tracker Singular to DB.
D/ExodusDatabaseRepository: Adding Tracker CallDorado to DB.
D/ExodusDatabaseRepository: Adding Tracker UXCam to DB.
D/ExodusDatabaseRepository: Adding Tracker Upsight to DB.
D/ExodusDatabaseRepository: Adding Tracker Appcelerator Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Adbrix to DB.
D/ExodusDatabaseRepository: Adding Tracker Cauly to DB.
D/ExodusDatabaseRepository: Adding Tracker Tapdaq to DB.
D/ExodusDatabaseRepository: Adding Tracker Verve to DB.
D/ExodusDatabaseRepository: Adding Tracker Apsalar to DB.
D/ExodusDatabaseRepository: Adding Tracker PingStart to DB.
D/ExodusDatabaseRepository: Adding Tracker Keen to DB.
D/ExodusDatabaseRepository: Adding Tracker Revmob to DB.
D/ExodusDatabaseRepository: Adding Tracker Emarsys Predict to DB.
D/ExodusDatabaseRepository: Adding Tracker Lotame to DB.
D/ExodusDatabaseRepository: Adding Tracker FollowAnalytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Chartbeat to DB.
D/ExodusDatabaseRepository: Adding Tracker MoEngage to DB.
D/ExodusDatabaseRepository: Adding Tracker Altamob to DB.
D/ExodusDatabaseRepository: Adding Tracker Tealeaf to DB.
D/ExodusDatabaseRepository: Adding Tracker AMoAd to DB.
D/ExodusDatabaseRepository: Adding Tracker AdAdapted to DB.
D/ExodusDatabaseRepository: Adding Tracker AdMuing to DB.
D/ExodusDatabaseRepository: Adding Tracker Adcash to DB.
D/ExodusDatabaseRepository: Adding Tracker Admixer to DB.
D/ExodusDatabaseRepository: Adding Tracker Admost to DB.
D/ExodusDatabaseRepository: Adding Tracker Alohalytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Amobee to DB.
D/ExodusDatabaseRepository: Adding Tracker Anagog to DB.
D/ExodusDatabaseRepository: Adding Tracker Bazaarvoice to DB.
D/ExodusDatabaseRepository: Adding Tracker BeaconsInSpace (Fysical) to DB.
D/ExodusDatabaseRepository: Adding Tracker Conversant to DB.
D/ExodusDatabaseRepository: Adding Tracker Glympse to DB.
D/ExodusDatabaseRepository: Adding Tracker Herow to DB.
D/ExodusDatabaseRepository: Adding Tracker Placer to DB.
D/ExodusDatabaseRepository: Adding Tracker PushSpring to DB.
D/ExodusDatabaseRepository: Adding Tracker Pyze to DB.
D/ExodusDatabaseRepository: Adding Tracker Radar to DB.
D/ExodusDatabaseRepository: Adding Tracker Roximity to DB.
D/ExodusDatabaseRepository: Adding Tracker Sentiance to DB.
D/ExodusDatabaseRepository: Adding Tracker SmartLook to DB.
D/ExodusDatabaseRepository: Adding Tracker Square Metrics to DB.
D/ExodusDatabaseRepository: Adding Tracker TalkingData to DB.
D/ExodusDatabaseRepository: Adding Tracker flymob to DB.
D/ExodusDatabaseRepository: Adding Tracker AdFalcon to DB.
D/ExodusDatabaseRepository: Adding Tracker Bitly to DB.
D/ExodusDatabaseRepository: Adding Tracker Enhance to DB.
D/ExodusDatabaseRepository: Adding Tracker Esri ArcGIS to DB.
D/ExodusDatabaseRepository: Adding Tracker GIPHY Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Heap to DB.
D/ExodusDatabaseRepository: Adding Tracker Inneractive to DB.
D/ExodusDatabaseRepository: Adding Tracker MDOTM to DB.
D/ExodusDatabaseRepository: Adding Tracker Metaps to DB.
D/ExodusDatabaseRepository: Adding Tracker Parse.ly to DB.
D/ExodusDatabaseRepository: Adding Tracker Pollfish to DB.
D/ExodusDatabaseRepository: Adding Tracker Qualtrics to DB.
D/ExodusDatabaseRepository: Adding Tracker Tamoco to DB.
D/ExodusDatabaseRepository: Adding Tracker Vpon to DB.
D/ExodusDatabaseRepository: Adding Tracker YuMe to DB.
D/ExodusDatabaseRepository: Adding Tracker Zapr to DB.
D/ExodusDatabaseRepository: Adding Tracker mediba to DB.
D/ExodusDatabaseRepository: Adding Tracker Google AdMob to DB.
D/ExodusDatabaseRepository: Adding Tracker Unacast Pure to DB.
D/ExodusDatabaseRepository: Adding Tracker Factual to DB.
D/ExodusDatabaseRepository: Adding Tracker Footmarks to DB.
D/ExodusDatabaseRepository: Adding Tracker OzTAM to DB.
D/ExodusDatabaseRepository: Adding Tracker Receptiv (formerly Mediabrix) to DB.
D/ExodusDatabaseRepository: Adding Tracker Tutela to DB.
D/ExodusDatabaseRepository: Adding Tracker Twine Data to DB.
D/ExodusDatabaseRepository: Adding Tracker Verizon Ads to DB.
D/ExodusDatabaseRepository: Adding Tracker adPOPcorn to DB.
D/ExodusDatabaseRepository: Adding Tracker maio by i-mobile to DB.
D/ExodusDatabaseRepository: Adding Tracker 360Dialog to DB.
D/ExodusDatabaseRepository: Adding Tracker ABTasty to DB.
D/ExodusDatabaseRepository: Adding Tracker ACRCloud to DB.
D/ExodusDatabaseRepository: Adding Tracker Aarki to DB.
D/ExodusDatabaseRepository: Adding Tracker Actv8me to DB.
D/ExodusDatabaseRepository: Adding Tracker IAB Open Measurement to DB.
D/ExodusDatabaseRepository: Adding Tracker Huawei Mobile Services (HMS) Core to DB.
D/ExodusDatabaseRepository: Adding Tracker Akamai MAP to DB.
D/ExodusDatabaseRepository: Adding Tracker Mail.ru to DB.
D/ExodusDatabaseRepository: Adding Tracker Airpush to DB.
D/ExodusDatabaseRepository: Adding Tracker Alimama (formerly AdsMogo) to DB.
D/ExodusDatabaseRepository: Adding Tracker AnySDK to DB.
D/ExodusDatabaseRepository: Adding Tracker Button to DB.
D/ExodusDatabaseRepository: Adding Tracker Carto (formerly Nutiteq) to DB.
D/ExodusDatabaseRepository: Adding Tracker Didomi to DB.
D/ExodusDatabaseRepository: Adding Tracker JiGuang Aurora Mobile JPush to DB.
D/ExodusDatabaseRepository: Adding Tracker Jumio to DB.
D/ExodusDatabaseRepository: Adding Tracker Lenddo to DB.
D/ExodusDatabaseRepository: Adding Tracker POKKT to DB.
D/ExodusDatabaseRepository: Adding Tracker Prebid Mobile to DB.
D/ExodusDatabaseRepository: Adding Tracker SK planet Tad to DB.
D/ExodusDatabaseRepository: Adding Tracker Split to DB.
D/ExodusDatabaseRepository: Adding Tracker Exponea to DB.
D/ExodusDatabaseRepository: Adding Tracker IPQualityScore to DB.
D/ExodusDatabaseRepository: Adding Tracker Opensignal to DB.
D/ExodusDatabaseRepository: Adding Tracker SignalFrame to DB.
D/ExodusDatabaseRepository: Adding Tracker X-Mode to DB.
D/ExodusDatabaseRepository: Adding Tracker OneAudience to DB.
D/ExodusDatabaseRepository: Adding Tracker OpenBack to DB.
D/ExodusDatabaseRepository: Adding Tracker PredicIO to DB.
D/ExodusDatabaseRepository: Adding Tracker AdLocus to DB.
D/ExodusDatabaseRepository: Adding Tracker Adcenix to DB.
D/ExodusDatabaseRepository: Adding Tracker Admitad to DB.
D/ExodusDatabaseRepository: Adding Tracker AutoNavi / Amap to DB.
D/ExodusDatabaseRepository: Adding Tracker IBM Digital Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker Pangle to DB.
D/ExodusDatabaseRepository: Adding Tracker YOC VIS.X to DB.
D/ExodusDatabaseRepository: Adding Tracker Ad Generation to DB.
D/ExodusDatabaseRepository: Adding Tracker Adjoe to DB.
D/ExodusDatabaseRepository: Adding Tracker AppVador to DB.
D/ExodusDatabaseRepository: Adding Tracker Appodeal Stack to DB.
D/ExodusDatabaseRepository: Adding Tracker AppsGeyser to DB.
D/ExodusDatabaseRepository: Adding Tracker BidMachine to DB.
D/ExodusDatabaseRepository: Adding Tracker BugSense to DB.
D/ExodusDatabaseRepository: Adding Tracker BuzzAd Benefit to DB.
D/ExodusDatabaseRepository: Adding Tracker GOM Factory AdPie to DB.
D/ExodusDatabaseRepository: Adding Tracker JumpTap to DB.
D/ExodusDatabaseRepository: Adding Tracker LoopMe to DB.
D/ExodusDatabaseRepository: Adding Tracker Raygun to DB.
D/ExodusDatabaseRepository: Adding Tracker RjFun to DB.
D/ExodusDatabaseRepository: Adding Tracker SuperAwesome to DB.
D/ExodusDatabaseRepository: Adding Tracker TapResearch to DB.
D/ExodusDatabaseRepository: Adding Tracker Tappx to DB.
D/ExodusDatabaseRepository: Adding Tracker ThinkingData Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker VKontakte SDK to DB.
D/ExodusDatabaseRepository: Adding Tracker Virgo Mobile to DB.
D/ExodusDatabaseRepository: Adding Tracker Zoho Analytics to DB.
D/ExodusDatabaseRepository: Adding Tracker fineboost to DB.
D/ExodusDatabaseRepository: Adding Tracker Acuant to DB.
D/ExodusDatabaseRepository: Adding Tracker Anvato (A Google Company) to DB.
D/ExodusDatabaseRepository: Adding Tracker Blesh to DB.
D/ExodusDatabaseRepository: Adding Tracker Bluecats to DB.
D/ExodusDatabaseRepository: Adding Tracker CoolaData to DB.
D/ExodusDatabaseRepository: Adding Tracker FLUZO to DB.
D/ExodusDatabaseRepository: Adding Tracker Facebook Flipper to DB.
D/ExodusDatabaseRepository: Adding Tracker GPShopper to DB.
D/ExodusDatabaseRepository: Adding Tracker IndoorAtlas to DB.
D/ExodusDatabaseRepository: Adding Tracker Janrain to DB.
D/ExodusDatabaseRepository: Adding Tracker MOCA to DB.
D/ExodusDatabaseRepository: Adding Tracker Point Inside to DB.
D/ExodusDatabaseRepository: Adding Tracker Proximi.io to DB.
D/ExodusDatabaseRepository: Adding Tracker ScoreLoop to DB.
D/ExodusDatabaseRepository: Adding Tracker Alooma to DB.
D/ExodusDatabaseRepository: Adding Tracker Analytics by NPAW (Youbora Suite) to DB.
D/ExodusDatabaseRepository: Adding Tracker Beintoo to DB.
D/ExodusDatabaseRepository: Adding Tracker Bolts to DB.
D/ExodusDatabaseRepository: Adding Tracker Cedexis Radar to DB.
D/ExodusDatabaseRepository: Adding Tracker Cifrasoft to DB.
D/ExodusDatabaseRepository: Adding Tracker Flowsense to DB.
D/ExodusDatabaseRepository: Adding Tracker Geniee to DB.
D/ExodusDatabaseRepository: Adding Tracker Huq Sourcekit to DB.
D/ExodusDatabaseRepository: Adding Tracker Insider to DB.
D/ExodusDatabaseRepository: Adding Tracker Mopinion to DB.
D/ExodusDatabaseRepository: Adding Tracker OfferToro to DB.
D/ExodusDatabaseRepository: Adding Tracker OpenTelemetry (OpenCensus, OpenTracing) to DB.
D/ExodusDatabaseRepository: Adding Tracker Snapchat Login Kit to DB.
D/ExodusDatabaseRepository: Adding Tracker Zendrive to DB.
D/ExodusDatabaseRepository: Adding Tracker fullstory to DB.
D/ExodusDatabaseRepository: Adding Tracker Pendo to DB.
D/ExodusDatabaseRepository: Adding Tracker Plexure to DB.
D/ExodusDatabaseRepository: Adding Tracker Swirl to DB.
D/ExodusDatabaseRepository: Adding Tracker Treasure Data to DB.
D/ExodusDatabaseRepository: Adding Tracker IBM Mobile Marketing (Acoustic) to DB.
D/ExodusDatabaseRepository: Adding Tracker Solar2D (Corona) to DB.
D/ExodusDatabaseRepository: Adding Tracker Amazon Mobile Analytics (Amplify) to DB.
D/ExodusDatabaseRepository: Adding Tracker AD(X) to DB.
D/ExodusDatabaseRepository: Adding Tracker AdGateMedia to DB.
D/ExodusDatabaseRepository: Adding Tracker AdMarvel to DB.
D/ExodusDatabaseRepository: Adding Tracker AdTiming to DB.
D/ExodusDatabaseRepository: Adding Tracker Adjust Unbotify to DB.
D/ExodusDatabaseRepository: Adding Tracker LotaData to DB.
D/ExodusDatabaseRepository: Adding Tracker Marketo (an Adobe Company) to DB.
D/ExodusDatabaseRepository: Adding Tracker PlaytestCloud Event Tracking to DB.
D/ExodusDatabaseRepository: Adding Tracker Rollbar to DB.
D/ExodusDatabaseRepository: Adding Tracker Snap Ad Kit to DB.
D/ExodusDatabaseRepository: Adding Tracker Synerise to DB.
D/ExodusDatabaseRepository: Adding Tracker UserExperior to DB.
D/ExodusDatabaseRepository: Adding Tracker Vdopia to DB.
D/ExodusDatabaseRepository: Adding Tracker AdGem to DB.
D/ExodusDatabaseRepository: Adding Tracker AdTrial to DB.
D/ExodusDatabaseRepository: Adding Tracker Pincrux to DB.
D/ExodusDatabaseRepository: Adding Tracker Tutucloud to DB.
D/ExodusDatabaseRepository: Adding Tracker Veloxity to DB.
D/ExodusDatabaseRepository: Adding Tracker Yoadx to DB.
D/ExodusDatabaseRepository: Adding Tracker Coulus Coelib to DB.
D/ExodusDatabaseRepository: Adding Tracker ACRA to DB.
D/ExodusDatabaseRepository: Adding Tracker Backtrace to DB.
D/ExodusDatabaseRepository: Adding Tracker Sentry to DB.
D/ExodusDatabaseRepository: Adding Tracker Yueying Crash SDK to DB.
D/ExodusUpdateService: Done saving tracker data.
D/ExodusDatabaseRepository: Adding app Exodus to DB.
D/ExodusUpdateService: Done saving app details.
D/ExodusUpdateService: onDestroy called.
droid-crash: Service.onDestroy: java.lang.IllegalStateException: Method handleLifecycleEvent must be called on the main thread
	at tx0.e(Unknown Source)
	at tx0.f(Unknown Source)
	at dt1$a.run(Unknown Source)
	at dt1.a(Unknown Source)
	at vx0.onDestroy(Unknown Source)
	at org.eu.exodus_privacy.exodusprivacy.ExodusUpdateService.onDestroy(Unknown Source)
	at lab.droid.Services$3.run(Services.java:51)
	at lab.droid.Droid.guard(Droid.java:467)
	at lab.droid.Services.stopNamed(Services.java:51)
	at lab.droid.Services.stopSelf(Services.java:48)
	at android.app.Service.stopSelf(Service.java:24)
	at org.eu.exodus_privacy.exodusprivacy.ExodusUpdateService.stopService(Unknown Source)
	at org.eu.exodus_privacy.exodusprivacy.ExodusUpdateService.access$stopService(Unknown Source)
	at org.eu.exodus_privacy.exodusprivacy.ExodusUpdateService$updateAllDatabase$2$2$1.invokeSuspend(Unknown Source)
	at gc.resumeWith(Unknown Source)
	at h00.run(Unknown Source)
	at xx0$a.run(Unknown Source)
	at j02.run(Unknown Source)
	at qs$a.run(Unknown Source)

W/CustomTabsClient: Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.
headless: open https://reports.exodus-privacy.eu.org/trackers/stats/
```
