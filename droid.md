# Android-lite: AdsCheckMin

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 0 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 4328 classes
ctorfix: 47 interface-method calls fixed in 31 classes
ctorfix: 793 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 585 with too small a max stack, 342 new arrays given a slot of their own
ctorfix: 796 constructors put back in 777 classes
ads: the app uses Google's ads (MobileAds, AdView): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
ads: the Android app's AdMob code is ca-app-pub-3940256099942544~3347511713 (not used on iPhone)
app classes: 4424 (dropped 6 that the runtime provides)
ads: 9 classes of Google's Android ads engine left out (never run with the iPhone kit); 2790 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 0
compat: 24 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 55 files from the APK added to app.jar
coverage: 99.1% (18829 of 19005 framework uses), 36 missing classes, 55 missing members
Looking in android.content.pm.PackageItemInfo which has fields [<android.content.pm.PackageItemInfo: java.lang.String name>, <android.content.pm.PackageItemInfo: java.lang.String packageName>, <android.content.pm.PackageItemInfo: java.lang.String nonLocalizedLabel_>, <android.content.pm.PackageItemInfo: int labelRes>, <android.content.pm.PackageItemInfo: int icon>, <android.content.pm.PackageItemInfo: int logo>, <android.content.pm.PackageItemInfo: int banner>, <android.content.pm.PackageItemInfo: android.os.Bundle metaData>, <android.content.pm.PackageItemInfo: java.lang.CharSequence nonLocalizedLabel>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.media.metrics.PlaybackMetrics$Builder (16)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.adservices.topics.GetTopicsRequest$Builder (4)
- android.media.LoudnessCodecController (4)
- android.media.metrics.NetworkEvent$Builder (4)
- android.media.metrics.PlaybackStateEvent$Builder (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.adservices.measurement.MeasurementManager (3)
- android.adservices.topics.Topic (3)
- android.media.MediaPlayer$TrackInfo (3)
- android.renderscript.Allocation (3)
- dalvik.system.DexClassLoader (3)
- android.content.pm.ApkChecksum (2)
- android.media.AudioDescriptor (2)
- android.media.RouteDiscoveryPreference$Builder (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.webkit.WebStorage$QuotaUpdater (2)
- android.adservices.measurement.DeletionRequest$Builder (1)
- android.adservices.topics.GetTopicsResponse (1)
- android.adservices.topics.TopicsManager (1)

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
verify: 0 of 21207 app methods have code the JVM cannot map
autostub: 68 classes generated (53 overrides inherited from the runtime), 57 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## App errors (first line of each)
- droid-crash: start lab.adscheck.MainActivity: android.view.InflateException: Error inflating class com.google.android.gms.ads.AdView: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start lab.adscheck density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: start lab.adscheck.MainActivity: android.view.InflateException: Error inflating class com.google.android.gms.ads.AdView: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController
	at android.view.LayoutInflater.createView(LayoutInflater.java:276)
	at android.view.LayoutInflater.createViewFromTag(LayoutInflater.java:235)
	at android.view.LayoutInflater.lab$children(LayoutInflater.java:136)
	at android.view.LayoutInflater.lab$inflate(LayoutInflater.java:117)
	at android.view.LayoutInflater.inflate0(LayoutInflater.java:100)
	at android.view.LayoutInflater.inflate(LayoutInflater.java:86)
	at android.view.Window.setContentView(Window.java:256)
	at android.app.Activity.setContentView(Activity.java:198)
	at lab.adscheck.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)
Caused by: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController
	at com.google.android.gms.ads.BaseAdView.<init>(BaseAdView.java:19)
	at com.google.android.gms.ads.BaseAdView.<init>(BaseAdView.java:22)
	at com.google.android.gms.ads.AdView.<init>(AdView.java:9)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)
	at java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:77)
	at java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)
	at java.base/java.lang.reflect.Constructor.newInstanceWithCaller(Constructor.java:500)
	at java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:481)
	at android.view.LayoutInflater.createView(LayoutInflater.java:272)
	... 15 more
Caused by: java.lang.ClassNotFoundException: com.google.android.gms.ads.VideoController
	at java.base/jdk.internal.loader.BuiltinClassLoader.loadClass(BuiltinClassLoader.java:641)
	at java.base/jdk.internal.loader.ClassLoaders$AppClassLoader.loadClass(ClassLoaders.java:188)
	at java.base/java.lang.ClassLoader.loadClass(ClassLoader.java:525)
	... 24 more

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start lab.adscheck.MainActivity: android.view.InflateException: Error inflating class com.google.android.gms.ads.AdView: java.lang.NoClassDefFoundError: com/google/android/gms/ads/VideoController (3)
missing parts: 0 Android parts called but not translated; 3 errors caught; 99.1% of Android uses covered
