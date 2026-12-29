# Android-lite: TermuxAPI

android.jar: /tmp/android-34.jar
assets: 2 files in the APK, 0 under names that start with a dot
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 3333 classes
ctorfix: 10 interface-method calls fixed in 8 classes
ctorfix: 2 super calls on indirect superinterfaces routed through a direct one in 2 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: org.lsposed.hiddenapibypass.HiddenApiBypass is LSPosed's hidden-API bypass under another name; it answers without reading Android's runtime memory, as the runtime's stand-in does
ctorfix: 980 shared return tails copied onto their paths in 585 methods
ctorfix: 0 methods with mixed-up value kinds repaired, 140 with too small a max stack, 62 new arrays given a slot of their own
ctorfix: 3 constructors put back in 3 classes
java library: 27 newer members added to dalvik/system/VMRuntime, java/util/Locale, libcore/io/BlockGuardOs, sun/misc/Unsafe
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
MobiVM argument fix: ios/arm64/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
MobiVM argument fix: ios/arm64-simulator/librobovm-core.a: 30 instructions changed (booleans, bytes, chars and shorts take their own size on the stack)
app classes: 3328 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 0
compat: 21 missing methods rewritten, 3 without helper, 0 classes absent from the rt
java resources: 96 files from the APK added to app.jar
coverage: 99.0% (32722 of 33047 framework uses), 54 missing classes, 71 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 3972 classes, 24116 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.net.LocalSocket (27)
- android.nfc.NdefRecord (16)
- android.telephony.CellInfoCdma (15)
- android.telephony.CellInfoLte (13)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.telephony.CellSignalStrengthCdma (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.nfc.tech.Ndef (8)
- android.speech.SpeechRecognizer (8)
- android.telephony.CellInfoWcdma (8)
- android.telephony.CellInfoGsm (7)
- android.telephony.CellSignalStrengthLte (7)
- android.telephony.CellIdentityLte (6)
- android.telephony.CellIdentityNr (6)
- android.telephony.CellSignalStrengthNr (6)
- android.security.keystore.KeyInfo (5)
- android.telephony.CellIdentityCdma (5)
- android.telephony.CellIdentityWcdma (5)
- android.telephony.CellInfo (5)
- android.hardware.ConsumerIrManager (4)
- android.nfc.Tag (4)
- android.telephony.CellIdentityGsm (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 24116 app methods have code the JVM cannot map
autostub: 66 classes generated (91 overrides inherited from the runtime), 69 members added, 0 filled in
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
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.net.LocalServerSocket.<init>
- android.net.LocalServerSocket.accept()
- android.net.LocalServerSocket.close()

## Exploring (taps on the app's screens)
- tap 'Termux:API' -> nothing changed
- tap 'DISABLE LAUNCHER ICON' -> opened a menu or pop-up
- tap 'ENABLE LAUNCHER ICON' -> opened a menu or pop-up
- tap 'Termux:API is a plugin app for' -> nothing changed
- tap 'executes termux-api package co' -> nothing changed
- tap 'more info.' -> nothing changed
- tap 'The Termux:API app requires `t' -> nothing changed
- tap 'Note that if Termux:API app cr' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 24 views measured
- one-view relayout: 0.05 ms, 11 views measured

## Speed on the bench (taps)
- tap response: median 0.4 ms, worst 2.3 ms over 8 taps
- frame rate after taps: 60.0 fps (0 of 720 frames dropped)

## Notes (system actions)
- open https://github.com/termux/termux-api-package

## Log (last 200 lines)
```
droid: start com.termux.api density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/TermuxAPIApplication: AppInit
droid-missing: android.net.LocalServerSocket.<init>
droid-missing: android.net.LocalServerSocket.accept()
droid-missing: android.net.LocalServerSocket.close()
E/TermuxAPI.SocketListener: Error listening for connections:
java.lang.NullPointerException: Cannot invoke "android.net.LocalSocket.getInputStream()" because "<local13>" is null
	at com.termux.api.SocketListener.lambda$createSocketListener$0(Unknown Source)
	at com.termux.api.SocketListener.$r8$lambda$qvO8Cnx5JnDkvJoxqKKq302kAdQ(Unknown Source)
	at com.termux.api.SocketListener$$ExternalSyntheticLambda0.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method computeFitSystemWindows. Oh well.
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
W/TermuxAPI.SharedProperties: Not loading properties since file is null
D/ProfileInstaller: Installing profile for com.termux.api
I/TermuxAPI.TermuxAPIMainActivity: Disabling Termux:API app launcher icon

## Not covered yet: Android parts the app called while running (calls)
- android.net.LocalServerSocket.close() (2)
- android.net.LocalServerSocket.accept() (2)
- android.net.LocalServerSocket.<init> (2)
