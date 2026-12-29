# Android-lite: wWhatsApp

android.jar: /tmp/android-34.jar
assets: 239 files in the APK, 0 under names that start with a dot
own APK kept for native code: 53M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 16 dex files -> 136642 classes
ctorfix: static initialiser taken out of 1 annotation types (1 reads of their fields redirected)
ctorfix: 22495 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix:   X.NXx implements [X/PaX]
ctorfix: 1 classes given the empty interface they are stored as (R8 dropped it, ART does not check)
ctorfix: 10634 shared return tails copied onto their paths in 10104 methods
ctorfix: 24 methods with mixed-up value kinds repaired, 0 with too small a max stack, 10483 new arrays given a slot of their own
ctorfix: 22495 constructors put back in 22404 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 137438 (dropped 0 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 15; threads given Android's stack size: 2; native methods with no stand-in: 3447
compat: 55 missing methods rewritten, 4 without helper, 10 classes absent from the rt
java resources: 102 files from the APK added to app.jar
coverage: 99.6% (643520 of 646376 framework uses), 297 missing classes, 433 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.RuntimeShader (132)
- android.telecom.Connection (80)
- android.app.ApplicationExitInfo (71)
- android.media.MediaMuxer (65)
- android.net.wifi.p2p.WifiP2pManager (46)
- android.telephony.SubscriptionInfo (40)
- android.telephony.SubscriptionManager (40)
- android.speech.SpeechRecognizer (39)
- android.bluetooth.BluetoothDevice (38)
- android.graphics.BitmapRegionDecoder (32)
- android.graphics.pdf.PdfRenderer$Page (27)
- android.graphics.pdf.PdfRenderer (21)
- android.telecom.DisconnectCause (20)
- android.telephony.PhoneNumberUtils (19)
- android.media.MediaDrm (18)
- dalvik.system.DexFile (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.telecom.CallAudioState (17)
- android.view.textclassifier.TextClassifier (17)
- android.graphics.pdf.PdfDocument (16)
- android.media.ExifInterface (15)
- android.os.SharedMemory (15)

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
verify: 1 of 548564 app methods have code the JVM cannot map (see verify.md)
autostub: 403 classes generated (338 overrides inherited from the runtime), 425 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 139
droid: start com.whatsapp density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
SLF4J(W): No SLF4J providers were found.
I/FirebaseInitProvider: FirebaseApp initialization successful
SLF4J(W): Defaulting to no-operation (NOP) logger implementation
SLF4J(W): See https://www.slf4j.org/codes.html#noProviders for further details.
W/FirebaseMessaging: Failed to resolve IID implementation package, falling back
W/FirebaseMessaging: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ProcessNameUtil: getMyProcessName
I/ProcessNameUtil: isSecondaryProcess/process name: com.whatsapp/processing time: 0 ms
W/SoLoader: Initializing SoLoader: 0
I/SoLoader: Recording new base apk path: /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk
Previously recorded 0 base apk paths.
I/SoLoader: Preparing SO source: DirectorySoSource[root = /vendor/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system_ext/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectorySoSource[root = /system/lib64 flags = 2]
I/SoLoader: Preparing SO source: DirectApkSoSource[root = [/home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle/base.apk!/lib/arm64-v8a]]
I/SoLoader: Preparing SO source: ApplicationSoSource[DirectorySoSource[root = /home/runner/work/apk-to-ipa-lab/apk-to-ipa-lab/out/work/bundle flags = 0]]
W/SoLoader: SoLoader initialized: 8
W/SoLoader: Loading superpack on the main thread
I/lx-jni: native first called: testDecompressorLibraryUsable([B)V
I/lx-jni: native first called: get_architecture()I
I/lx-jni: native first called: decompress_range_from_so(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)[Ljava/lang/String;
E/spk: re-using previous load of so archive library
lx: signal 11 at __fgets_chk in libc.so.6, address 0x50, thread 4529
 x0=ff8d5f13c940 x1=50 x2=ff8d5861a1c0 x3=50
 x4=0 x5=80 x6=0 x7=0
 x8=38 x9=0 x10=ffffffffd0b01d88 x11=101010101010101
 x12=31 x13=1010 x14=ffffffffffffffff x15=0
 x16=ff8d5c532c60 x17=ff8d60647b70 x18=f x19=50
 x20=ff8d5c4fe50d x21=ea0344 x22=ff8cd21583d0 x23=0
 x24=ff8d5c4fd9a4 x25=ff8d586928d0 x26=ff8d58692960 x27=12
 x28=12 x29=ff8d5f13c900 x30=ff8d5c5174c8
lx:   called from libsuperpack.so+0x1d4c4
lx:   from libsuperpack.so+0x1d4c4
lx:   from libsuperpack.so+0x1c7e0
lx:   from libsuperpack.so+0xa9a8 (Java_com_facebook_superpack_AssetDecompressor_testDecompressorLibraryUsable+0x4dc)
lx:   from libsuperpack.so+0x9de4 (JNI_OnLoad_Weak+0xeb4)
lx:   from libsuperpack.so+0x3317c

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
