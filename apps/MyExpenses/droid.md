# Android-lite: MyExpenses

android.jar: /tmp/android-34.jar
assets: 11 files in the APK, 0 under names that start with a dot
own APK kept for native code: 12M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 11 dex files -> 34104 classes
ctorfix: 483 interface-method calls fixed in 250 classes
ctorfix: 25 super calls on indirect superinterfaces routed through a direct one in 11 classes
ctorfix: 3298 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6090 shared return tails copied onto their paths in 2351 methods
ctorfix: 6 methods with mixed-up value kinds repaired, 1187 with too small a max stack, 2453 new arrays given a slot of their own
ctorfix: 3301 constructors put back in 3190 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 34489 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; threads given Android's stack size: 1; native methods with no stand-in: 309
compat: 71 missing methods rewritten, 68 without helper, 205 classes absent from the rt
java resources: 526 files from the APK added to app.jar
coverage: 99.3% (76191 of 76709 framework uses), 80 missing classes, 113 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 35133 classes, 186946 methods read, 0 MobiVM can't read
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
- android.view.textclassifier.TextClassifier (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 186957 app methods have code the JVM cannot map
lx: translated and assembled on Linux (5.1M for both iPhone and Simulator)
autostub: 105 classes generated (120 overrides inherited from the runtime), 124 members added, 0 filled in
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
- `explore 8` -> 7 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'Welcome to My Expenses' -> nothing changed
- tap '100% Private & Local-First Per' -> nothing changed
- tap 'First things first' -> nothing changed
- tap 'Your financial data stays excl' -> nothing changed
- tap 'your device' -> nothing changed
- tap 'storage (WebDAV, Nextcloud, Dr' -> nothing changed
- tap 'Dropbox)' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.07 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 0.8 ms, worst 11.1 ms over 7 taps
- frame rate after taps: 60.0 fps (0 of 630 frames dropped)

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
	at org.totschnig.myexpenses.activity.g8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.o8.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:104)
	at lab.droid.Droid$11.run(Droid.java:236)

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
