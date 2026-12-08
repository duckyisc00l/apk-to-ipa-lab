# Android-lite: ExtCheck

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 7247 classes
ctorfix: 3 interface-method calls fixed in 1 classes
ctorfix: static initialiser taken out of 2 annotation types (0 reads of their fields redirected)
ctorfix: 0 constructors put back in 0 classes
app classes: 7247 (dropped 0 that the runtime provides)
compat: 2 missing methods rewritten, 9 without helper, 34 classes absent from the rt
java resources: 56 files from the APK added to app.jar
coverage: 91.4% (17722 of 19379 framework uses), 137 missing classes, 410 missing members
## Missing Android classes (uses)
- android.view.accessibility.AccessibilityNodeInfo (158)
- android.view.accessibility.AccessibilityRecord (46)
- android.util.JsonReader (37)
- android.util.JsonWriter (33)
- android.accounts.Account (30)
- android.content.pm.ShortcutInfo (28)
- android.content.pm.ShortcutManager (26)
- android.app.RemoteInput (25)
- android.transition.Transition (25)
- android.provider.DocumentsContract (24)
- android.app.Notification$BubbleMetadata (21)
- android.text.TextDirectionHeuristics (20)
- android.transition.TransitionSet (20)
- android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction (20)
- android.widget.TabHost (19)
- android.app.Notification$BubbleMetadata$Builder (17)
- android.print.PrintAttributes$Builder (17)
- android.view.accessibility.AccessibilityWindowInfo (16)
- android.content.pm.ShortcutInfo$Builder (15)
- android.location.GnssStatus (15)
- android.app.RemoteInput$Builder (14)
- android.view.ContentInfo$Builder (14)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Install Referrer | answers as an organic App Store install | nothing |
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `aps-environment`: push (APNs); use development for Xcode test builds
- `com.apple.developer.applesignin`: Sign in with Apple
- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>aps-environment</key><string>production</string>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:extcheck.example.org</string></array>
</dict></plist>
```
autostub: 183 classes generated (167 overrides inherited from the runtime), 390 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 8000` -> ok
- `push lab_check=hello;n=1` -> ok
- `wait 15000` -> ok
- `shot 01-checks` -> saved 01-checks.png
- `dump 01-checks` -> saved 01-checks.tree.txt
- `expectnot text:FAIL` -> PASS
- `expect text:PASS Play services available` -> PASS
- `expect text:PASS location permission` -> PASS
- `expect text:PASS location current` -> PASS
- `expect text:PASS location updates` -> PASS
- `expect text:PASS location settings` -> PASS
- `expect text:PASS push register` -> PASS
- `expect text:PASS push message` -> PASS
- `expect text:PASS install referrer` -> PASS
- `expect text:PASS open link` -> PASS
- `expect text:PASS share sheet` -> PASS
- `expect text:PASS sign in` -> PASS
- `expect text:PASS last signed in` -> PASS
- `expect text:PASS silent sign in` -> PASS
- `expect text:PASS billing connect` -> PASS
- `expect text:PASS billing products subs` -> PASS
- `expect text:PASS billing products inapp` -> PASS
- `expect text:PASS billing buy` -> PASS
- `expect text:PASS billing consume` -> PASS
- `expect text:PASS billing owned after consume` -> PASS
- `expect text:PASS GL shaders` -> PASS
- `expect text:PASS GL frame` -> PASS
- `expect text:PASS map ready` -> PASS
- `expect text:PASS map camera` -> PASS
- `expect text:PASS map marker` -> PASS
- `expect text:PASS map shapes` -> PASS
- `expect text:PASS map projection` -> PASS
- `expect text:PASS map animate` -> PASS
- `expect text:PASS review flow` -> PASS
- `wait 6000` -> ok
- `expect text:DONE all checks` -> PASS

## Missing Android features hit

## Notes (system actions)
- GL context ES 2
- GL surface in GLSurfaceView (depth 16, stencil 0)
- location updates started (accuracy 0 m, every 1000 ms)
- push: asked for notifications (allowed), APNs token issued
- Sign in with Apple shown (email true, name true), test user signed in
- GL surface released after 27 frames
- geocode 10 Downing Street, London
- GL context ES 2
- GL surface in GLSurfaceView (depth 16, stencil 0)
- location updates stopped
- GL surface released after 6 frames
- StoreKit observer added
- StoreKit products asked [lab.coins]
- StoreKit products asked [lab.premium.month]
- StoreKit purchase sheet for lab.coins x1 (test bench buys it)
- StoreKit transaction finished 20000001000
- GL context ES 2
autostub: 183 classes generated (167 overrides inherited from the runtime), 390 members added
app: Ext Check 1.0 (1), orientation any
Simulator build: exit 0 in 358 s
iPhone build: exit 0 in 276 s
total 57688
drwxr-xr-x   5 runner  staff       160 Dec  8 23:50 .
drwxr-xr-x  10 runner  staff       320 Dec  8 23:46 ..
drwxrwxrwx  10 runner  staff       320 Dec  8 23:50 ExtCheck.app
drwxrwxrwx   3 runner  staff        96 Dec  8 23:50 ExtCheck.app.dSYM
-rw-rw-rw-   1 runner  staff  28628787 Dec  8 23:50 ExtCheck.ipa
