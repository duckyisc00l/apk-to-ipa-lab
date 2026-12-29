# Android-lite: DuckDuckGo

android.jar: /tmp/android-34.jar
assets: 364 files in the APK, 0 under names that start with a dot
own APK kept for native code: 24M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 52936 classes
ctorfix: 3521 interface-method calls fixed in 1387 classes
ctorfix: 699 super calls on indirect superinterfaces routed through a direct one in 174 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6327 shared return tails copied onto their paths in 3062 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 1125 with too small a max stack, 579 new arrays given a slot of their own
ctorfix: 1 constructors put back in 1 classes
java library: 16 newer members added to java/util/Locale, libcore/io/BlockGuardOs
MobiVM boxing fix: ios/arm64/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/arm64-simulator/librobovm-core.a: 6 instructions changed (numbers near Integer.MAX_VALUE box without a crash)
MobiVM boxing fix: ios/x86_64-simulator/librobovm-core.a: 2 instructions changed
app classes: 52931 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; threads given Android's stack size: 1; native methods with no stand-in: 86
compat: 51 missing methods rewritten, 11 without helper, 0 classes absent from the rt
java resources: 358 files from the APK added to app.jar
coverage: 99.5% (99756 of 100289 framework uses), 82 missing classes, 103 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 53575 classes, 259882 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.assist.AssistStructure$ViewNode (29)
- android.net.VpnService$Builder (21)
- android.app.slice.SliceItem (16)
- android.net.http.SslError (16)
- android.net.VpnService (15)
- android.net.http.SslCertificate (13)
- android.app.slice.Slice$Builder (12)
- android.service.autofill.Dataset$Builder (12)
- android.service.quicksettings.TileService (12)
- android.text.Annotation (12)
- android.database.AbstractWindowedCursor (11)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.app.ApplicationExitInfo (8)
- android.graphics.pdf.PdfRenderer (8)
- android.graphics.pdf.PdfRenderer$Page (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.speech.SpeechRecognizer (8)
- android.webkit.HttpAuthHandler (8)
- android.app.AppComponentFactory (6)
- android.net.http.SslCertificate$DName (6)
- android.print.PrintDocumentAdapter (6)
- android.webkit.SslErrorHandler (6)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 259879 app methods have code the JVM cannot map
lx: translated and assembled on Linux (51M for both iPhone and Simulator)
autostub: 109 classes generated (115 overrides inherited from the runtime), 106 members added, 0 filled in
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
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- android.database.AbstractWindowedCursor.<init>
- android.database.AbstractWindowedCursor.setWindow()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> nothing changed
- tap 'Hi there.' -> nothing changed
- tap 'Ready for a faster browser tha' -> nothing changed
- tap 'you in control?' -> nothing changed
- tap 'AI is always optional, and pri' -> nothing changed
- tap 'protection is always on.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 2 in 1 s (52 views measured)
- idle main thread: longest task 10 ms, 0 over 16 ms
- full relayout: 0.6 ms, 46 views measured
- one-view relayout: 0.42 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 0.1 ms, worst 0.7 ms over 6 taps
- frame rate after taps: 60.0 fps (0 of 540 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag

## Not covered yet: Android parts the app called while running (calls)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set) (2)
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set) (1)
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable() (1)
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer() (1)
- android.database.AbstractWindowedCursor.setWindow() (1)
- android.database.AbstractWindowedCursor.<init> (1)
