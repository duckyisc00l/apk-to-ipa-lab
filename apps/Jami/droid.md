# Android-lite: Jami

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 18 files in the APK, 0 under names that start with a dot
own APK kept for native code: 8.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7270 classes
ctorfix: 45 interface-method calls fixed in 30 classes
ctorfix: 1021 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 400 with too small a max stack
ctorfix: 1026 constructors put back in 964 classes
app classes: 7433 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 747
compat: 38 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 128 files from the APK added to app.jar
coverage: 99.1% (75153 of 75866 framework uses), 91 missing classes, 136 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (58)
- android.telecom.Connection (34)
- android.transition.TransitionSet (29)
- android.media.EncoderProfiles$VideoProfile (20)
- android.media.MediaDrm (19)
- android.content.Loader (17)
- android.graphics.Gainmap (17)
- android.speech.SpeechRecognizer (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.graphics.pdf.PdfRenderer$Page (11)
- android.transition.TransitionValues (11)
- android.transition.Visibility (11)
- android.telecom.ConnectionRequest (10)
- android.transition.TransitionInflater (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.EncoderProfiles (9)
- android.transition.TransitionManager (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.MediaMuxer (8)
- android.renderscript.Allocation (8)
- android.telecom.PhoneAccount$Builder (8)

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
verify: 0 of 46244 app methods have code the JVM cannot map
autostub: 122 classes generated (128 overrides inherited from the runtime), 136 members added, 0 filled in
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
- system service android.telecom.TelecomManager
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
- full relayout: 0.7 ms, 70 views measured
- one-view relayout: 0.65 ms, 64 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start cx.ring density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/y21: loadNativeLibrary
W/y21: System.loadLibrary
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-missing: system service android.telecom.TelecomManager
D/a: bootstrapDaemon
D/a: bootstrapDaemon: START
I/mx0: Starting daemon ...
I/DRingService: onCreate
W/JamiApplicationUnifiedPush: onCreate()
D/UnifiedPush: DBStore version 1
D/rb: Copied file: ringtones/1 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/1 AfroNigeria.opus
D/rb: Copied file: ringtones/10 UrbanTrap.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/10 UrbanTrap.opus
D/rb: Copied file: ringtones/2 AfroNigeria.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/2 AfroNigeria.opus
D/rb: Copied file: ringtones/3 AcousticGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/3 AcousticGuitar.opus
D/rb: Copied file: ringtones/4 ElectricGuitar.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/4 ElectricGuitar.opus
D/rb: Copied file: ringtones/5 AcousticIndia.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/5 AcousticIndia.opus
D/rb: Copied file: ringtones/6 RingSoft.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/6 RingSoft.opus
D/rb: Copied file: ringtones/7 RingTribal.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/7 RingTribal.opus
D/rb: Copied file: ringtones/8 RingFirefly.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/8 RingFirefly.opus
D/rb: Copied file: ringtones/9 ElectroCloud.opus to /tmp/wide/Jami/out/headless/data/files/ringtones/9 ElectroCloud.opus
D/UnifiedPush: Creating unifiedpush-connector
D/op3: Package=cx.ring
D/UnifiedPush: Generating WebPushKeys
droid-missing: android.app.BroadcastOptions.makeBasic()
E/JamiApplicationUnifiedPush: Can't start service
java.lang.NullPointerException: Cannot invoke "android.app.BroadcastOptions.setShareIdentityEnabled(boolean)" because "<parameter1>" is null
	at gc.e(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- system service android.telecom.TelecomManager (2)
- android.app.BroadcastOptions.makeBasic() (2)
