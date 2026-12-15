# Android-lite: MyExpenses

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 8 files in the APK, 0 under names that start with a dot
own APK kept for native code: 11M
dex2jar: 11 dex files -> 35001 classes
ctorfix: 469 interface-method calls fixed in 246 classes
ctorfix: 23 super calls on indirect superinterfaces routed through a direct one in 11 classes
ctorfix: 3350 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 1247 with too small a max stack
ctorfix: 3353 constructors put back in 3236 classes
app classes: 35401 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 309
compat: 69 missing methods rewritten, 68 without helper, 257 classes absent from the rt
java resources: 549 files from the APK added to app.jar
coverage: 99.2% (77280 of 77912 framework uses), 94 missing classes, 149 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.AbstractThreadedSyncAdapter (39)
- android.security.KeyPairGeneratorSpec$Builder (22)
- android.transition.Transition (22)
- android.webkit.ClientCertRequest (19)
- android.view.textclassifier.TextClassification (17)
- android.transition.TransitionSet (16)
- android.content.SyncResult (15)
- android.view.inputmethod.DeleteRangeGesture (12)
- android.view.inputmethod.SelectRangeGesture (12)
- android.credentials.GetCredentialException (10)
- android.widget.Magnifier (10)
- android.nfc.tech.IsoDep (9)
- android.view.inputmethod.DeleteGesture (8)
- android.view.inputmethod.SelectGesture (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.content.SyncStats (6)
- android.icu.text.ListFormatter (6)
- android.media.MediaDrm (6)
- android.security.KeyChain (6)
- android.text.Annotation (6)
- android.graphics.BitmapRegionDecoder (5)

## Google Play services on iPhone

Google's own server checks (sign-in tokens, Play Integrity, purchase signatures) are never faked: they fail, and the developer checks with Apple instead.

| Feature | On iPhone | Developer setup |
|---|---|---|
| Credential Manager | not mapped: fails cleanly | passwords and passkeys need iPhone's own APIs |

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 195884 app methods have code the JVM cannot map
autostub: 126 classes generated (138 overrides inherited from the runtime), 160 members added, 0 filled in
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
- `explore 8` -> 8 taps, 1 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Theme' -> nothing changed
- tap 'System default' -> nothing changed
- tap 'Font size' -> nothing changed
- tap 'Transaction list' -> nothing changed
- tap 'My Expenses adapts to your preference' -> nothing changed
- tap 'NEXT' -> the screen changed
- tap 'Your data stays in your hands' -> nothing changed
- tap 'Experimental' -> opened a menu or pop-up
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 4.6 ms, 153 views measured
- one-view relayout: 1.81 ms, 59 views measured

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
I/ColorResLoaderCreator: Table created, length: 1576
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at w8.n.a(Unknown Source)
	at org.totschnig.myexpenses.activity.c0.a(Unknown Source)
	at w8.j.a(Unknown Source)
	at org.totschnig.myexpenses.activity.BaseActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.q7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.y7.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.SyncBackendSetupActivity.onCreate(Unknown Source)
	at org.totschnig.myexpenses.activity.OnboardingActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:82)
	at lab.droid.Droid$10.run(Droid.java:177)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.create(Droid.java:161)
	at lab.droid.Droid$9.run(Droid.java:155)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:131)

## Not covered yet: Android parts the app called while running (calls)
- drawable ?suwNavBarButtonBackground (a theme attribute the theme doesn't set) (1)
- drawable ?suwNavBarBackgroundColor (a theme attribute the theme doesn't set) (1)
