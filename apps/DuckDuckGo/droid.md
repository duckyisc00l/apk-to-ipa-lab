# Android-lite: DuckDuckGo

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 328 files in the APK, 0 under names that start with a dot
own APK kept for native code: 23M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 6 dex files -> 51257 classes
ctorfix: 3441 interface-method calls fixed in 1357 classes
ctorfix: 671 super calls on indirect superinterfaces routed through a direct one in 168 classes
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1 methods with mixed-up value kinds repaired, 1092 with too small a max stack
ctorfix: 1 constructors put back in 1 classes
app classes: 51253 (dropped 4 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 5; native methods with no stand-in: 79
compat: 49 missing methods rewritten, 11 without helper, 0 classes absent from the rt
java resources: 356 files from the APK added to app.jar
coverage: 99.1% (97837 of 98691 framework uses), 114 missing classes, 135 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (51)
- android.transition.TransitionSet (35)
- android.app.assist.AssistStructure$ViewNode (29)
- android.graphics.pdf.PdfRenderer$Page (24)
- android.graphics.pdf.PdfRendererPreV$Page (24)
- android.net.VpnService$Builder (21)
- android.app.slice.SliceItem (16)
- android.net.http.SslError (16)
- android.graphics.pdf.models.selection.SelectionBoundary (15)
- android.net.VpnService (15)
- android.transition.TransitionManager (14)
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

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 251680 app methods have code the JVM cannot map
autostub: 150 classes generated (142 overrides inherited from the runtime), 138 members added, 0 filled in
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
- `explore 8` -> 1 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable()
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer()
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set)

## App errors (first line of each)
- droid-crash: uncaught on DefaultDispatcher-worker-6: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib

## Exploring (taps on the app's screens)
- tap 'Welcome to DuckDuckGo!' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.5 ms, 48 views measured
- one-view relayout: 0.38 ms, 38 views measured

## Notes (system actions)

## Log (last 200 lines)
```
W/LOTTIE: Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().
W/LOTTIE: Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: [Void]
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
E/ResourcesCompat: Failed to find font-family tag
W/LOTTIE: Animation contains merge paths but they are disabled.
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
- drawable ?onboardingSurfaceBackdrop (a theme attribute the theme doesn't set) (1)
- drawable ?onboardingAccentPrimary (a theme attribute the theme doesn't set) (1)
- android.speech.SpeechRecognizer.isOnDeviceRecognitionAvailable() (1)
- android.speech.SpeechRecognizer.createOnDeviceSpeechRecognizer() (1)

## Errors the runtime caught (the app kept going)
- uncaught on DefaultDispatcher-worker-6: java.lang.UnsatisfiedLinkError: no url_predictor in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib (2)
