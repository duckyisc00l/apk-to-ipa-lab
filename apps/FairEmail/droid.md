# Android-lite: FairEmail

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 109 files in the APK, 0 under names that start with a dot
own APK kept for native code: 16M
java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 0
java.lang.ArrayIndexOutOfBoundsException: Index -1 out of bounds for length 0
Detail Error Information in File ./classes-error.zip
dex2jar: 3 dex files -> 20968 classes
ctorfix: 755 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 2053 shared return tails copied onto their paths in 1343 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 0 with too small a max stack, 2885 new arrays given a slot of their own
ctorfix: 760 constructors put back in 702 classes
app classes: 21123 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 10
compat: 20 missing methods rewritten, 13 without helper, 187 classes absent from the rt
java resources: 263 files from the APK added to app.jar
coverage: 99.4% (96356 of 96972 framework uses), 61 missing classes, 136 missing members
type limit: already in MobiVM's compiler
sootcheck: 21767 classes, 119627 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.security.KeyChain (16)
- android.app.ApplicationExitInfo (15)
- android.service.controls.Control$StatefulBuilder (15)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.service.quicksettings.Tile (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaMuxer (9)
- android.icu.text.BreakIterator (8)
- android.text.method.ArrowKeyMovementMethod (8)
- android.graphics.BitmapRegionDecoder (6)
- android.service.controls.Control$StatelessBuilder (6)
- android.view.ScrollCaptureSession (6)
- android.drm.DrmManagerClient (5)
- android.graphics.pdf.PdfRenderer$Page (5)
- android.media.MediaDrm (5)
- android.view.RoundedCorner (5)
- android.view.textclassifier.ConversationAction (5)
- android.app.RemoteAction (4)
- android.graphics.pdf.PdfRenderer (4)
- android.view.textclassifier.ConversationActions$Request$Builder (4)

### Entitlements to turn on when signing

The IPA is unsigned. In your Apple developer account turn these capabilities on for the bundle id, and sign with this entitlements file:

- `com.apple.developer.associated-domains`: web links open the app (Universal Links): each site also serves /.well-known/apple-app-site-association naming the app

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE plist PUBLIC "-//Apple//DTD PLIST 1.0//EN" "http://www.apple.com/DTDs/PropertyList-1.0.dtd">
<plist version="1.0"><dict>
  <key>com.apple.developer.associated-domains</key><array><string>applinks:oauth.faircode.eu</string></array>
</dict></plist>
```

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 119627 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.9M for both iPhone and Simulator)
autostub: 89 classes generated (110 overrides inherited from the runtime), 123 members added, 0 filled in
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
- android.widget.RemoteViews.setColorStateListAttr()

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
- droid-crash: start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain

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
droid: start eu.faircode.email density 3.0 screen 1170x2289
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Log.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$3.run(Droid.java:108)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:108)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
	at eu.faircode.email.ApplicationEx.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)

## Not covered yet: Android parts the app called while running (calls)
- android.widget.RemoteViews.setColorStateListAttr() (1)

## Errors the runtime caught (the app kept going)
- start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain (3)
- Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log (3)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
