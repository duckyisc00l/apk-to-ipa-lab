# Android-lite: MyExpenses

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 11M
dex2jar: 11 dex files -> 33962 classes
ctorfix: 473 interface-method calls fixed in 247 classes
ctorfix: 23 super calls on indirect superinterfaces routed through a direct one in 11 classes
ctorfix: 3255 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6028 shared return tails copied onto their paths in 2332 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 1183 with too small a max stack, 2485 new arrays given a slot of their own
ctorfix: 3258 constructors put back in 3148 classes
app classes: 34346 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 309
compat: 69 missing methods rewritten, 68 without helper, 204 classes absent from the rt
java resources: 526 files from the APK added to app.jar
coverage: 99.3% (76051 of 76615 framework uses), 88 missing classes, 137 missing members
type limit: already in MobiVM's compiler
sootcheck: 34990 classes, 186314 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.AbstractThreadedSyncAdapter (39)
- android.security.KeyPairGeneratorSpec$Builder (22)
- android.webkit.ClientCertRequest (19)
- android.view.textclassifier.TextClassification (17)
- android.content.SyncResult (15)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.credentials.GetCredentialException (10)
- android.widget.Magnifier (10)
- android.nfc.tech.IsoDep (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.graphics.pdf.PdfDocument (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.content.SyncStats (6)
- android.icu.text.ListFormatter (6)
- android.media.MediaDrm (6)
- android.security.KeyChain (6)
- android.graphics.BitmapRegionDecoder (5)
- android.view.RoundedCorner (5)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 186325 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.1M for both iPhone and Simulator)
autostub: 115 classes generated (119 overrides inherited from the runtime), 148 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 5 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to My Expenses' -> nothing changed
- tap '100% Private & Local-First Per' -> nothing changed
- tap '1. First things first' -> the screen changed
- tap 'Your financial data stays excl' -> the screen changed
- tap '2. Keep it safe' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.09 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 33.4 ms, worst 91.2 ms over 5 taps
- frame rate after taps: 59.5 fps (4 of 450 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.totschnig.myexpenses density 3.0 screen 1170x2289
I/a: ACRA is enabled for org.totschnig.myexpenses, initializing...
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/ColorResLoaderCreator: Table created, length: 1568
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at r8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.d0.f(Unknown Source)
	at r8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.f8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.n8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$11.run(Droid.java:209)
	at lab.droid.Droid.guard(Droid.java:355)
	at lab.droid.Droid.create(Droid.java:193)
	at lab.droid.Droid$10.run(Droid.java:187)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:63)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
