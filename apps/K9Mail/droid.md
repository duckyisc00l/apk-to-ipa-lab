# Android-lite: K9Mail

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 155 files in the APK, 0 under names that start with a dot
own APK kept for native code: 5.1M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 12280 classes
ctorfix: 181 interface-method calls fixed in 96 classes
ctorfix: 10 super calls on indirect superinterfaces routed through a direct one in 8 classes
ctorfix: 2256 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 730 with too small a max stack
ctorfix: 2262 constructors put back in 2211 classes
app classes: 12498 (dropped 6 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 2; native methods with no stand-in: 15
compat: 44 missing methods rewritten, 2 without helper, 2 classes absent from the rt
java resources: 27 files from the APK added to app.jar
coverage: 99.2% (61319 of 61785 framework uses), 77 missing classes, 140 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.media.EncoderProfiles$VideoProfile (17)
- android.graphics.Movie (16)
- android.view.textclassifier.TextClassification (16)
- android.media.MediaDrm (13)
- android.media.EncoderProfiles$AudioProfile (12)
- android.media.ImageWriter (11)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (8)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.media.EncoderProfiles (8)
- android.app.RemoteAction (6)
- android.graphics.drawable.AnimatedImageDrawable (6)
- android.hardware.camera2.CameraExtensionSession (6)
- android.view.inputmethod.DeleteRangeGesture (6)
- android.view.inputmethod.SelectRangeGesture (6)
- android.hardware.camera2.CameraExtensionCharacteristics (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.RoundedCorner (5)
- android.text.PrecomputedText$Params (4)
- android.transition.TransitionInflater (4)
- android.view.inputmethod.DeleteGesture (4)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 57389 app methods have code the JVM cannot map
autostub: 104 classes generated (111 overrides inherited from the runtime), 140 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 5 (java.nio.file.FileSystemException, javax.inject.Provider, java.util.StringJoiner, java.nio.file.FileSystems, java.net.StandardSocketOptions)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'K-9 Mail' -> nothing changed
- tap 'Developed by a dedicated team' -> nothing changed
- tap 'Corporation and a global commu' -> nothing changed
- tap 'the Mozilla family.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.08 ms, 8 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.fsck.k9 density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/ProfileInstaller: Installing profile for com.fsck.k9
```

## Not covered yet: Android parts the app called while running (calls)
- none: everything it called on the test run is covered
