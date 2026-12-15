SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'

## Exploring (taps on the app's screens)
- tap 'OK' -> the app closed its screen
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.05 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vivaldi.browser density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=8.3.4192.139 (541920139) minSdkVersion=29 processName=com.vivaldi.browser isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at g67.d(Unknown Source)
	at g67.a(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.e(Unknown Source)
	at fyc.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:71)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/cr_ChromeCrashReporter: Invalid configuration
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
droid-missing: ContentResolver.query content://androidx.car.app.connection
I/cr_DisplayManager: Is Display Topology available: false
droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'
	at J.N.J(Native Method)
	at o62.g(Unknown Source)
	at lz4.a(Unknown Source)
	at lz4.j(Unknown Source)
	at q42.onCreate(Unknown Source)
	at d60.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

I/cr_AppRestriction: Policy received. Runtime: [14], result: [false]
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
```
