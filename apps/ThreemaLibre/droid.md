# Android-lite: ThreemaLibre

android.jar: /tmp/android-34.jar
assets: 324 files in the APK, 0 under names that start with a dot
own APK kept for native code: 18M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 5 dex files -> 34125 classes
ctorfix: 529 interface-method calls fixed in 319 classes
ctorfix: 14 super calls on indirect superinterfaces routed through a direct one in 12 classes
ctorfix: 29 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 3085 shared return tails copied onto their paths in 2117 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 1538 with too small a max stack, 1000 new arrays given a slot of their own
ctorfix: 41 constructors put back in 41 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 34119 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 10; native methods with no stand-in: 926
compat: 56 missing methods rewritten, 0 without helper, 8 classes absent from the rt
java resources: 714 files from the APK added to app.jar
coverage: 99.3% (124241 of 125086 framework uses), 131 missing classes, 198 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 34763 classes, 193483 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.graphics.BitmapRegionDecoder (29)
- android.media.MediaMuxer (20)
- android.opengl.GLException (19)
- android.content.SyncStats (18)
- android.media.AudioRecordingConfiguration (18)
- android.graphics.Gainmap (17)
- android.media.EncoderProfiles$VideoProfile (17)
- android.media.MediaDrm (17)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.textclassifier.TextClassification (15)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.os.SharedMemory (13)
- android.app.ApplicationExitInfo (12)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (12)
- android.renderscript.Allocation (12)
- android.content.SyncResult (11)
- android.bluetooth.BluetoothDevice (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.app.RemoteAction (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:go.threema.ch</string><string>applinks:threema.id</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 193435 app methods have code the JVM cannot map
lx: translated and assembled on Linux (61M for both iPhone and Simulator)
autostub: 182 classes generated (166 overrides inherited from the runtime), 203 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.awt.HeadlessException)
