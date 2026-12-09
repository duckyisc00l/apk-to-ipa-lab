# Android-lite: WhatsApp

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 15 dex files -> 129236 classes
ctorfix: static initialiser taken out of 1 annotation types (1 reads of their fields redirected)
ctorfix: 21859 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 17 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 21862 constructors put back in 21772 classes
app classes: 130030 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 14; native methods with no stand-in: 3356
compat: 44 missing methods rewritten, 10 without helper, 38 classes absent from the rt
java resources: 100 files from the APK added to app.jar
coverage: 98.8% (609670 of 617192 framework uses), 455 missing classes, 790 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.Camera$Parameters (211)
- android.media.MediaExtractor (208)
- android.hardware.Camera (180)
- android.graphics.SurfaceTexture (175)
- android.transition.Transition (162)
- android.hardware.camera2.CameraCharacteristics (150)
- android.hardware.Camera$Size (124)
- android.view.TextureView (107)
- android.hardware.camera2.CaptureRequest (100)
- android.media.Image (98)
- android.graphics.RuntimeShader (92)
- android.hardware.camera2.CaptureRequest$Builder (85)
- android.media.CamcorderProfile (82)
- android.media.MediaRecorder (82)
- android.telecom.Connection (80)
- android.system.Os (79)
- android.media.ImageReader (77)
- android.transition.TransitionSet (71)
- android.app.ApplicationExitInfo (70)
- android.util.AtomicFile (70)
- android.system.OsConstants (69)
- android.media.MediaMuxer (65)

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
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| Wear OS | not available | - |
| Nearby | not available | Multipeer Connectivity |
| ML Kit | only the parts bundled in the app work | Vision framework |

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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:whatsapp.com</string><string>applinks:www.whatsapp.com</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 627 classes generated (547 overrides inherited from the runtime), 754 members added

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
- android.app.Activity.setRecentsScreenshotEnabled()
- android.widget.TextView.getMaxWidth()
- android.view.View.invalidateOutline()
- android.graphics.Paint.isFakeBoldText()
- android.widget.TextView.getMinWidth()
- android.content.Intent.setExtrasClassLoader()
- android.content.Intent.setSelector()
- android.app.ActivityOptions.makeBasic()
- android.app.job.JobServiceEngine.<init>

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 19 views measured
- one-view relayout: 0.07 ms, 9 views measured

## Notes (system actions)
- push: asked for notifications (allowed), APNs token issued

## Log (last 200 lines)
```
droid: start com.whatsapp density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
droid: provider com.whatsapp.accesslibraryprovider.provider.FamilyAppsUserValuesProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.accesslibraryprovider.credentials.FamilyAppsCredentialsProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.accountlinking.ipc.handler.quicksends.QuickSendsContactsProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.orbitmessages.OrbitMessagesProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.orbitsso.OrbitSsoProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
droid: provider com.whatsapp.pixel.besties.provider.PixelBestiesApiContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid: provider com.whatsapp.stickers.command.StickerCommandProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.stickers.ui.storage.WhitelistPackQueryContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.stickers.submission.StickerPackSubmissionProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.facebook.secure.fileprovider.SecureFileProvider not created: java.lang.IncompatibleClassChangeError: class X.04w overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.registration.directmigration.MigrationContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid: provider com.whatsapp.registration.directmigration.DirectMigrationContentProvider not created: java.lang.IncompatibleClassChangeError: class X.049 overrides final method android.content.ContentProvider.isTemporary()Z
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ProcessNameUtil: getMyProcessName
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 0 ms
W/SoLoader: Initializing SoLoader: 0
E/SysUtil: Cannot get primaryCpuAbi
java.lang.NoSuchFieldException: primaryCpuAbi
	at java.base/java.lang.Class.getDeclaredField(Class.java:2612)
	at X.0CO.A01(Unknown Source)
	at X.0C4.A01(Unknown Source)
	at X.0C0.A00(Unknown Source)
	at com.whatsapp.app.shell.AbstractAppShellDelegate.onCreate(Unknown Source)
	at X.005.onCreateWithUltralightReady(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- android.widget.TextView.getMinWidth() (1)
- android.widget.TextView.getMaxWidth() (1)
- android.view.View.invalidateOutline() (1)
- android.graphics.Paint.isFakeBoldText() (1)
- android.content.Intent.setSelector() (1)
- android.content.Intent.setExtrasClassLoader() (1)
- android.app.job.JobServiceEngine.<init> (1)
- android.app.ActivityOptions.makeBasic() (1)
- android.app.Activity.setRecentsScreenshotEnabled() (1)

## Errors the runtime caught (the app kept going)
- Handler: java.lang.NullPointerException: Cannot invoke "android.app.ActivityOptions.setShareIdentityEnabled(boolean)" because "<local2>" is null (1)
- Application.onCreate: java.lang.UnsatisfiedLinkError: 'boolean com.whatsapp.infra.crash.breakpad.BreakpadManager.setUpBreakpad(java.lang.String, java.lang.String, java.lang.String, java.lang.String, i (1)
