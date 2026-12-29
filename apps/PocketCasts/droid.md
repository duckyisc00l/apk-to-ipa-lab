# Android-lite: PocketCasts

android.jar: /tmp/android-34.jar
assets: 164 files in the APK, 0 under names that start with a dot
own APK kept for native code: 24M
dex2jar: 3 dex files -> 19793 classes
ctorfix: 639 interface-method calls fixed in 283 classes
ctorfix: 40 super calls on indirect superinterfaces routed through a direct one in 23 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 2992 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 8760 shared return tails copied onto their paths in 2227 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 757 with too small a max stack, 839 new arrays given a slot of their own
ctorfix: 3000 constructors put back in 2916 classes
app classes: 20079 (dropped 10 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; threads given Android's stack size: 1; native methods with no stand-in: 71
compat: 50 missing methods rewritten, 3 without helper, 3 classes absent from the rt
java resources: 721 files from the APK added to app.jar
coverage: 99.4% (91702 of 92287 framework uses), 93 missing classes, 133 missing members
type limit: already in MobiVM's compiler
sootcheck: 20723 classes, 106208 methods read, 1 MobiVM can't read (first: io.sentry.android.core.i0 void c(io.sentry.e4,io.sentry.i0): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (21)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.FrameMetrics (16)
- android.view.textclassifier.TextClassification (16)
- android.app.ApplicationExitInfo (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.service.media.MediaBrowserService (12)
- android.service.media.MediaBrowserService$Result (12)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.widget.Magnifier (10)
- android.app.BroadcastOptions (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.app.RemoteAction (7)
- android.media.browse.MediaBrowser (7)
- android.widget.Magnifier$Builder (7)
- android.media.RouteListingPreference$Item$Builder (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.renderscript.Allocation (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Wear OS | not available | - |
| Google Cast | not available | AirPlay |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple
- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:pca.st</string><string>applinks:pcast.pocketcasts.net</string><string>applinks:pocketcasts.com</string><string>applinks:pocketcasts.net</string><string>applinks:play.pocketcasts.com</string><string>applinks:play.pocketcasts.net</string><string>applinks:pocket-casts-main-development.mystagingwebsite.com</string><string>applinks:*</string><string>applinks:itunes.apple.com</string><string>applinks:podcasts.apple.com</string><string>applinks:lists.pocketcasts.com</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 106208 app methods have code the JVM cannot map
lx: translated and assembled on Linux (4.6M for both iPhone and Simulator)
autostub: 132 classes generated (124 overrides inherited from the runtime), 137 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.content.Context.bindService()
- bindService com.google.android.engage.BIND_APP_ENGAGE_SERVICE com.android.vending
- android.media.browse.MediaBrowser$ConnectionCallback.<init>
- android.media.browse.MediaBrowser.<init>
- android.media.browse.MediaBrowser.connect()
- android.os.PowerManager.isLowPowerStandbyEnabled()
- android.os.PowerManager.isDeviceLightIdleMode()
- android.widget.RemoteViews.setViewOutlinePreferredRadius()

## App errors (first line of each)
- droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity: android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invoke "Object.g
- droid-crash: start au.com.shiftyjelly.pocketcasts.ui.MainActivity (again, x2): android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: Error inflating class fragment: java.lang.NullPointerException: Cannot invo

## Exploring (taps on the app's screens)
- tap 'android.view.InflateException:' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 6 ms, 0 over 16 ms
- full relayout: 0.1 ms, 9 views measured
- one-view relayout: 0.05 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 9.6 ms, worst 9.6 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)
- StoreKit observer added

## Log (last 200 lines)
```
W/GoogleApiManager: The service for u2h is not available: pj2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/GooglePlayServicesUtil: au.com.shiftyjelly.pocketcasts requires the Google Play Store, but it is missing.
W/GoogleApiManager: The service for u2h is not available: pj2{statusCode=SERVICE_INVALID, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/FA: App measurement initialized, version: 192000
I/FA: To enable debug logging run: adb shell setprop log.tag.FA VERBOSE
I/FA: To enable faster debug mode event logging run:
  adb shell setprop debug.firebase.analytics.app au.com.shiftyjelly.pocketcasts
droid-missing: android.content.Context.bindService()
W/GmsClient: unable to connect to service: com.google.android.gms.phenotype.service.START on com.google.android.gms
W/GoogleApiManager: Not showing notification since connectionResult is not user-facing: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}
W/FlagStore: Unable to update local snapshot for com.google.android.gms.measurement#au.com.shiftyjelly.pocketcasts, may result in stale flags.
java.util.concurrent.ExecutionException: x4h: 17: 17: API: Phenotype.API is not available on this device. Connection failed with: pj2{statusCode=API_UNAVAILABLE, resolution=null, message=null, clientMethodKey=null, errorResolutionInfo=null}

## Not covered yet: Android parts the app called while running (calls)
- android.content.Context.bindService() (2)
- bindService com.google.android.engage.BIND_APP_ENGAGE_SERVICE com.android.vending (1)
- android.widget.RemoteViews.setViewOutlinePreferredRadius() (1)
- android.os.PowerManager.isLowPowerStandbyEnabled() (1)
- android.os.PowerManager.isDeviceLightIdleMode() (1)
- android.media.browse.MediaBrowser.connect() (1)
- android.media.browse.MediaBrowser.<init> (1)
- android.media.browse.MediaBrowser$ConnectionCallback.<init> (1)
- Cannot run program "/system/xbin/which": an iPhone app can't start other programs (1)

## Errors the runtime caught (the app kept going)
- start au.com.shiftyjelly.pocketcasts.ui.MainActivity: android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.InflateException: (2)
- start au.com.shiftyjelly.pocketcasts.ui.MainActivity (again, x2): android.view.InflateException: Error inflating class au.com.shiftyjelly.pocketcasts.player.view.PlayerBottomSheet: android.view.Inflat (2)
