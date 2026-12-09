# Android-lite: Fennec

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 3 dex files -> 41692 classes
ctorfix: 3382 interface-method calls fixed in 1174 classes
ctorfix: 1044 super calls on indirect superinterfaces routed through a direct one in 521 classes
ctorfix: 7172 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 958 with too small a max stack
ctorfix: 1 package-private classes used from other packages made public
ctorfix: 7178 constructors put back in 7127 classes
app classes: 42213 (dropped 8 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 12; native methods with no stand-in: 1699
compat: 36 missing methods rewritten, 8 without helper, 33 classes absent from the rt
java resources: 167 files from the APK added to app.jar
coverage: 97.9% (96778 of 98873 framework uses), 209 missing classes, 485 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.widget.NumberPicker (49)
- android.media.MediaDrm (45)
- android.hardware.camera2.CameraCharacteristics (40)
- android.util.AtomicFile (39)
- android.app.SearchableInfo (31)
- android.provider.DocumentsContract (30)
- android.graphics.SurfaceTexture (28)
- android.hardware.Camera (25)
- android.speech.tts.TextToSpeech (24)
- android.view.inputmethod.BaseInputConnection (24)
- android.view.inputmethod.InputConnectionWrapper (24)
- android.hardware.camera2.CaptureRequest$Builder (23)
- android.view.TextureView (23)
- android.media.ImageReader (22)
- android.app.assist.AssistStructure$ViewNode (18)
- android.media.metrics.TrackChangeEvent$Builder (17)
- android.app.slice.SliceItem (16)
- android.hardware.camera2.CameraDevice (16)
- android.hardware.camera2.CameraManager (16)
- android.hardware.display.DisplayManager (16)
- android.media.Image (16)
- android.view.inputmethod.InputContentInfo (16)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Install Referrer | answers as an organic App Store install | nothing |
| Play Integrity | not available: the call fails (no faking Google's verdict) | App Attest on iPhone, checked by your server |
| Google Mobile Ads | not available (it loads code from Play services) | the Google Mobile Ads iOS SDK in a native app |
| Google Pay | not available | Apple Pay |
| In-app review | works as Apple's rating prompt (SKStoreReviewController); iPhone decides when it shows | nothing |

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

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 285 classes generated (283 overrides inherited from the runtime), 485 members added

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
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.02 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.mozilla.fennec_fdroid density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/sqlite-jdbc-3.47.1.0.jar:/tmp/slf4j-api-2.0.16.jar:/tmp/wide/Fennec/out/work/app.jar)
	at com.sun.jna.Native.loadNativeDispatchLibraryFromClasspath(Unknown Source)
	at com.sun.jna.Native.loadNativeDispatchLibrary(Unknown Source)
	at com.sun.jna.Native.<clinit>(Unknown Source)
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.FenixApplication.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native
	at com.sun.jna.Memory.malloc(Unknown Source)
	at com.sun.jna.Memory.<init>(Unknown Source)
	at mozilla.appservices.remotesettings.RemoteSettingsService.<init>(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService$$ExternalSyntheticLambda0.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at mozilla.components.support.remotesettings.RemoteSettingsService.getRemoteSettingsService(Unknown Source)
	at org.mozilla.fenix.home.HomeFragment$$ExternalSyntheticLambda37.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getNimbus(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda3.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)
	at org.mozilla.fenix.components.Components.getAnalytics(Unknown Source)
	at org.mozilla.fenix.components.Components$$ExternalSyntheticLambda23.invoke(Unknown Source)
	at kotlin.SynchronizedLazyImpl.getValue(Unknown Source)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.mozilla.fenix.HomeActivity: java.lang.NoClassDefFoundError: Could not initialize class com.sun.jna.Native (2)
- Application.onCreate: java.lang.UnsatisfiedLinkError: Native library (com/sun/jna/linux-x86-64/libjnidispatch.so) not found in resource path (/tmp/wide/Fennec/out/work/rt-headless:/tmp/sqlite-jdbc-3.4 (2)
