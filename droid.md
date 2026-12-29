# Android-lite: wSession

android.jar: /tmp/android-34.jar
assets: 304 files in the APK, 0 under names that start with a dot
own APK kept for native code: 29M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 18180 classes
ctorfix: 279 interface-method calls fixed in 175 classes
ctorfix: 3907 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5206 shared return tails copied onto their paths in 1637 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 1182 with too small a max stack, 760 new arrays given a slot of their own
ctorfix: 3916 constructors put back in 3849 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 18426 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 900
compat: 47 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 201 files from the APK added to app.jar
coverage: 99.2% (75669 of 76312 framework uses), 112 missing classes, 120 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (31)
- android.media.MediaDrm (30)
- android.opengl.GLException (19)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.graphics.Gainmap (16)
- android.media.AudioRecordingConfiguration (16)
- android.icu.util.MeasureUnit (14)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.view.textclassifier.TextClassification (13)
- android.graphics.Movie (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.icu.util.Measure (10)
- android.widget.Magnifier (10)
- android.os.SharedMemory (9)
- android.app.RemoteAction (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.graphics.drawable.AnimatedImageDrawable (6)
- android.media.browse.MediaBrowser (6)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |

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
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 91704 app methods have code the JVM cannot map
autostub: 162 classes generated (143 overrides inherited from the runtime), 126 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 134
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 8 of the app's libraries in memory
bench: 8 native libraries; 493 native methods bound by name, 5 without a Java side here
lx-jni: field mNativePath J: not found
lx: JNI_OnLoad libandroidx.graphics.path.so -> 0xffffffff
lx: JNI_OnLoad libandroidx.graphics.path.so left an exception (cleared; that library's Java side may fail when used):
Exception in thread "main" java.lang.NoSuchFieldError: android.graphics.Path.mNativePath J
	at lab.natives.Lx.start0(Native Method)
	at lab.natives.Lx.start(Lx.java:39)
	at lab.droid.headless.NativeBench.start(NativeBench.java:61)
	at lab.droid.headless.Main.main(Main.java:61)
lx-jni: field descriptor I: not found
E/NativeCrypto: could not find field descriptor
lx: abort() was called
lx:   from libconscrypt_jni.so+0x101988 (JNI_OnLoad+0xdc8)
lx:   from libconscrypt_jni.so+0x100c30 (JNI_OnLoad+0x70)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
