# Android-lite: Jami

android.jar: /tmp/android-34.jar
assets: 18 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: 1 dex files -> 7286 classes
ctorfix: 45 interface-method calls fixed in 30 classes
ctorfix: 1022 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1577 shared return tails copied onto their paths in 669 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 399 with too small a max stack, 432 new arrays given a slot of their own
ctorfix: 1027 constructors put back in 965 classes
app classes: 7448 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 747
compat: 38 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.3% (75505 of 76009 framework uses), 66 missing classes, 115 missing members
type limit: already in MobiVM's compiler
sootcheck: 8092 classes, 46311 methods read, 0 MobiVM can't read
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
- android.media.projection.MediaProjection (6)
- android.telecom.DisconnectCause (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)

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
verify: 0 of 46311 app methods have code the JVM cannot map
lx: translated and assembled on Linux (86M for both iPhone and Simulator)
autostub: 90 classes generated (97 overrides inherited from the runtime), 115 members added, 0 filled in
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
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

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
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 18 views measured
- one-view relayout: 0.04 ms, 12 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/i31: loadNativeLibrary
W/i31: System.loadLibrary
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: android.telecom.PhoneAccountHandle.<init>
droid-missing: android.telecom.PhoneAccount$Builder.<init>
droid-missing: android.telecom.PhoneAccount$Builder.setCapabilities()
droid-missing: android.telecom.PhoneAccount$Builder.setHighlightColor()
droid-missing: android.telecom.PhoneAccount$Builder.addSupportedUriScheme()
droid-missing: android.telecom.PhoneAccount$Builder.build()
droid-missing: android.telecom.TelecomManager.registerPhoneAccount()
D/a: Registered Telecom API with handle android.telecom.PhoneAccountHandle@2dc4b4c0
D/a: bootstrapDaemon
D/a: bootstrapDaemon: START
I/wx0: Starting daemon ...
I/wx0: DaemonService started
D/a: bootstrapDaemon: At least one camera available. Initializing video...
D/yw: Unmuting. ringtone.
I/DRingService: onCreate
I/v5: setAccountsActive() running… true
I/AndroidSharedServicesService: syncAllAccounts: syncing 0 account(s)
W/a: JobScheduler: scheduling job
W/JamiApplicationUnifiedPush: onCreate()

## Not covered yet: Android parts the app called while running (calls)
- android.telecom.TelecomManager.registerPhoneAccount() (2)
- android.telecom.PhoneAccountHandle.<init> (2)
- android.telecom.PhoneAccount$Builder.setHighlightColor() (2)
- android.telecom.PhoneAccount$Builder.setCapabilities() (2)
- android.telecom.PhoneAccount$Builder.build() (2)
- android.telecom.PhoneAccount$Builder.addSupportedUriScheme() (2)
- android.telecom.PhoneAccount$Builder.<init> (2)
- android.app.BroadcastOptions.makeBasic() (1)
