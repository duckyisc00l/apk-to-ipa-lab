# Android-lite: Jami

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 18 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7270 classes
ctorfix: 45 interface-method calls fixed in 30 classes
ctorfix: 1021 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1567 shared return tails copied onto their paths in 664 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 400 with too small a max stack, 453 new arrays given a slot of their own
ctorfix: 1026 constructors put back in 964 classes
app classes: 7432 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 747
compat: 38 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.3% (75328 of 75866 framework uses), 74 missing classes, 133 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8076 classes, 46243 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (34)
- android.media.EncoderProfiles$VideoProfile (20)
- android.media.MediaDrm (19)
- android.content.Loader (17)
- android.graphics.Gainmap (17)
- android.speech.SpeechRecognizer (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.graphics.pdf.PdfRenderer$Page (11)
- android.telecom.ConnectionRequest (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.EncoderProfiles (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.MediaMuxer (8)
- android.renderscript.Allocation (8)
- android.telecom.PhoneAccount$Builder (8)
- android.app.ApplicationExitInfo (7)
- android.renderscript.Type$Builder (7)
- android.animation.TimeAnimator (6)
- android.hardware.camera2.CameraExtensionCharacteristics (6)
- android.media.projection.MediaProjection (6)
- android.telecom.DisconnectCause (6)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:ring.cx</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 46243 app methods have code the JVM cannot map
lx: translated and assembled on Linux (86M for both iPhone and Simulator)
autostub: 100 classes generated (105 overrides inherited from the runtime), 133 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.telecom.PhoneAccountHandle.<init>
- android.telecom.PhoneAccount$Builder.<init>
- android.telecom.PhoneAccount$Builder.setCapabilities()
- android.telecom.PhoneAccount$Builder.setHighlightColor()
- android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
- android.telecom.PhoneAccount$Builder.build()
- android.telecom.TelecomManager.registerPhoneAccount()
- android.app.BroadcastOptions.makeBasic()

## Exploring (taps on the app's screens)
- tap 'All' -> nothing changed
- tap 'Groups' -> the screen changed
- tap 'Feeds' -> the screen changed
- tap 'Search or add' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.6 ms, 70 views measured
- one-view relayout: 0.48 ms, 64 views measured

## Speed on the bench (taps)
- tap response: median 1.3 ms, worst 13.7 ms over 4 taps
- frame rate after taps: 60.0 fps (0 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/y21: loadNativeLibrary
W/y21: System.loadLibrary
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount$Builder.<init>
droid-missing: android.telecom.PhoneAccount$Builder.setCapabilities()
droid-missing: android.telecom.PhoneAccount$Builder.setHighlightColor()
droid-missing: android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
droid-missing: android.telecom.PhoneAccount$Builder.build()
droid-missing: android.telecom.TelecomManager.registerPhoneAccount()
D/a: Registered Telecom API with handle android.telecom.PhoneAccountHandle@78f0b870
D/a: bootstrapDaemon
D/a: bootstrapDaemon: START
I/mx0: Starting daemon ...
I/DRingService: onCreate
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: DBStore version 1

## Not covered yet: Android parts the app called while running (calls)
- android.telecom.TelecomManager.registerPhoneAccount() (2)
- android.telecom.PhoneAccountHandle.<init> (2)
- android.telecom.PhoneAccount$Builder.setHighlightColor() (2)
- android.telecom.PhoneAccount$Builder.setCapabilities() (2)
- android.telecom.PhoneAccount$Builder.build() (2)
- android.telecom.PhoneAccount$Builder.addSupportedUriScheme() (2)
- android.telecom.PhoneAccount$Builder.<init> (2)
- android.app.BroadcastOptions.makeBasic() (2)
