# Android-lite: FirefoxFocus

android.jar: /tmp/android-34.jar
assets: 555 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 19962 classes
ctorfix: 2034 interface-method calls fixed in 715 classes
ctorfix: 593 super calls on indirect superinterfaces routed through a direct one in 297 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 3053 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1271 shared return tails copied onto their paths in 1019 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 537 with too small a max stack, 679 new arrays given a slot of their own
ctorfix: 3059 constructors put back in 3015 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 20309 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; threads given Android's stack size: 1; native methods with no stand-in: 1168
compat: 42 missing methods rewritten, 0 without helper, 9 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 99.3% (83338 of 83937 framework uses), 94 missing classes, 160 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 20953 classes, 91413 methods read, 3 MobiVM can't read (first: io.sentry.android.core.e1 void c(io.sentry.x,bp3): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (42)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.view.FrameMetrics (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.widget.Magnifier (13)
- android.view.textclassifier.TextClassification (12)
- android.media.MediaDrm$KeyRequest (9)
- android.app.ApplicationExitInfo (8)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.view.SurfaceControl$Transaction (8)
- android.media.ApplicationMediaCapabilities$Builder (7)
- android.os.SharedMemory (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.media.metrics.PlaybackErrorEvent$Builder (6)
- android.media.metrics.PlaybackSession (6)
- android.os.MemoryFile (6)
- android.accessibilityservice.AccessibilityServiceInfo (5)
- android.credentials.GetCredentialRequest$Builder (5)
- android.text.Annotation (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.applesignin`: Sign in with Apple

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.applesignin</key><array><string>Default</string></array>
</dict></plist>
```
verify: stack sizes recomputed in 5 classes
stack sizes recomputed in 5 classes; verify: 0 of 91413 app methods have code the JVM cannot map
lx: translated and assembled on Linux (445M for both iPhone and Simulator)
autostub: 136 classes generated (111 overrides inherited from the runtime), 164 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
