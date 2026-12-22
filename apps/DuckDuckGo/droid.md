# Android-lite: DuckDuckGo

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 328 files in the APK, 0 under names that start with a dot
own APK kept for native code: 24M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 52104 classes
ctorfix: 3476 interface-method calls fixed in 1381 classes
ctorfix: 695 super calls on indirect superinterfaces routed through a direct one in 173 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 6149 shared return tails copied onto their paths in 3006 methods
ctorfix: 4 methods with mixed-up value kinds repaired, 1106 with too small a max stack, 558 new arrays given a slot of their own
ctorfix: 1 constructors put back in 1 classes
app classes: 52100 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 6; native methods with no stand-in: 82
compat: 50 missing methods rewritten, 11 without helper, 0 classes absent from the rt
java resources: 358 files from the APK added to app.jar
coverage: 99.3% (98912 of 99599 framework uses), 98 missing classes, 118 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 52744 classes, 256242 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.assist.AssistStructure$ViewNode (29)
- android.graphics.pdf.PdfRenderer$Page (24)
- android.graphics.pdf.PdfRendererPreV$Page (24)
- android.net.VpnService$Builder (21)
- android.app.slice.SliceItem (16)
- android.net.http.SslError (16)
- android.graphics.pdf.models.selection.SelectionBoundary (15)
- android.net.VpnService (15)
- android.graphics.pdf.PdfRenderer (13)
- android.net.http.SslCertificate (13)
- android.app.slice.Slice$Builder (12)
- android.service.autofill.Dataset$Builder (12)
- android.service.quicksettings.TileService (12)
- android.text.Annotation (12)
- android.database.AbstractWindowedCursor (11)
- android.graphics.pdf.PdfRendererPreV (11)
- android.graphics.pdf.models.selection.PageSelection (11)
- android.graphics.pdf.LoadParams$Builder (9)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.graphics.pdf.content.PdfPageGotoLinkContent$Destination (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.speech.SpeechRecognizer (8)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 256238 app methods have code the JVM cannot map
lx: translated and assembled on Linux (51M for both iPhone and Simulator)
autostub: 128 classes generated (119 overrides inherited from the runtime), 121 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.lang.ClassValue)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 6 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-9: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> the screen changed
- tap 'Hi there.' -> the screen changed
- tap 'Ready for a faster browser tha' -> nothing changed
- tap 'you in control?' -> nothing changed
- tap 'AI is always optional, and pri' -> nothing changed
- tap 'protection is always on.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.9 ms, 47 views measured
- one-view relayout: 0.62 ms, 38 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.9 ms over 6 taps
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
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag

## Not covered yet: Android parts the app called while running (calls)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set) (2)
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set) (1)
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable() (1)
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer() (1)

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-9: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
