# Android-lite: Tuta

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3402 files in the APK, 0 under names that start with a dot
own APK kept for native code: 22M
dex2jar: 1 dex files -> 4600 classes
ctorfix: 260 interface-method calls fixed in 145 classes
ctorfix: 120 super calls on indirect superinterfaces routed through a direct one in 60 classes
ctorfix: 0 methods with mixed-up value kinds repaired, 260 with too small a max stack
ctorfix: 2 constructors put back in 2 classes
app classes: 4595 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 396
compat: 28 missing methods rewritten, 2 without helper, 4 classes absent from the rt
java resources: 67 files from the APK added to app.jar
coverage: 98.8% (12875 of 13027 framework uses), 28 missing classes, 43 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (20)
- android.transition.TransitionSet (17)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.view.ContentInfo (3)
- android.view.ScrollFeedbackProvider (3)
- android.webkit.WebMessage (3)
- android.content.AbstractThreadedSyncAdapter (2)
- android.graphics.text.PositionedGlyphs (2)
- android.hardware.biometrics.BiometricPrompt (2)
- android.hardware.biometrics.BiometricPrompt$AuthenticationResult (2)
- android.print.PrintAttributes$Builder (2)
- android.transition.Transition$EpicenterCallback (2)
- android.webkit.WebMessagePort (2)
- android.graphics.text.TextRunShaper (1)
- android.media.MediaDrm (1)
- android.net.MailTo (1)
- android.print.PrintManager (1)
- android.security.keystore.KeyPermanentlyInvalidatedException (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 3 classes
stack sizes recomputed in 3 classes; verify: 0 of 30711 app methods have code the JVM cannot map
autostub: 40 classes generated (14 overrides inherited from the runtime), 47 members added, 0 filled in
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
- droid-crash: start de.tutao.tutanota.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 5 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start de.tutao.tutanota density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/MainActivity: App started
droid-crash: start de.tutao.tutanota.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at de.tutao.tutashared.offline.AndroidSqlCipherFacade.<init>(Unknown Source)
	at de.tutao.tutanota.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)
	at lab.droid.headless.Main.main(Main.java:45)

D/ProfileInstaller: Installing profile for de.tutao.tutanota
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start de.tutao.tutanota.MainActivity: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
