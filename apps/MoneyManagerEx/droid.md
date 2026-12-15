# Android-lite: MoneyManagerEx

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 33 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.2M
dex2jar: 1 dex files -> 5380 classes
ctorfix: 14 interface-method calls fixed in 10 classes
ctorfix: 804 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 439 with too small a max stack
ctorfix: 805 constructors put back in 763 classes
app classes: 5516 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 50
compat: 36 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.8% (71303 of 71456 framework uses), 23 missing classes, 72 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.ContentInfo$Builder (5)
- android.text.PrecomputedText$Params (4)
- android.telephony.SmsMessage (3)
- android.view.ContentInfo (3)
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
- android.util.LogPrinter (1)
- android.view.SoundEffectConstants (1)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 35802 app methods have code the JVM cannot map
autostub: 34 classes generated (41 overrides inherited from the runtime), 76 members added, 0 filled in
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
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.13 ms, 14 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.money.manager.ex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.openInputStream null://null
D/ProfileInstaller: Installing profile for com.money.manager.ex
```

## Not covered yet: Android parts the app called while running (calls)
- ContentResolver.openInputStream null://null (2)
