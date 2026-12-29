# Android-lite: wSignal

android.jar: /tmp/android-34.jar
assets: 37 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 43896 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 4870 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 14836 shared return tails copied onto their paths in 3527 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 0 with too small a max stack, 1706 new arrays given a slot of their own
ctorfix: 4881 constructors put back in 4761 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 44229 (dropped 14 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; threads given Android's stack size: 1; native methods with no stand-in: 1795
compat: 22 missing methods rewritten, 4 without helper, 6 classes absent from the rt
java resources: 771 files from the APK added to app.jar
coverage: 99.1% (128204 of 129338 framework uses), 167 missing classes, 214 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (30)
- android.telecom.Connection (30)
- android.graphics.BitmapRegionDecoder (25)
- android.media.AudioRecordingConfiguration (25)
- android.text.Annotation (23)
- android.telecom.DisconnectCause (21)
- android.net.wifi.p2p.WifiP2pManager (19)
- android.opengl.GLException (19)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaMuxer (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.app.ApplicationExitInfo (13)
- android.drm.DrmManagerClient (13)
- android.os.SharedMemory (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.media.browse.MediaBrowser (12)
- android.view.SurfaceControl$Transaction (12)
- android.view.inputmethod.DeleteRangeGesture (12)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| One Tap / Identity sign-in | not mapped: fails cleanly | use the Google Sign-In client, which becomes Sign in with Apple |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Play Billing | works on StoreKit: same product ids, App Store prices and payment sheet | the products in App Store Connect with the same ids; your server checks purchases with Apple (no Google signature) |
| Google Maps | works on Apple Maps (MapKit): camera, markers, lines, polygons, circles, taps, drags and my location; Street View, tile and ground overlays, JSON map styles and custom info windows aren't drawn | nothing: no Google Maps API key or Maps billing (MapKit is free with the app) |
| Google Pay | not available | Apple Pay |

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
  <key>com.apple.developer.associated-domains</key><array><string>applinks:signal.art</string><string>applinks:signal.group</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 264673 app methods have code the JVM cannot map
autostub: 228 classes generated (213 overrides inherited from the runtime), 217 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 134
OpenJDK 64-Bit Server VM warning: Archived non-system classes are disabled because the java.system.class.loader property is specified (value = "lab.droid.headless.BenchLoader"). To use archived non-system classes, this property must not be set
bench: 12 of the app's libraries in memory
bench: 12 native libraries; 1131 native methods bound by name, 27 without a Java side here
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
lx:   from libconscrypt_jni.so+0x100a08 (JNI_OnLoad+0xdc8)
lx:   from libconscrypt_jni.so+0xffcb0 (JNI_OnLoad+0x70)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
