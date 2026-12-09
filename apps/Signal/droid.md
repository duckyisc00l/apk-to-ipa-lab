# Android-lite: Signal

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 43080 classes
ctorfix: 2 interface-method calls fixed in 1 classes
ctorfix: 4836 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 4847 constructors put back in 4727 classes
app classes: 43416 (dropped 12 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1758
compat: 10 missing methods rewritten, 13 without helper, 19 classes absent from the rt
java resources: 771 files from the APK added to app.jar
coverage: 97.6% (125897 of 128956 framework uses), 279 missing classes, 492 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.hardware.camera2.CameraCharacteristics (131)
- android.hardware.camera2.CaptureResult (92)
- android.media.MediaExtractor (80)
- android.graphics.SurfaceTexture (59)
- android.media.AudioRecord (59)
- android.transition.Transition (52)
- android.view.TextureView (51)
- android.transition.TransitionValues (47)
- android.hardware.camera2.CaptureRequest (45)
- android.hardware.camera2.CameraManager (33)
- android.app.SearchableInfo (31)
- android.media.MediaDrm (30)
- android.telecom.Connection (30)
- android.hardware.camera2.CameraDevice (26)
- android.graphics.BitmapRegionDecoder (25)
- android.hardware.Camera (25)
- android.hardware.camera2.CameraAccessException (25)
- android.media.AudioRecordingConfiguration (25)
- android.media.Image (24)
- android.text.Annotation (23)
- android.app.ActivityOptions (22)
- android.provider.DocumentsContract (21)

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
autostub: 375 classes generated (319 overrides inherited from the runtime), 463 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.thoughtcrime.securesms density 3.0 screen 1170x2289
I/FirebaseApp: Device unlocked: initializing all Firebase APIs for app [DEFAULT]
W/Metadata: Failed to find package android.content.pm.PackageManager$NameNotFoundException: com.google.android.gms
I/FirebaseInitProvider: FirebaseApp initialization successful
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.signal.storage.database.SqlCipherLibraryLoader.load(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.lambda$onCreate$0(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.$r8$lambda$vv6743ogNBAaQNcivpzBaI7HMLg(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext$$ExternalSyntheticLambda0.run(Unknown Source)
	at org.thoughtcrime.securesms.util.AppStartup.execute(Unknown Source)
	at org.thoughtcrime.securesms.ApplicationContext.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.thoughtcrime.securesms.MainActivity: androidx.startup.StartupException: lateinit property _application has not been initialized
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getApplication(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies._networkModule$lambda$0(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.$r8$lambda$pxpzBTm5PLzdm2jssFpJ9TfmhmY(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies$$ExternalSyntheticLambda10.invoke(Unknown Source)
	at org.signal.core.util.ResettableLazy.getValue(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getNetworkModule(Unknown Source)
	at org.thoughtcrime.securesms.dependencies.AppDependencies.getSignalServiceNetworkAccess(Unknown Source)
	at org.thoughtcrime.securesms.PassphraseRequiredActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- uncaught on signal-bounded-0: androidx.startup.StartupException: lateinit property provider has not been initialized (2)
- start org.thoughtcrime.securesms.MainActivity: androidx.startup.StartupException: lateinit property _application has not been initialized (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
- uncaught on signal-bounded-9: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
- uncaught on signal-bounded-8: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-7: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
- uncaught on signal-bounded-6: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-5: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-4: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-3: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-2: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
- uncaught on signal-bounded-25: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
- uncaught on signal-bounded-23: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local1>" is null (1)
- uncaught on signal-bounded-22: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
- uncaught on signal-bounded-21: androidx.startup.StartupException: lateinit property provider has not been initialized (1)
