# Android-lite: MoneyManagerEx

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 33 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.2M
dex2jar: 1 dex files -> 5382 classes
ctorfix: 14 interface-method calls fixed in 10 classes
ctorfix: 804 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1010 shared return tails copied onto their paths in 498 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 438 with too small a max stack, 304 new arrays given a slot of their own
ctorfix: 805 constructors put back in 763 classes
app classes: 5518 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 50
compat: 36 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.8% (71308 of 71441 framework uses), 18 missing classes, 68 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telephony.SmsMessage (3)
- android.view.ScrollFeedbackProvider (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.content.AbstractThreadedSyncAdapter (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.RoundedCorner (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (1)
- android.os.ParcelFormatException (1)
- android.text.method.MetaKeyKeyListener (1)
- android.text.method.ReplacementTransformationMethod (1)
- android.text.method.SingleLineTransformationMethod (1)
- android.util.EventLog (1)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.database.DatabaseUtils.cursorDoubleToCursorValues(Landroid/database/Cursor;Ljava/lang/String;Landroid/content/ContentValues;)V (12)
- android.database.DatabaseUtils.cursorDoubleToContentValuesIfPresent(Landroid/database/Cursor;Landroid/content/ContentValues;Ljava/lang/String;)V (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 35814 app methods have code the JVM cannot map
lx: translated and assembled on Linux (12M for both iPhone and Simulator)
autostub: 26 classes generated (34 overrides inherited from the runtime), 72 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.openInputStream null://null

## Exploring (taps on the app's screens)
- tap 'Swipe left to continue…' -> nothing changed
- tap 'assets, and investments.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 25 views measured
- one-view relayout: 0.22 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.3 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.money.manager.ex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.openInputStream null://null
droid: 4 widget provider(s) drawing their iPhone widgets
W/kq: keyset not found, will generate a new one
java.io.FileNotFoundException: can't read keyset; the pref value __androidx_security_crypto_encrypted_prefs_key_keyset__ does not exist
	at xz.t(Unknown Source)
	at m12.n(Unknown Source)
	at nu1.L(Unknown Source)
	at nu1.c(Unknown Source)
	at c70.a(Unknown Source)
	at ky1.<init>(Unknown Source)
	at ky1.x(Unknown Source)
	at com.money.manager.ex.MmexApplication.b(Unknown Source)
	at l31.<init>(Unknown Source)
	at com.money.manager.ex.MmexApplication.d(Unknown Source)
	at ux.get(Unknown Source)
	at sw.get(Unknown Source)
	at rw.<init>(Unknown Source)
	at com.money.manager.ex.widget.SummaryWidgetProvider.onUpdate(Unknown Source)
	at android.appwidget.AppWidgetProvider.onReceive(AppWidgetProvider.java:13)
	at lab.droid.Broadcasts.receive(Broadcasts.java:71)
	at lab.droid.Broadcasts.access$000(Broadcasts.java:14)
	at lab.droid.Broadcasts$1.run(Broadcasts.java:58)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.openInputStream null://null (2)
