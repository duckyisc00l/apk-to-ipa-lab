# Android-lite: Linphone

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 30 files in the APK, 0 under names that start with a dot
own APK kept for native code: 15M
dex2jar: 1 dex files -> 4804 classes
ctorfix: 654 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1223 shared return tails copied onto their paths in 432 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 1612 with too small a max stack, 212 new arrays given a slot of their own
ctorfix: 655 constructors put back in 615 classes
app classes: 4927 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 8; native methods with no stand-in: 2662
compat: 18 missing methods rewritten, 0 without helper, 1 classes absent from the rt
java resources: 130 files from the APK added to app.jar
coverage: 99.7% (72620 of 72837 framework uses), 32 missing classes, 65 missing members
type limit: already in MobiVM's compiler
sootcheck: 5571 classes, 33921 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telecom.Connection (31)
- android.telecom.DisconnectCause (17)
- android.graphics.pdf.PdfRenderer$Page (8)
- android.telecom.CallControl (8)
- android.telecom.CallAudioState (7)
- android.app.ApplicationExitInfo (6)
- android.bluetooth.BluetoothDevice (6)
- android.app.ApplicationStartInfo (5)
- android.graphics.pdf.PdfRenderer (5)
- android.telecom.CallAttributes$Builder (4)
- android.telecom.CallEndpoint (3)
- android.telecom.ConnectionRequest (3)
- android.telecom.PhoneAccount$Builder (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.graphics.drawable.AnimatedImageDrawable (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.telecom.PhoneAccountHandle (2)
- android.app.AppComponentFactory (1)
- android.app.NotificationManager$Policy (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.media.ThumbnailUtils (1)
- android.net.InetAddresses (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 2 classes
stack sizes recomputed in 2 classes; verify: 0 of 33921 app methods have code the JVM cannot map
lx: translated and assembled on Linux (102M for both iPhone and Simulator)
autostub: 46 classes generated (98 overrides inherited from the runtime), 66 members added, 0 filled in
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
- droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized

## Exploring (taps on the app's screens)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 3 views measured
- one-view relayout: 0.01 ms, 2 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.linphone density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-crash: Application.onCreate: java.lang.UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at org.linphone.core.FactoryImpl.<clinit>(Unknown Source)
	at org.linphone.core.Factory.instance(Unknown Source)
	at org.linphone.LinphoneApplication.onCreate(Unknown Source)
	at lab.droid.Droid$6.run(Droid.java:120)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.boot(Droid.java:120)
	at lab.droid.Droid.start(Droid.java:58)
	at lab.droid.headless.Main.main(Main.java:63)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
droid-crash: start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized
	at a.a.F(Unknown Source)
	at I3.k.getTheme(Unknown Source)
	at android.content.Context.setTheme(Context.java:58)
	at android.view.ContextThemeWrapper.setTheme(ContextThemeWrapper.java:21)
	at android.app.Activity.setTheme(Activity.java:53)
	at k.h.setTheme(Unknown Source)
	at android.app.Activity.attach(Activity.java:43)
	at lab.droid.Droid$11.run(Droid.java:203)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered

## Errors the runtime caught (the app kept going)
- start org.linphone.ui.main.MainActivity: C0.z: lateinit property corePreferences has not been initialized (3)
- Application.onCreate: java.lang.UnsatisfiedLinkError: no c++_shared in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
