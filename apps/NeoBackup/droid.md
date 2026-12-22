# Android-lite: NeoBackup

android.jar: /usr/local/lib/android/sdk/platforms/android-38.0-beta1/android.jar
assets: 16 files in the APK, 0 under names that start with a dot
own APK kept for native code: 4.0M
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 7731 classes
ctorfix: 99 interface-method calls fixed in 54 classes
ctorfix: 1568 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 5679 shared return tails copied onto their paths in 1220 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 265 with too small a max stack, 1184 new arrays given a slot of their own
ctorfix: 1572 constructors put back in 1511 classes
app classes: 7916 (dropped 5 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 3; native methods with no stand-in: 159
compat: 41 missing methods rewritten, 5 without helper, 0 classes absent from the rt
java resources: 151 files from the APK added to app.jar
coverage: 99.2% (37721 of 38032 framework uses), 57 missing classes, 102 missing members
type limit: big methods are typed with Soot's older type assigner when it can
sootcheck: 8560 classes, 43563 methods read, 0 MobiVM can't read
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.view.textclassifier.TextClassification (12)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (10)
- android.media.MediaDrm (10)
- android.widget.Magnifier (10)
- android.hardware.biometrics.BiometricPrompt$Builder (7)
- android.telephony.SmsMessage (7)
- android.widget.Magnifier$Builder (7)
- android.app.RemoteAction (6)
- android.view.accessibility.AccessibilityNodeInfo$ExtraRenderingInfo$Builder (5)
- android.view.inputmethod.DeleteRangeGesture (5)
- android.accessibilityservice.AccessibilityServiceInfo (4)
- android.provider.Telephony$Sms (4)
- android.provider.Telephony$Threads (4)
- android.view.RoundedCorner (4)
- android.view.inputmethod.DeleteGesture (4)
- android.view.textclassifier.TextClassifier (4)
- android.view.textclassifier.TextSelection$Request$Builder (4)
- android.app.PictureInPictureUiState (3)
- android.text.Annotation (3)
- android.text.ShowSecretsSetting (3)
- android.view.ScrollFeedbackProvider (3)
- android.view.inputmethod.SelectRangeGesture (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: 0 of 43563 app methods have code the JVM cannot map
lx: translated and assembled on Linux (1.8M for both iPhone and Simulator)
autostub: 76 classes generated (65 overrides inherited from the runtime), 108 members added, 0 filled in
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
- `explore 8` -> 4 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit

## Exploring (taps on the app's screens)
- tap 'ROOT missing!' -> nothing changed
- tap 'Because applications are isola' -> nothing changed
- tap 'each other, superuser access i' -> nothing changed
- tap 'OK' -> nothing changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 8 views measured
- one-view relayout: 0.08 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 16.0 ms, worst 48.1 ms over 4 taps
- frame rate after taps: 59.8 fps (1 of 360 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.machiav3lli.backup density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
D/WM-Schedulers: Created SystemJobScheduler and enabled SystemJobService
D/WM-ForceStopRunnable: The default process name was not specified.
D/WM-ForceStopRunnable: Performing cleanup operations.
I/[Koin]: [init] declare Android Context
I/[Koin]: Started 31 definitions in 0.312 ms
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
W/NeoBackup>NeoApp:-1::onCreate: ======================================== app NeoApp@1e13529a PID=4242
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su -c 'nsenter --mount=/proc/1/ns/mnt sh'
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
Unable to create a shell!
IOException
cause: Cannot run program "sh": an iPhone app can't start other programs
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Command(s) sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh' ended with -1
W/NeoBackup>ShellHandler$Companion:-1::checkRootEquivalent: checkroot failed with code -1:
stdout: 
stderr: 
W/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: validateSuCommand failed for: su -c 'nsenter --mount=/proc/1/ns/mnt sh'
I/NeoBackup>ShellHandler$Companion:-1::validateSuCommand: ----- validateSuCommand: su --mount-master
E/NeoBackup>Room:-1::logException: needFreshShell : 
NoShellException
The main shell died during initialization
D/NeoBackup>ShellHandler$Companion:-1::runAsRoot: Running Command: sh '/tmp/wide/NeoBackup/out/headless/data/files/assets/plugin/checkroot.internal_sh'

## Not covered yet: Android parts the app called while running (calls)
- Cannot run program "su": an iPhone app can't start other programs (1)
- Cannot run program "sh": an iPhone app can't start other programs (1)
