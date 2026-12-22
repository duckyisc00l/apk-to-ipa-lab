SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection
- drawable @drawable/APKTOOL_RENAMED_0x7f0908db (not in the build)

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NoSuchFieldException: mClassLoader

## Exploring (taps on the app's screens)
- tap 'OK' -> the app closed its screen; error: droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 3

## Errors after taps (first line of each)
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x3): java.lang.NoSuchFieldException: mClassLoader
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 43 views measured
- one-view relayout: 0.08 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 9.1 ms, worst 9.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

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
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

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
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NoSuchFieldException: mClassLoader
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at org.chromium.base.BundleUtils.f(Unknown Source)
	at q42.attachBaseContext(Unknown Source)
	at android.app.Activity.attach(Activity.java:39)
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

droid-missing: ContentResolver.query content://androidx.car.app.connection
I/cr_AppRestriction: Policy received. Runtime: [15], result: [false]
W/CarApp.Conn: Null response from content provider when checking connection to the car, treating as disconnected
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
droid: 1 widget provider(s) drawing their iPhone widgets
droid-missing: drawable @drawable/APKTOOL_RENAMED_0x7f0908db (not in the build)
droid: widget change not applied: android.content.res.Resources$NotFoundException: Drawable @drawable/APKTOOL_RENAMED_0x7f0908db
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-small drawn 510x510 px, 3 place(s) to tap, in 49 ms
droid: widget change not applied: android.content.res.Resources$NotFoundException: Drawable @drawable/APKTOOL_RENAMED_0x7f0908db
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-medium drawn 1092x510 px, 3 place(s) to tap, in 28 ms
droid: widget change not applied: android.content.res.Resources$NotFoundException: Drawable @drawable/APKTOOL_RENAMED_0x7f0908db
droid: widget org_chromium_chrome_browser_searchwidget_SearchWidgetProvider-large drawn 1092x1146 px, 3 place(s) to tap, in 43 ms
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
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x3): java.lang.NoSuchFieldException: mClassLoader
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
W/cr_PartnerCustomize: Another initializeAsync is already in progress.
W/cr_ActivityDispatcher: CustomTabsIntent#shouldAlwaysUseBrowserUI() = false
I/cr_AppResProvider: #getApplicationRestrictionsFromUserManager() Bundle[{}]
W/cr_BundleUtils: Mismatched ClassLoaders between Activity and context (fixing): class org.chromium.chrome.browser.firstrun.FirstRunActivity
droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again
I/cr_AppRestriction: Policy received. Runtime: [0], result: [false]
I/cr_PolicyLoadListener: #setSupplierIfDecidable() confirmedNoAppRestriction:true policyServiceInitialized:false
```
