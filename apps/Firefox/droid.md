# Android-lite: Firefox

android.jar: /tmp/android-34.jar
assets: 570 files in the APK, 0 under names that start with a dot
own APK kept for native code: 39M
dex2jar: 3 dex files -> 41577 classes
ctorfix: 3410 interface-method calls fixed in 1179 classes
ctorfix: 1052 super calls on indirect superinterfaces routed through a direct one in 525 classes
ctorfix: static initialiser taken out of 1 annotation types (0 reads of their fields redirected)
ctorfix: 6393 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2475 shared return tails copied onto their paths in 1965 methods
ctorfix: 1 methods with mixed-up value kinds repaired, 822 with too small a max stack, 930 new arrays given a slot of their own
ctorfix: 6399 constructors put back in 6343 classes
app classes: 42114 (dropped 9 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 13; threads given Android's stack size: 2; native methods with no stand-in: 1721
compat: 53 missing methods rewritten, 1 without helper, 10 classes absent from the rt
java resources: 188 files from the APK added to app.jar
coverage: 99.2% (99515 of 100320 framework uses), 129 missing classes, 179 missing members
type limit: already in MobiVM's compiler
sootcheck: 42758 classes, 172794 methods read, 3 MobiVM can't read (first: io.sentry.android.core.l1 void c(io.sentry.x,jx8): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.PackageInfo doesn't have field requestedPermissionsFlags : int[]; failed to resolve in superclasses and interfacesLooking in android.content.pm.PackageInfo which has fields [<android.content.pm.PackageInfo: android.os.Parcelable$Creator CREATOR>, <android.content.pm.PackageInfo: java.lang.String packageName>, <android.content.pm.PackageInfo: java.lang.String versionName>, <android.content.pm.PackageInfo: java.lang.String sharedUserId>, <android.content.pm.PackageInfo: int versionCode>, <android.content.pm.PackageInfo: int baseRevisionCode>, <android.content.pm.PackageInfo: long firstInstallTime>, <android.content.pm.PackageInfo: long lastUpdateTime>, <android.content.pm.PackageInfo: android.content.pm.ApplicationInfo applicationInfo>, <android.content.pm.PackageInfo: android.content.pm.ActivityInfo[] activities>, <android.content.pm.PackageInfo: java.lang.String[] requestedPermissions>, <android.content.pm.PackageInfo: android.content.pm.Signature[] signatures>, <android.content.pm.PackageInfo: android.content.pm.SigningInfo signingInfo>]
Looking in java.lang.Object which has fields []
)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.MediaDrm (45)
- android.app.assist.AssistStructure$ViewNode (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.app.slice.SliceItem (16)
- android.view.FrameMetrics (16)
- android.media.metrics.PlaybackMetrics$Builder (14)
- android.opengl.GLException (14)
- android.app.ApplicationExitInfo (13)
- android.widget.Magnifier (13)
- android.icu.text.BreakIterator (12)
- android.net.UrlQuerySanitizer (12)
- android.view.textclassifier.TextClassification (12)
- android.app.slice.Slice$Builder (9)
- android.media.MediaDrm$KeyRequest (9)
- android.service.autofill.Dataset$Builder (9)
- android.service.autofill.FillResponse$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.service.chooser.ChooserAction$Builder (8)
- android.view.SurfaceControl$Transaction (8)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.icu.text.ListFormatter (7)
- android.media.ApplicationMediaCapabilities$Builder (7)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Install Referrer | answers as an organic App Store install | nothing |
| Google Mobile Ads | not swapped: the app's shrinker renamed Google's ads classes, so its ads don't show | keep com.google.android.gms.ads.** in the app's ProGuard rules and convert again |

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
stack sizes recomputed in 6 classes; verify: 0 of 172794 app methods have code the JVM cannot map
lx: translated and assembled on Linux (448M for both iPhone and Simulator)
autostub: 178 classes generated (153 overrides inherited from the runtime), 183 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0
