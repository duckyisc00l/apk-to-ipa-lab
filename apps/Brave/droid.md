# Android-lite: Brave

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 6 dex files -> 27556 classes
ctorfix: 131 interface-method calls fixed in 84 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 6 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 15179 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 734 with too small a max stack
ctorfix: 15185 constructors put back in 15109 classes
app classes: 28103 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 705
compat: 43 missing methods rewritten, 7 without helper, 18 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 97.7% (168172 of 172212 framework uses), 393 missing classes, 597 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (79)
- android.app.ActivityOptions (76)
- android.hardware.camera2.CameraCharacteristics (76)
- android.widget.NumberPicker (66)
- android.transition.Transition (56)
- android.hardware.camera2.CaptureRequest (51)
- android.hardware.Camera (50)
- android.media.MediaDrm (45)
- android.hardware.camera2.CaptureRequest$Builder (43)
- android.media.Image (39)
- android.view.SurfaceControl$Transaction (37)
- android.app.assist.AssistStructure$ViewNode (36)
- android.widget.TableRow$LayoutParams (36)
- android.nfc.NdefRecord (34)
- android.provider.DocumentsContract (34)
- android.view.inputmethod.InputConnectionWrapper (33)
- android.media.ImageReader (30)
- android.transition.TransitionManager (30)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.view.accessibility.CaptioningManager$CaptionStyle (26)
- android.widget.PopupMenu (26)
- android.hardware.Camera$Parameters (24)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Play Integrity | not available: the call fails (no faking Google's verdict) | App Attest on iPhone, checked by your server |
| SafetyNet | not available: the call fails | App Attest / DeviceCheck on iPhone |
| Google Cast | not available | AirPlay |
| ML Kit | only the parts bundled in the app work | Vision framework |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |
| In-app updates | not available: updates come from the App Store | - |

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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:brave.com</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 519 classes generated (424 overrides inherited from the runtime), 593 members added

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
- android.system.Os.chmod()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 1 views measured
- one-view relayout: 0.01 ms, 1 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.brave.browser_beta density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=1.102.65 (430206504) minSdkVersion=29 processName=com.brave.browser_beta isIsolatedProcess=false splits=<none>
droid-missing: android.system.Os.chmod()
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at dwa.c(Unknown Source)
	at dwa.d(Unknown Source)
	at lsa.a(Unknown Source)
	at pli.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.StackOverflowError
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.getResources(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.chmod() (2)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.StackOverflowError (2)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
- start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.StackOverflowError (1)
