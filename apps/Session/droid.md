# Android-lite: Session

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 304 files in the APK, 0 under names that start with a dot
own APK kept for native code: 29M
dex2jar: 2 dex files -> 18180 classes
ctorfix: 279 interface-method calls fixed in 175 classes
ctorfix: 3907 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5206 shared return tails copied onto their paths in 1637 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 1182 with too small a max stack, 760 new arrays given a slot of their own
ctorfix: 3916 constructors put back in 3849 classes
app classes: 18426 (dropped 13 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 900
compat: 47 missing methods rewritten, 4 without helper, 4 classes absent from the rt
java resources: 201 files from the APK added to app.jar
coverage: 99.1% (75665 of 76357 framework uses), 117 missing classes, 152 missing members
type limit: already in MobiVM's compiler
sootcheck: 19070 classes, 91704 methods read, 1 MobiVM can't read (first: c4 java.lang.Object invoke(java.lang.Object): soot.AbstractSootFieldRef$FieldResolutionFailedException: Class android.content.pm.ResolveInfo doesn't have field labelRes : int; failed to resolve in superclasses and interfacesLooking in android.content.pm.ResolveInfo which has fields [<android.content.pm.ResolveInfo: android.content.pm.ActivityInfo activityInfo>, <android.content.pm.ResolveInfo: android.content.pm.ServiceInfo serviceInfo>, <android.content.pm.ResolveInfo: android.content.pm.ProviderInfo providerInfo>, <android.content.pm.ResolveInfo: java.lang.String resolvePackageName>, <android.content.pm.ResolveInfo: android.content.IntentFilter filter>, <android.content.pm.ResolveInfo: int priority>, <android.content.pm.ResolveInfo: int match>, <android.content.pm.ResolveInfo: boolean isDefault>]
Looking in java.lang.Object which has fields []
)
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
lx: translated and assembled on Linux (53M for both iPhone and Simulator)
autostub: 169 classes generated (143 overrides inherited from the runtime), 158 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 0 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.thoughtcrime.securesms.home.HomeActivity: kb2: lateinit property textSecurePreferences has not been initialized

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start network.loki.messenger density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
I/FirebaseInitProvider: FirebaseApp initialization successful
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/PartAndBlobProvider: onCreate()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.thoughtcrime.securesms.home.HomeActivity: kb2: lateinit property textSecurePreferences has not been initialized
	at org.thoughtcrime.securesms.BaseActionBarActivity.getPreferences(Unknown Source)
	at org.thoughtcrime.securesms.BaseActionBarActivity.getTheme(Unknown Source)
	at android.content.Context.setTheme(Context.java:58)
	at android.view.ContextThemeWrapper.setTheme(ContextThemeWrapper.java:21)
	at android.app.Activity.setTheme(Activity.java:53)
	at un.setTheme(Unknown Source)
	at android.app.Activity.attach(Activity.java:43)
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.thoughtcrime.securesms.home.HomeActivity: kb2: lateinit property textSecurePreferences has not been initialized (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
