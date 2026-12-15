# Android-lite: Cromite

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 335 files in the APK, 0 under names that start with a dot
own APK kept for native code: 65M
dex2jar: 2 dex files -> 18844 classes
ctorfix: 110 interface-method calls fixed in 70 classes
ctorfix: 7 super calls on indirect superinterfaces routed through a direct one in 5 classes
ctorfix: static initialiser taken out of 9 annotation types (0 reads of their fields redirected)
ctorfix: 10341 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 516 with too small a max stack
ctorfix: 10346 constructors put back in 10291 classes
app classes: 19257 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 7; native methods with no stand-in: 733
compat: 47 missing methods rewritten, 1 without helper, 0 classes absent from the rt
java resources: 0 files from the APK added to app.jar
coverage: 98.6% (130511 of 132389 framework uses), 242 missing classes, 330 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.TransitionSet (79)
- android.transition.Transition (51)
- android.view.SurfaceControl$Transaction (37)
- android.nfc.NdefRecord (34)
- android.graphics.pdf.PdfRenderer$Page (26)
- android.media.MediaDrm (26)
- android.transition.ChangeBounds (22)
- android.transition.TransitionManager (22)
- android.graphics.pdf.PdfRendererPreV$Page (21)
- android.app.RemoteAction (20)
- android.view.ViewStructure$HtmlInfo$Builder (20)
- android.app.ActivityManager$RecentTaskInfo (18)
- android.bluetooth.BluetoothDevice (18)
- android.net.MailTo (17)
- android.animation.TimeAnimator (16)
- android.graphics.HardwareRenderer (16)
- android.bluetooth.BluetoothGatt (15)
- android.media.MediaRoute2Info (15)
- android.accessibilityservice.AccessibilityServiceInfo (14)
- android.hardware.HardwareBuffer (14)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (14)
- android.graphics.pdf.models.FormWidgetInfo (13)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 4 classes
stack sizes recomputed in 4 classes; verify: 0 of 71140 app methods have code the JVM cannot map
autostub: 309 classes generated (224 overrides inherited from the runtime), 330 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.view.Window.getNavigationBarDividerColor()
- android.view.Window.getRootSurfaceControl()

## App errors (first line of each)
- droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
- droid-crash: start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NullPointerException: Cannot read field "r" because "<local1>" is null

## Exploring (taps on the app's screens)
- tap 'OK' -> the app closed its screen
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 23 views measured
- one-view relayout: 0.05 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.cromite.cromite density 3.0 screen 1170x2289
I/cr_SplitCompatApp: version=153.0.8010.37 (801003702) minSdkVersion=29 processName=org.cromite.cromite isIsolatedProcess=false splits=<none>
droid-crash: Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
	at java.base/java.lang.ClassLoader.loadLibrary(ClassLoader.java:2434)
	at java.base/java.lang.Runtime.loadLibrary0(Runtime.java:818)
	at java.base/java.lang.System.loadLibrary(System.java:2006)
	at lab.natives.Natives.loadLibrary(Natives.java:21)
	at q87.d(Unknown Source)
	at q87.a(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.d(Unknown Source)
	at c7d.attachBaseContext(Unknown Source)
	at org.chromium.chrome.browser.base.SplitChromeApplication.attachBaseContext(Unknown Source)
	at android.app.Application.lab$attach(Application.java:38)
	at lab.droid.Droid$2.run(Droid.java:71)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:71)
	at lab.droid.headless.Main.main(Main.java:45)

droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/cr_ChromeCrashReporter: Invalid configuration
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/cr_DisplayManager: Is Display Topology available: false
I/cr_MultiInstance: Intent routed via ChromeLauncherActivity: false
Activity referrer: null
Intent referrer extra: null
Intent contains LAUNCHER category: false
Intent contains FLAG_ACTIVITY_MULTIPLE_TASK: false
Intent contains FLAG_ACTIVITY_NEW_TASK: false

## Not covered yet: Android parts the app called while running (calls)
- android.view.Window.getRootSurfaceControl() (2)
- android.view.Window.getNavigationBarDividerColor() (2)

## Errors the runtime caught (the app kept going)
- start org.chromium.chrome.browser.firstrun.FirstRunActivity: java.lang.NullPointerException: Cannot read field "r" because "<local1>" is null (3)
- Application.attachBaseContext: java.lang.UnsatisfiedLinkError: no chrome in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (3)
