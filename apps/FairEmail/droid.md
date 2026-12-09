# Android-lite: FairEmail

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
Please report this file to one of following link if possible (any one).
    https://github.com/ThexXTURBOXx/dex2jar/issues
    nico.mexis@kabelmail.de
dex2jar: 3 dex files -> 20643 classes
ctorfix: 755 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 3 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 760 constructors put back in 702 classes
app classes: 20798 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 10
compat: 11 missing methods rewritten, 16 without helper, 224 classes absent from the rt
java resources: 266 files from the APK added to app.jar
coverage: 98.6% (95551 of 96900 framework uses), 114 missing classes, 373 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.inspector.PropertyReader (106)
- android.view.inspector.PropertyMapper (102)
- android.app.SearchableInfo (31)
- android.transition.Transition (22)
- android.transition.TransitionSet (17)
- android.security.KeyChain (16)
- android.app.ApplicationExitInfo (15)
- android.service.controls.Control$StatefulBuilder (15)
- android.view.inputmethod.InputConnectionWrapper (15)
- android.system.Os (14)
- android.app.ActivityOptions (12)
- android.provider.ContactsContract$CommonDataKinds$Email (12)
- android.provider.ContactsContract$Contacts (12)
- android.provider.CalendarContract$Events (11)
- android.system.OsConstants (11)
- android.content.UriPermission (10)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.service.quicksettings.Tile (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.media.MediaMuxer (9)
- android.graphics.SurfaceTexture (8)
- android.icu.text.BreakIterator (8)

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
autostub: 176 classes generated (175 overrides inherited from the runtime), 332 members added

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
- one-view relayout: 0.01 ms, 2 views measured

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
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	at lab.droid.headless.Main.main(Main.java:24)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log
	at eu.faircode.email.ApplicationEx.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)
Caused by: java.lang.ExceptionInInitializerError: Exception java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib [in thread "main"]
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at eu.faircode.email.Log.<clinit>(Unknown Source)
	at eu.faircode.email.FairEmailLoggingProvider.setup(Unknown Source)
	at eu.faircode.email.ApplicationEx.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:55)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:55)
	... 1 more

droid-crash: start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain
	at lab.droid.Droid$9.run(Droid.java:137)
	at lab.droid.Droid.guard(Droid.java:270)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start eu.faircode.email.ActivityMain: java.lang.RuntimeException: can't create activity eu.faircode.email.ActivityMain (2)
- Application.onCreate: java.lang.NoClassDefFoundError: Could not initialize class eu.faircode.email.Log (2)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no fairemail in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
