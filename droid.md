# Android-lite: UEPong

android.jar: /tmp/android-34.jar
assets: 0 files in the APK, 0 under names that start with a dot
own APK kept for native code: 740K
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 3927 classes
ctorfix: 2586 shared return tails copied onto their paths in 1043 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack, 121 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 12 newer members added to java/util/Locale
ads: the app uses Google's ads (MobileAds, AdView, InterstitialAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
app classes: 3922 (dropped 5 that the runtime provides)
ads: 16 classes of Google's Android ads engine left out (never run with the iPhone kit); 390 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 30
compat: 3 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 2 files from the APK added to app.jar
coverage: 99.8% (35932 of 36010 framework uses), 8 missing classes, 40 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaPlayer$TrackInfo (12)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.webkit.WebStorage$QuotaUpdater (4)
- android.renderscript.Allocation (3)
- android.net.http.SslError (2)
- android.app.SharedElementCallback (1)
- android.renderscript.Element (1)
- android.renderscript.RenderScript (1)

## Missing methods and fields in classes the runtime has (uses)
- android.database.CursorWindow.putLong(JII)Z (3)
- android.database.CursorWindow.setNumColumns(I)Z (3)
- android.media.MediaPlayer.getTrackInfo()[Landroid/media/MediaPlayer$TrackInfo; (3)
- android.database.CursorWindow.allocRow()Z (2)
- android.database.CursorWindow.getLong(II)J (2)
- android.database.CursorWindow.putDouble(DII)Z (2)
- android.view.View.getDrawingCache()Landroid/graphics/Bitmap; (2)
- android.app.Activity.setEnterSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Activity.setExitSharedElementCallback(Landroid/app/SharedElementCallback;)V (1)
- android.app.Fragment.dump(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V (1)
- android.app.Fragment.getRetainInstance()Z (1)
- android.app.Fragment.getTargetFragment()Landroid/app/Fragment; (1)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Google Mobile Ads | works on Google's iPhone ads kit: banners, interstitials, rewarded, app open and the consent message; native ads report no ad for now. Google's test ads show now (they earn nothing) | make an iOS app in AdMob and give its app ID and ad unit IDs in the converter's ads setting (TUTORIAL.md) |
| Nearby | not available | Multipeer Connectivity |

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
verify: 0 of 22074 app methods have code the JVM cannot map
autostub: 12 classes generated (7 overrides inherited from the runtime), 44 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL

## Steps
- `wait 8000` -> ok
- `shot 00-early` -> saved 00-early.png
- `wait 15000` -> ok
- `shot 0-start` -> saved 0-start.png
- `wait 15000` -> ok
- `shot 1-later` -> saved 1-later.png
- `tapxy 50% 50%` -> FAIL (nothing handles a tap there)

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.view.Window.takeSurface()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 35 views measured
- one-view relayout: 0.09 ms, 18 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start br.com.nfsindustries.Pong density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/PopupManager: You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments
droid-missing: android.view.Window.takeSurface()
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 2289x1170 attached, 1 callbacks: surface created
droid: SurfaceView 2289x1170 not attached, 1 callbacks: surface not yet
D/LVLDL: Service Bound
droid: SurfaceView 2289x1170 not attached, 1 callbacks: surface not yet
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.takeSurface() (2)
