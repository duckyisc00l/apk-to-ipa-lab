# Android-lite: Vivaldi

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 2 dex files -> 21359 classes
ctorfix: 110 interface-method calls fixed in 73 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 6 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 11689 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 482 with too small a max stack
ctorfix: 11694 constructors put back in 11634 classes
app classes: 21791 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 685
compat: 37 missing methods rewritten, 7 without helper, 21 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 97.7% (141268 of 144618 framework uses), 345 missing classes, 511 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (87)
- android.hardware.camera2.CameraCharacteristics (76)
- android.transition.Transition (73)
- android.widget.NumberPicker (66)
- android.app.ActivityOptions (58)
- android.hardware.camera2.CaptureRequest (51)
- android.hardware.camera2.CaptureRequest$Builder (43)
- android.media.Image (38)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.provider.DocumentsContract (33)
- android.view.inputmethod.InputConnectionWrapper (32)
- android.media.ImageReader (30)
- android.widget.PopupMenu (30)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.media.MediaDrm (25)
- android.transition.TransitionManager (25)
- android.graphics.pdf.PdfRendererPreV$Page (21)
- android.hardware.Camera (21)
- android.media.MediaRouter$RouteInfo (21)
- android.app.ActivityManager$RecentTaskInfo (19)
- android.app.RemoteAction (19)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Google Cast | not available | AirPlay |
| ML Kit | only the parts bundled in the app work | Vision framework |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `aps-environment`: push (APNs); use development for Xcode test builds
- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>aps-environment</key><string>production</string>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 464 classes generated (362 overrides inherited from the runtime), 509 members added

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
- full relayout: 0.0 ms, 4 views measured
- one-view relayout: 0.02 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vivaldi.browser density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=8.3.4192.119 (541920119) minSdkVersion=29 processName=com.vivaldi.browser isIsolatedProcess=false splits=<none>
droid-missing: android.system.Os.chmod()
droid-crash: Application.attachBaseContext: java.lang.StackOverflowError
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)
	at android.content.Context.startActivity(Context.java:125)
	at fyc.startActivity(Unknown Source)
	at fyc.startActivity(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.system.Os.chmod() (2)

## Errors the runtime caught (the app kept going)
- Application.attachBaseContext: java.lang.StackOverflowError (2)
- start org.chromium.chrome.browser.document.ChromeLauncherActivity: java.lang.StackOverflowError (1)
- Application.onCreate: java.lang.StackOverflowError (1)
