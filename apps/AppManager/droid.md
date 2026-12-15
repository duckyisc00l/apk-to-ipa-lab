# Android-lite: AppManager

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 31 files in the APK, 0 under names that start with a dot
own APK kept for native code: 13M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 30717 classes
ctorfix: static initialiser taken out of 5 annotation types (0 reads of their fields redirected)
ctorfix: 1 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 0 constructors put back in 0 classes
app classes: 30714 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 164
compat: 28 missing methods rewritten, 17 without helper, 52 classes absent from the rt
java resources: 808 files from the APK added to app.jar
coverage: 99.0% (106652 of 107687 framework uses), 126 missing classes, 261 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.content.pm.PermissionInfo (68)
- android.transition.Transition (42)
- android.transition.TransitionSet (22)
- android.print.PrintAttributes$Builder (17)
- android.transition.TransitionValues (16)
- android.location.GnssStatus (15)
- android.view.ContentInfo$Builder (14)
- android.hardware.biometrics.BiometricPrompt$Builder (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (12)
- android.print.PrintDocumentInfo$Builder (12)
- android.accessibilityservice.AccessibilityService (11)
- android.print.PrintAttributes (11)
- android.print.pdf.PrintedPdfDocument (11)
- android.util.StringBuilderPrinter (11)
- android.view.WindowInsetsAnimationController (10)
- android.app.Notification$ProgressStyle (9)
- android.app.RemoteAction (9)
- android.content.pm.PackageStats (9)
- android.location.GpsSatellite (9)
- android.view.DisplayCutout$Builder (9)
- android.view.FrameMetrics (9)
- android.security.KeyPairGeneratorSpec$Builder (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 219973 app methods have code the JVM cannot map
autostub: 166 classes generated (136 overrides inherited from the runtime), 257 members added, 0 filled in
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
- `explore 8` -> 8 taps, 8 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- dalvik.system.ZipPathValidator.clearCallback()

## Exploring (taps on the app's screens)
- tap 'KeyStore' -> opened a dialog
- tap 'Show password' -> opened a dialog
- tap '"The following is the App Mana' -> opened a dialog
- tap 'password. Please store it in a' -> opened a dialog
- tap 'KeyStore. "This message will n' -> opened a dialog
- tap 'again.' -> opened a dialog
- tap 'eVJRCFM30CYv78nn' -> opened a dialog
- tap '2zQsQJ4QIRaX4z' -> opened a dialog
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 52 views measured
- one-view relayout: 0.14 ms, 40 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start io.github.muntashirakon.AppManager density 3.0 screen 1170x2289
droid-missing: dalvik.system.ZipPathValidator.clearCallback()
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/KSManager: Using keystore BKS
I/CompatUtil: Loading local protection key
I/CompatUtil: Generating AES key with keystore
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for io.github.muntashirakon.AppManager
```

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.ZipPathValidator.clearCallback() (2)
