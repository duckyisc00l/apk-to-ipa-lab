# Android-lite: Brave

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 341 files in the APK, 0 under names that start with a dot
own APK kept for native code: 102M
dex2jar: 6 dex files -> 27608 classes
ctorfix: 199 interface-method calls fixed in 118 classes
ctorfix: 9 super calls on indirect superinterfaces routed through a direct one in 7 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 15147 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 801 with too small a max stack
ctorfix: 15153 constructors put back in 15077 classes
app classes: 28147 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 705
compat: 52 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 98.6% (172321 of 174694 framework uses), 294 missing classes, 395 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (83)
- android.transition.Transition (54)
- android.media.MediaDrm (45)
- android.view.SurfaceControl$Transaction (37)
- android.app.assist.AssistStructure$ViewNode (36)
- android.nfc.NdefRecord (34)
- android.transition.TransitionManager (29)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.transition.ChangeBounds (22)
- android.graphics.pdf.PdfRendererPreV$Page (21)
- android.app.RemoteAction (20)
- android.graphics.HardwareRenderer (20)
- android.animation.TimeAnimator (19)
- android.app.ActivityManager$RecentTaskInfo (19)
- android.bluetooth.BluetoothDevice (17)
- android.hardware.HardwareBuffer (17)
- android.hardware.biometrics.BiometricPrompt$Builder (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.net.MailTo (17)
- android.view.ViewStructure$HtmlInfo$Builder (17)
- android.media.MediaRoute2Info (16)
- android.bluetooth.BluetoothGatt (15)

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
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 103501 app methods have code the JVM cannot map
autostub: 371 classes generated (267 overrides inherited from the runtime), 394 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.brave.browser_nightly density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=1.103.40 (430304004) minSdkVersion=29 processName=com.brave.browser_nightly isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at oza.c(Unknown Source)
	at oza.d(Unknown Source)
	at uva.a(Unknown Source)
	at hli.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:71)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/cr_BinderCallsListener: Failed to create the listener proxy. Has the framework changed?
W/cr_BinderCallsListener: Failed to install the Binder listener
I/cr_DisplayManager: Is Display Topology available: false
droid-crash: start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)'
	at J.N.J(Native Method)
	at ow3.g(Unknown Source)
	at jl7.a(Unknown Source)
	at jl7.j(Unknown Source)
	at xs3.r3(Unknown Source)
	at org.chromium.chrome.browser.ChromeTabbedActivity.r3(Unknown Source)
	at ao0.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.chromium.chrome.browser.ChromeTabbedActivity: java.lang.UnsatisfiedLinkError: 'long J.N.J(int)' (3)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chromium_android_linker in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
