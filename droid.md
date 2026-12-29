# Android-lite: wTorBrowser

android.jar: /tmp/android-34.jar
assets: 64 files in the APK, 0 under names that start with a dot
own APK kept for native code: 26M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 3 dex files -> 34144 classes
ctorfix: 1569 interface-method calls fixed in 550 classes
ctorfix: 318 super calls on indirect superinterfaces routed through a direct one in 118 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6250 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 2 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2602 shared return tails copied onto their paths in 1509 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 735 with too small a max stack, 631 new arrays given a slot of their own
ctorfix: 6255 constructors put back in 6208 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 34624 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; threads given Android's stack size: 1; native methods with no stand-in: 724
compat: 46 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 182 files from the APK added to app.jar
coverage: 99.4% (87295 of 87811 framework uses), 93 missing classes, 133 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (24)
- android.app.assist.AssistStructure$ViewNode (18)
- android.view.textclassifier.TextClassification (13)
- android.widget.Magnifier (13)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.app.ApplicationExitInfo (8)
- android.app.slice.SliceItem (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.app.RemoteAction (7)
- android.app.slice.Slice$Builder (7)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.os.MemoryFile (7)
- android.widget.Magnifier$Builder (7)
- android.view.ActionMode$Callback2 (6)
- android.view.SurfaceControl$Transaction (6)
- android.accessibilityservice.AccessibilityServiceInfo (5)
- android.credentials.GetCredentialRequest$Builder (5)
- android.credentials.CreateCredentialRequest$Builder (4)
- android.icu.text.ListFormatter (4)
- android.media.MediaDrm$KeyRequest (4)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |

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
verify: stack sizes recomputed in 6 classes
stack sizes recomputed in 6 classes; verify: 0 of 127855 app methods have code the JVM cannot map
autostub: 135 classes generated (128 overrides inherited from the runtime), 135 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.awt.HeadlessException)

## Linux test run (headless Android-lite)
exit 139
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 17 of the app's libraries in memory
bench: 22 Android functions they import aren't there: __libc_init AMediaCodec_queueSecureInputBuffer __get_h_errno AHardwareBuffer_sendHandleToUnixSocket AHardwareBuffer_recvHandleFromUnixSocket AMediaDrm_closeSession AMediaDrm_release AMediaCrypto_isCryptoSchemeSupported AMediaDrm_createByUUID AMediaDrm_setPropertyString AMediaDrm_setOnEventListener AMediaDrm_openSession AMediaCrypto_new AMediaDrm_getProvisionRequest AMediaDrm_getKeyRequest AMediaDrm_provideKeyResponse AMediaDrm_setPropertyByteArray AMediaCodecCryptoInfo_new AMediaCodecCryptoInfo_setPattern AMediaCrypto_delete AMediaCodecCryptoInfo_delete AMediaDrm_provideProvisionResponse
bench: 17 native libraries; 78 native methods bound by name, 6 without a Java side here
lx: signal 11 at libmozglue.so+0x105200, address 0xffc6684e1000, thread 3887
 x0=b x1=ffc666e7cf98 x2=0 x3=0
 x4=0 x5=0 x6=0 x7=0
 x8=7b x9=3b9aca00 x10=28434230 x11=0
 x12=0 x13=0 x14=0 x15=0
 x16=ffc5db3d0e18 x17=ffc668377b00 x18=f x19=ffc6684e1000
 x20=ffc6684e1000 x21=ffc5db3d8ec8 x22=ffc5db3d8e88 x23=5
 x24=ffc666e7e8e0 x25=ffc634bcc758 x26=ffc62470af70 x27=ffc66002bfa0
 x28=ffc66002bcf0 x29=ffc666e7d010 x30=ffc5db3851f0
lx:   called from libmozglue.so+0x1051ec
lx:   from libmozglue.so+0x104d64

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
