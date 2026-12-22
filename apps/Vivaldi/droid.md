# Android-lite: Vivaldi

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 880 files in the APK, 0 under names that start with a dot
own APK kept for native code: 125M
dex2jar: 2 dex files -> 21359 classes
ctorfix: 110 interface-method calls fixed in 73 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 6 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 11689 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1360 shared return tails copied onto their paths in 877 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 479 with too small a max stack, 571 new arrays given a slot of their own
ctorfix: 11694 constructors put back in 11634 classes
app classes: 21791 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 685
compat: 45 missing methods rewritten, 2 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 98.9% (142962 of 144619 framework uses), 233 missing classes, 303 missing members
type limit: already in MobiVM's compiler
sootcheck: 22435 classes, 78473 methods read, 1 MobiVM can't read (first: dk8 ck8 d(android.nfc.NdefMessage): java.lang.RuntimeException: Exception reference used other than as the first statement of an exception handler.)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.media.MediaDrm (25)
- android.graphics.pdf.PdfRendererPreV$Page (21)
- android.app.ActivityManager$RecentTaskInfo (19)
- android.app.RemoteAction (19)
- android.bluetooth.BluetoothDevice (18)
- android.net.MailTo (17)
- android.view.ViewStructure$HtmlInfo$Builder (17)
- android.graphics.HardwareRenderer (16)
- android.bluetooth.BluetoothGatt (15)
- android.media.MediaRoute2Info (15)
- android.accessibilityservice.AccessibilityServiceInfo (14)
- android.hardware.HardwareBuffer (14)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
- android.animation.TimeAnimator (13)
- android.graphics.pdf.models.FormWidgetInfo (13)
- android.media.MediaRouter2 (13)
- android.media.MediaRouter2$RoutingController (13)
- android.view.DragAndDropPermissions (13)
- android.view.SurfaceControl$Builder (13)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Fused location | works: Core Location | nothing (the location prompt sentence is added) |
| Google Sign-In | works as Sign in with Apple: the account's ID token is Apple's | Sign in with Apple capability; your server checks the token with Apple (audience = bundle id), not Google |
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |
| Firebase Cloud Messaging | works on APNs: the token the app gets is the APNs device token | an APNs key in your Apple developer account, the aps-environment entitlement, and your server sending through APNs |
| Google Cast | not available | AirPlay |
| ML Kit | only the parts bundled in the app work | Vision framework |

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
verify: 0 of 78473 app methods have code the JVM cannot map
lx: translated and assembled on Linux (438M for both iPhone and Simulator)
autostub: 301 classes generated (212 overrides inherited from the runtime), 304 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 1 with an error

## Missing Android features hit
- ContentResolver.query content://androidx.car.app.connection
- drawable @drawable/APKTOOL_RENAMED_0x7f0908db (not in the build)

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NoSuchFieldException: mClassLoader

## Exploring (taps on the app's screens)
- tap 'OK' -> the app closed its screen; error: droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 3

## Errors after taps (first line of each)
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x3): java.lang.NoSuchFieldException: mClassLoader
- droid-crash: the app closed its first screen 8 times in a row at launch; not restarting it again

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 43 views measured
- one-view relayout: 0.08 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 9.1 ms, worst 9.1 ms over 1 taps
- frame rate after taps: 60.0 fps (0 of 90 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.vivaldi.browser density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=8.3.4192.139 (541920139) minSdkVersion=29 processName=com.vivaldi.browser isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at g67.d(Unknown Source)
	at g67.a(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.e(Unknown Source)
	at fyc.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

## Not covered yet: Android parts the app called while running (calls)
- drawable @drawable/APKTOOL_RENAMED_0x7f0908db (not in the build) (1)
- ContentResolver.query content://androidx.car.app.connection (1)

## Errors the runtime caught (the app kept going)
- start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x2): java.lang.NoSuchFieldException: mClassLoader (3)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
- the app closed its first screen 8 times in a row at launch; not restarting it again (2)
- start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NoSuchFieldException: mClassLoader (2)
- start org.chromium.chrome.browser.firstrun.FirstRunActivity (again, x3): java.lang.NoSuchFieldException: mClassLoader (2)
