# Android-lite: UEIndianRunner

android.jar: /tmp/android-34.jar
assets: 4 files in the APK, 0 under names that start with a dot
own APK kept for native code: 109M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 4 dex files -> 5773 classes
ctorfix:   com.google.android.gms.games.internal.api.zzcr implements [com/google/android/gms/internal/zzcbl]
ctorfix:   com.google.android.gms.games.internal.api.zzo implements [com/google/android/gms/internal/zzcbd]
ctorfix:   com.google.android.gms.internal.zzaus implements [com/google/android/gms/internal/zzaur]
ctorfix:   com.google.android.gms.internal.zzaux implements [com/google/android/gms/auth/api/accounttransfer/zzb, com/google/android/gms/auth/api/accounttransfer/zzr]
ctorfix:   com.google.android.gms.internal.zzbks implements [com/google/android/gms/drive/events/zzk]
ctorfix:   com.google.android.gms.internal.zzbnh implements [com/google/android/gms/drive/zzk]
ctorfix:   com.google.android.gms.internal.zzbpv implements [com/google/android/gms/drive/zzm]
ctorfix:   com.google.android.gms.internal.zzcmj implements [com/google/android/gms/internal/zzcmh]
ctorfix:   com.google.android.gms.internal.zzcty implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzctz implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcua implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcub implements [com/google/android/gms/internal/zzcuc]
ctorfix:   com.google.android.gms.internal.zzcus implements [com/google/android/gms/internal/zzcug]
ctorfix:   com.google.android.gms.internal.zzcux implements [com/google/android/gms/plus/zza]
ctorfix:   com.google.android.gms.internal.zzcuy implements [com/google/android/gms/plus/zzb]
ctorfix:   com.google.android.gms.nearby.messages.internal.zzby implements [com/google/android/gms/nearby/messages/zzd]
ctorfix: 16 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 640 shared return tails copied onto their paths in 427 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 370 with too small a max stack, 201 new arrays given a slot of their own
ctorfix: 0 constructors put back in 0 classes
java library: 12 newer members added to java/util/Locale
ads: the app uses Google's ads (MobileAds, AdView, BaseAdView, InterstitialAd): swapped for Google's iPhone ads kit
ads: no iPhone ad codes were given (the converter's ads setting), so Google's test ads show; they earn nothing. Add the iPhone app's codes from AdMob: app=ca-app-pub-...~... banner=ca-app-pub-.../... (see TUTORIAL.md)
app classes: 5765 (dropped 8 that the runtime provides)
ads: 26 classes of Google's Android ads engine left out (never run with the iPhone kit); 247 kept for the app's own ad code
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 79
compat: 7 missing methods rewritten, 0 without helper, 2 classes absent from the rt
java resources: 35 files from the APK added to app.jar
coverage: 99.0% (35073 of 35425 framework uses), 46 missing classes, 107 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.RemoteControlClient$MetadataEditor (18)
- android.print.PrintAttributes$Builder (17)
- android.media.RemoteControlClient (13)
- android.media.browse.MediaBrowser (13)
- android.media.MediaPlayer$TrackInfo (12)
- android.print.PrintAttributes (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.print.pdf.PrintedPdfDocument (11)
- android.service.media.MediaBrowserService (9)
- android.view.FrameMetrics (9)
- android.app.AppComponentFactory (7)
- android.content.pm.PermissionInfo (6)
- android.media.browse.MediaBrowser$MediaItem (6)
- android.print.PrintDocumentAdapter$LayoutResultCallback (6)
- android.service.media.MediaBrowserService$Result (6)
- android.print.PrintAttributes$MediaSize (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.graphics.pdf.PdfDocument$Page (4)
- android.renderscript.ScriptIntrinsicBlur (4)
- android.webkit.WebStorage$QuotaUpdater (4)
- android.print.PrintDocumentAdapter (3)
- android.print.PrintDocumentAdapter$WriteResultCallback (3)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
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
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 29160 app methods have code the JVM cannot map
autostub: 64 classes generated (37 overrides inherited from the runtime), 111 members added, 0 filled in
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
native frames: 0 in SurfaceView 0x0, 0 colours on screen

## Missing Android features hit
- android.view.Window.takeSurface()
- android.os.PowerManager.addThermalStatusListener()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 21 views measured
- one-view relayout: 0.03 ms, 8 views measured

## Notes (system actions)
- GL context ES 2
- GL surface released after 0 frames

## Log (last 200 lines)
```
droid: start com.Raushan.indian_runner5 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
V/UE4: [NetworkChangedManager] Network Available: 100
V/UE4: [NetworkChangedManager] No network state set yet, setting naive network state checking connection fully.
V/UE4: [NetworkChangedManager] Network connectivity changed. New connectivity state: CONNECTION_AVAILABLE
V/UE4: [NetworkChangedManager] Network Capabilities changed, has Internet: true
V/UE4: [NetworkChangedManager] Verifying internet connection with host: https://example.com/
V/UE4: [GameApp] App in foreground
D/UE4: [GameActivity] Target SDK is 29.  This may cause issues if permissions are denied by the user.
headless: GL context ES 2
headless: GL surface released after 0 frames
droid-missing: android.view.Window.takeSurface()
droid-missing: android.os.PowerManager.addThermalStatusListener()
W/PopupManager: You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments
droid: SurfaceView 0x0 attached, 1 callbacks: surface not yet
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
droid: SurfaceView 1170x2289 attached, 1 callbacks: surface created
```

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.takeSurface() (2)
- android.os.PowerManager.addThermalStatusListener() (2)
