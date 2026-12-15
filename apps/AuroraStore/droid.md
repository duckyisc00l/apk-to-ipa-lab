# Android-lite: AuroraStore

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
assets: 3 files in the APK, 0 under names that start with a dot
own APK kept for native code: 3.8M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 2 dex files -> 16451 classes
ctorfix: 2 interface-method calls fixed in 2 classes
ctorfix: 1930 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 0 methods with mixed-up value kinds repaired, 0 with too small a max stack
ctorfix: 1935 constructors put back in 1886 classes
app classes: 16668 (dropped 7 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 8
compat: 15 missing methods rewritten, 3 without helper, 2 classes absent from the rt
java resources: 145 files from the APK added to app.jar
coverage: 99.2% (56119 of 56565 framework uses), 74 missing classes, 139 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.transition.Transition (43)
- android.transition.TransitionSet (16)
- android.transition.TransitionValues (16)
- android.view.textclassifier.TextClassification (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (9)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (8)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (5)
- android.drm.DrmManagerClient (5)
- android.media.MediaDrm (5)
- android.text.PrecomputedText$Params$Builder (5)
- android.text.style.TtsSpan$Builder (5)
- android.view.ContentInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.text.PrecomputedText$Params (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.app.SharedElementCallback (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 99324 app methods have code the JVM cannot map
autostub: 101 classes generated (121 overrides inherited from the runtime), 140 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 1 (java.nio.file.Files)

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 8 taps, 2 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- dalvik.system.BaseDexClassLoader.<init>
- dalvik.system.PathClassLoader.<init>

## App errors (first line of each)
- droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime

## Exploring (taps on the app's screens)
- tap 'About' -> opened a dialog
- tap 'Learn more about Aurora Store' -> opened a dialog
- tap 'FAQs' -> the screen changed
- tap 'Have questions? Find out the a' -> nothing changed
- tap 'Source code' -> the screen changed
- tap 'Find out what's inside' -> nothing changed
- tap 'Learn how Aurora Store uses yo' -> the screen changed
- tap 'Disclaimer' -> the screen changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 7 views measured
- one-view relayout: 0.05 ms, 6 views measured

## Notes (system actions)
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/wikis/Frequently%20Asked%20Questions
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/POLICY.md
- in-app browser https://gitlab.com/AuroraOSS/AuroraStore/-/blob/master/DISCLAIMER.md

## Log (last 200 lines)
```
droid: start com.aurora.store density 3.0 screen 1170x2289
D/ShizukuProvider: Initialize Sui: false
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/HttpClient: Proxy is disabled
D/WM-PackageManagerHelper: androidx.work.impl.background.systemjob.SystemJobService enabled
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
droid-missing: dalvik.system.BaseDexClassLoader.<init>
droid-missing: dalvik.system.PathClassLoader.<init>
droid-crash: Application.onCreate: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime
	at nk3.a(Unknown Source)
	at com.aurora.store.AuroraApp.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:83)
	at lab.droid.Droid.guard(Droid.java:321)
	at lab.droid.Droid.start(Droid.java:83)

## Not covered yet: Android parts the app called while running (calls)
- dalvik.system.PathClassLoader.<init> (2)
- dalvik.system.BaseDexClassLoader.<init> (2)

## Errors the runtime caught (the app kept going)
- Application.onCreate: java.lang.NoClassDefFoundError: dalvik/system/VMRuntime (3)
